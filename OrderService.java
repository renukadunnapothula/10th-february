public class OrderService implements Service {

    @Override
    @LogExecutionTime
    public void execute() {
        System.out.println("Processing Order...");
        simulateDelay();
    }

    public void cancelOrder() {
        System.out.println("Order Cancelled.");
    }

    private void simulateDelay() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
