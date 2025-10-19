package restaurant.factory;

public class Pasta implements Meal {
    @Override
    public String getDescription() {
        return "Pasta";
    }

    @Override
    public double getCost() {
        return 7.0;
    }
}
