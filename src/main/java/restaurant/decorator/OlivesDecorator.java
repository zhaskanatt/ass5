package restaurant.decorator;

import restaurant.factory.Meal;

public class OlivesDecorator extends MealDecorator {
    public OlivesDecorator(Meal meal) {
        super(meal);
    }

    @Override
    public String getDescription() {
        return decoratedMeal.getDescription() + ", Olives";
    }

    @Override
    public double getCost() {
        return decoratedMeal.getCost() + 0.75;
    }
}
