package restaurant.decorator;

import restaurant.factory.Meal;

public abstract class MealDecorator implements Meal {
    protected Meal decoratedMeal;

    public MealDecorator(Meal meal) {
        this.decoratedMeal = meal;
    }

    @Override
    public String getDescription() {
        return decoratedMeal.getDescription();
    }

    @Override
    public double getCost() {
        return decoratedMeal.getCost();
    }
}
