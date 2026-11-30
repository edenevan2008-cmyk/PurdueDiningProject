package CS193Project;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.io.BufferedWriter;

public class main {
    public static void main(String[] args) {
        PurdueDining dining = new PurdueDining();

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        //Variables
        String preferredDiningHall = null;
        int height = 0;
        int weight = 0;
        int metabolismRate = 0;
        int age = 1;
        boolean isMale = false; // true for male, false for female
        String lifeStyle = "sedentary";
        String date = null;

        //Macros
        double total_protein = 0;
        double total_fat = 0;
        double total_carb = 0;
        double total_fiber = 0;
        double total_sugar = 0;
        double total_calories = 0;

        //Conditions
        boolean proteinCondition = false;
        boolean fatCondition = false;
        boolean carbCondition = false;
        boolean fiberCondition = false;
        boolean sugarCondition = false;

        //Ratios

        //These ratios are found online for a healthy amount of Grams of a certain macro in relation to the persons weight.
        double proteinRatio = .8;
        double fatRatio = .75;
        double carbRatio = 4;
        double fiberAmount = 25;
        double sugarAmount = 0;


        System.out.println("Entering your preferred dining hall will recommend things available there.");
        try {
            System.out.print("Enter your preferred dining hall: ");
            preferredDiningHall = reader.readLine();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // Has to be in this format for the API to accept it
        try {
            System.out.print("Enter the date (MM-DD-YYYY): ");
            date = reader.readLine();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.print("Enter your height (in centimeters): ");
            height = Integer.parseInt(reader.readLine());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid height format.");
        }

        try {
            System.out.print("Enter your weight (in kilograms): ");
            weight = Integer.parseInt(reader.readLine());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid weight format.");
        }

        try {
            System.out.print("Enter your age: ");
            age = Integer.parseInt(reader.readLine());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid age format.");
        }

        try {
            System.out.print("Are you male? (true/false): ");
            isMale = Boolean.parseBoolean(reader.readLine());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid gender format.");
        }
        try {
            System.out.print("Enter your lifestyle (sedentary, active, very active): ");
            lifeStyle = reader.readLine();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        //Using Mifflin St Jeor data, this is how to calculate the recommended total caloric intake for the day
        if(isMale) {
            metabolismRate = (int) (10.0 * weight + (6.25 * height) - (5 * age) + 5);

            //Sugar amounts are from scientific data aswell
            sugarAmount = 36;
        } else {
            metabolismRate = (int) (10.0 * weight + (6.25 * height) - (5 * age) - 161);
            sugarAmount = 25;
        }

        //According to Mifflin St Jeor, this is how a life style effects your metabolic rate
        switch(lifeStyle) {
            case "sedentary":
                metabolismRate = (int) (metabolismRate * 1.2);
                break;
            case "active":
                metabolismRate = (int) (metabolismRate * 1.55);
                break;
            case "very active":
                metabolismRate = (int) (metabolismRate * 1.9);
                break;
            default:
                System.out.println("Invalid lifestyle.");
        }
        System.out.println("Your estimated daily calorie needs (including activity) are: " + metabolismRate + " calories.");

        //Grouping them into 9 different sections is not apparent for the user but it makes backend calculations easier.
        ArrayList<Food> dinnerMain = new ArrayList<>();
        ArrayList<Food> dinnerSide = new ArrayList<>();
        ArrayList<Food> dinnerDessert = new ArrayList<>();
        ArrayList<Food> lunchMain = new ArrayList<>();
        ArrayList<Food> lunchSide = new ArrayList<>();
        ArrayList<Food> lunchDessert = new ArrayList<>();
        ArrayList<Food> breakfastMain = new ArrayList<>();
        ArrayList<Food> breakfastSide = new ArrayList<>();
        ArrayList<Food> breakfastDessert = new ArrayList<>();
        try {
            //Simple line to reassure the user that things are happening since the Purdue Dining API could take some time
            System.out.println("Fetching menu for " + preferredDiningHall + " on " + date);
            String menuToParse = dining.getMenu(preferredDiningHall, date);
            // Arbitrary minimum protein and sugar to void certain things that are not full courses such as Jello
            MenuParser menu = new MenuParser(menuToParse, 20.0, 10.0);


            //Long line of adding foods to lists for Main to comprehend. The menu parser does the sorting based
            // on its location within the JSON string when it parses.
            for (Food food : menu.dinner.main) {
                dinnerMain.add(food);
            }
            for (Food food : menu.dinner.side) {
                dinnerSide.add(food);
            }
            for (Food food : menu.dinner.dessert) {
                dinnerDessert.add(food);
            }
            for (Food food : menu.lunch.main) {
                lunchMain.add(food);
            }
            for (Food food : menu.lunch.side) {
                lunchSide.add(food);
            }
            for (Food food : menu.lunch.dessert) {
                lunchDessert.add(food);
            }
            for (Food food : menu.breakfast.main) {
                breakfastMain.add(food);
            }
            for (Food food : menu.breakfast.side) {
                breakfastSide.add(food);
            }
            for (Food food : menu.breakfast.dessert) {
                breakfastDessert.add(food);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


        //Calculations for if the total_protein for the week is sufficient. The logic is to run this
        // program once per week, once you shut the program off, you reset all variables and the macros can be tracked again
        if((total_protein / 7) >= proteinRatio * weight) {
            proteinCondition = true;
        }
        if((total_fat / 7) >= fatRatio * weight) {
            fatCondition = true;
        }
        if((total_carb / 7) >= carbRatio * weight) {
            carbCondition = true;
        }
        if((total_fiber / 7) >= fiberAmount) {
            fiberCondition = true;
        }
        if((total_sugar / 7) < sugarAmount) {
            sugarCondition = true;
        }

        ArrayList<Food> recommendedFoods = new ArrayList<>();

        //Simple if statements that would add a certain course into the recommended meals.

        //Basically if you are "Protein Deficient" it will purposefully add something high in
        // protein without you necessarily having to check the protein content

        if(!proteinCondition) {
            for(Food food : dinnerMain) {
                if(food.protein >= 15 && !recommendedFoods.contains(food)) {
                    recommendedFoods.add(food);
                }
            }
            for(Food food : lunchMain) {
                if(food.protein >= 15 && !recommendedFoods.contains(food)) {
                    recommendedFoods.add(food);
                }
            }
            for(Food food : breakfastMain) {
                if(food.protein >= 15 && !recommendedFoods.contains(food)) {
                    recommendedFoods.add(food);
                }
            }
        }

        if(!fatCondition) {
            for(Food food : dinnerMain) {
                if(food.fat >= 15 && !recommendedFoods.contains(food)) {
                    recommendedFoods.add(food);
                }
            }
            for(Food food : lunchMain) {
                if(food.fat >= 15 && !recommendedFoods.contains(food)) {
                    recommendedFoods.add(food);
                }
            }
            for(Food food : breakfastMain) {
                if(food.fat >= 15 && !recommendedFoods.contains(food)) {
                    recommendedFoods.add(food);
                }
            }
        }

        if(!carbCondition) {
            for(Food food : dinnerMain) {
                if(food.carbs >= 60 && !recommendedFoods.contains(food)) {
                    recommendedFoods.add(food);
                }
            }
            for(Food food : lunchMain) {
                if(food.carbs >= 60 && !recommendedFoods.contains(food)) {
                    recommendedFoods.add(food);
                }
            }
            for(Food food : breakfastMain) {
                if(food.carbs >= 60 && !recommendedFoods.contains(food)) {

                    recommendedFoods.add(food);
                }
            }
        }

        if(!fiberCondition) {
            for(Food food : dinnerSide) {
                if(food.fiber >= 5 && !recommendedFoods.contains(food)) {
                    recommendedFoods.add(food);
                }
            }
            for(Food food : lunchSide) {
                if(food.fiber >= 5 && !recommendedFoods.contains(food)) {
                    recommendedFoods.add(food);
                }
            }
            for(Food food : breakfastSide) {
                if(food.fiber >= 5 && !recommendedFoods.contains(food)) {
                    recommendedFoods.add(food);
                }
            }
        }
        if(sugarCondition) {
            for(Food food : dinnerDessert) {
                if(food.sugar < 5 && !recommendedFoods.contains(food)) {
                    recommendedFoods.add(food);
                }
            }
            for(Food food : lunchDessert) {
                if(food.sugar < 5 && !recommendedFoods.contains(food)) {
                    recommendedFoods.add(food);
                }
            }
            for(Food food : breakfastDessert) {
                if(food.sugar < 5 && !recommendedFoods.contains(food)) {
                    recommendedFoods.add(food);
                }
            }
        }
        //System.out.printing the recommended foods.
        System.out.println("Recommended Foods at " + preferredDiningHall + ":");
        int count = 0;
        for(Food food : recommendedFoods) {
            System.out.print(count + ": ");
            count++;
            System.out.println(food);
        }


        //Logging the foods you ate with a simple number association to the food selected. This will let the macros actually
        // be tracked properly
        System.out.println("To log which food you ate, please type the number corresponding to the food. Type \" Finish \" to complete the meal.");

        String input = "";
        ArrayList<Food> selectedFood = new ArrayList<>();
        try {
            while(!(input = reader.readLine()).equals("Finish")) {
                int choice = Integer.parseInt(input);
                if(choice >= 0 && choice < recommendedFoods.size()) {
                    selectedFood.add(recommendedFoods.get(choice));
                    System.out.println("You selected: " + selectedFood);
                } else {
                    System.out.println("Invalid selection.");
                }
            }
            System.out.println("Meal completed.");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
        //Adding each macro to the end of the line.
        for(Food food : selectedFood) {
            total_carb += food.carbs;
            total_fiber += food.fiber;
            total_sugar += food.sugar;
            total_protein += food.protein;
            total_calories += food.calories;
            total_fat += food.fat;
        }
        // Seeing if the meal met your total caloric intake for the day divide by 3 (for 3 meals)
        if(total_calories < metabolismRate / 3) {
            System.out.println("You are below the recommended calorie intake.");
        }
        if(total_calories > metabolismRate / 3) {
            System.out.println("You are above the recommended calorie intake.");
        }

        //Printing your estimated macros.
        System.out.println("Total calories consumed: " + total_calories);
        System.out.println("Total Protein: " + total_protein);
        System.out.println("Total Sugar: " + total_sugar);
        System.out.println("Total Fiber: " + total_fiber);
        System.out.println("Total Carbohydrates: " + total_carb);
        System.out.println("Total Fats: " + total_fat);

    }
}




