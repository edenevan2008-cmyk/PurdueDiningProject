package CS193Project;

public class Food {
    public final String id;
    public final String name;
    public final String servingSize;

    // Double allows null, meaning "nutrition unavailable."
    public final Double calories;
    public final Double protein;
    public final Double carbs;
    public final Double fat;
    public final Double sugar;
    public final Double fiber;

    public Food(String id, String name, String servingSize,
                Double calories, Double protein,
                Double carbs, Double fat, Double sugar , Double fiber) {

        this.id = id;
        this.name = name;
        this.servingSize = servingSize;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.sugar = sugar;
        this.fiber = fiber;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Food f) {
            return this.id.equals(f.id);
        }
        return false;
    }
}