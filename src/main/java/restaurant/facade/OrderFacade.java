package restaurant.facade;

import restaurant.factory.*;
import restaurant.decorator.*;
import restaurant.observer.*;

public class OrderFacade {
    private final MealFactory mealFactory;
    private final Order order;

    public OrderFacade() {
        this.mealFactory = new MealFactory();
        this.order = new Order();
    }

    public void placeOrder(String mealType, boolean addCheese, boolean addOlives, Customer customer) {
        Kitchen kitchen = new Kitchen();
        order.attach(customer);
        order.attach(kitchen);

        Meal meal = mealFactory.createMeal(mealType);

        if (addCheese) meal = new CheeseDecorator(meal);
        if (addOlives) meal = new OlivesDecorator(meal);

        order.setStatus("Order received for: " + meal.getDescription());
        order.setStatus("In progress");

        order.setStatus("Total cost: $" + meal.getCost());
    }
}
