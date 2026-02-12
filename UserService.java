public class UserService implements Service {

    @Override
    @LogExecutionTime
    public void execute() {
        System.out.println("Creating User...");
        simulateDelay();
    }

    private void simulateDelay() {
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
