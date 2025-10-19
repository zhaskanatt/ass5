package restaurant.observer;

public class Kitchen implements Observer {
    @Override
    public void update(String status) {
        System.out.println("Kitchen notified: " + status);
    }
}
