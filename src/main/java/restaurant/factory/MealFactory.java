package restaurant.factory;

public class MealFactory {
    public Meal createMeal(String type) {
        switch (type.toLowerCase()) {
            case "pizza": return new Pizza();
            case "burger": return new Burger();
            case "pasta": return new Pasta();
            default: throw new IllegalArgumentException("Unknown meal type: " + type);
        }
    }
}
