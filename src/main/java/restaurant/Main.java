package restaurant;

import restaurant.facade.OrderFacade;
import restaurant.observer.Customer;

public class Main {
    public static void main(String[] args) {
        OrderFacade facade = new OrderFacade();

        Customer customer = new Customer("Samuil");
        facade.placeOrder("Pizza", true, true, customer);
    }
}
