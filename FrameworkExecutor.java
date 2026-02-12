import java.lang.reflect.Method;

public class FrameworkExecutor {

    public static void runService(Object service) {

        Method[] methods = service.getClass().getDeclaredMethods();

        for (Method method : methods) {

            if (method.isAnnotationPresent(LogExecutionTime.class)) {

                try {
                    long start = System.currentTimeMillis();

                    method.invoke(service);

                    long end = System.currentTimeMillis();

                    long executionTime = end - start;

                    Logger.getInstance().log(
                            method.getName() +
                            " executed in " +
                            executionTime + " ms");

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
