package restaurant.decorator;

import restaurant.factory.Meal;

public class CheeseDecorator extends MealDecorator {
    public CheeseDecorator(Meal meal) {
        super(meal);
    }

    @Override
    public String getDescription() {
        return decoratedMeal.getDescription() + ", Cheese";
    }

    @Override
    public double getCost() {
        return decoratedMeal.getCost() + 1.0;
    }
}
