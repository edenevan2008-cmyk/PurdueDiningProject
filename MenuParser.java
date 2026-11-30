package CS193Project;

import java.io.IOException;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.ArrayList;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class MenuParser {

    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    public static class MealFoods {
        public final ArrayList<Food> main = new ArrayList<>();
        public final ArrayList<Food> side = new ArrayList<>();
        public final ArrayList<Food> dessert = new ArrayList<>();
    }

    // Three meals, each containing three lists.
    public final MealFoods breakfast = new MealFoods();
    public final MealFoods lunch = new MealFoods();
    public final MealFoods dinner = new MealFoods();

    public int skippedFoods = 0;

    public MenuParser(String menuJson,
                      double minimumMainProtein,
                      double minimumDessertSugar)
            throws IOException, InterruptedException {

        if (!Double.isFinite(minimumMainProtein)
                || !Double.isFinite(minimumDessertSugar)
                || minimumMainProtein <= 0
                || minimumDessertSugar <= 0) {

            throw new IllegalArgumentException(
                    "Category cutoffs must be positive numbers.");
        }

        String mealPattern =
                "\"Name\"\\s*:\\s*\"([^\"]+)\"\\s*,\\s*"
                        + "\"Order\"\\s*:";

        String foodPattern =
                "\"ID\"\\s*:\\s*\"([^\"]+)\"\\s*,\\s*"
                        + "\"Name\"\\s*:\\s*\"([^\"]+)\"\\s*,\\s*"
                        + "\"IsVegetarian\"\\s*:\\s*(?:true|false)\\s*,\\s*"
                        + "\"NutritionReady\"\\s*:\\s*(true|false)";

        Pattern pattern = Pattern.compile(
                mealPattern + "|" + foodPattern);

        Matcher matcher = pattern.matcher(menuJson);

        MealFoods currentMeal = null;

        while (matcher.find()) {

            // Group 1 means we found a meal heading.
            if (matcher.group(1) != null) {
                String mealName = matcher.group(1);

                if (mealName.equalsIgnoreCase("Breakfast")) {
                    currentMeal = breakfast;
                } else if (mealName.equalsIgnoreCase("Lunch")) {
                    currentMeal = lunch;
                } else if (mealName.equalsIgnoreCase("Dinner")) {
                    currentMeal = dinner;
                } else {
                    // Other meal periods are not included.
                    currentMeal = null;
                }

                continue;
            }

            if (currentMeal == null) {
                continue;
            }

            String id = matcher.group(2);
            String name = matcher.group(3);
            boolean nutritionReady =
                    Boolean.parseBoolean(matcher.group(4));

            if (!nutritionReady) {
                skippedFoods++;
                continue;
            }

            // Request this food's nutrition using its ID.
            String nutritionJson = PurdueDining.getItem(id);

            Double calories = NutritionParser.getNutrient(
                    nutritionJson, "Calories");

            Double protein = NutritionParser.getNutrient(
                    nutritionJson, "Protein");

            Double carbs = NutritionParser.getNutrient(
                    nutritionJson, "Total Carbohydrate");

            Double fat = NutritionParser.getNutrient(
                    nutritionJson, "Total fat");

            Double sugar = NutritionParser.getNutrient(
                    nutritionJson, "Sugar");

            Double fiber = NutritionParser.getNutrient(
                    nutritionJson, "Dietary Fiber");

            // Don't treat unknown nutrition as zero.
            if (calories == null || protein == null
                    || carbs == null || fat == null || sugar == null) {

                skippedFoods++;
                continue;
            }

            String servingSize = getServingSize(nutritionJson);

            // Uses the Food constructor from earlier.
            Food food = new Food(
                    id,
                    name,
                    servingSize,
                    calories,
                    protein,
                    carbs,
                    fat,
                    sugar,
                    fiber

            );

            //Logic to deduce if something is a main or a side or a dessert.
            //It is a bit arbitrary but it is the only way to do it without manually checking each case

            if (calories >= 200 && sugar <= 10) {
                currentMeal.main.add(food);

            } else if (sugar >= minimumDessertSugar) {
                currentMeal.dessert.add(food);

            } else {
                currentMeal.side.add(food);
            }
        }
    }

    //Using the same Regex matching pattern to get the Serving Size since the macros are calculated off of that.

    private static String getServingSize(String nutritionJson) {
        String regex =
                "\"Name\"\\s*:\\s*\"Serving Size\"\\s*,\\s*"
                        + "\"LabelValue\"\\s*:\\s*\"([^\"]*)\"";

        Matcher matcher =
                Pattern.compile(regex).matcher(nutritionJson);

        if (matcher.find()) {
            return matcher.group(1);
        }

        return null;
    }
}