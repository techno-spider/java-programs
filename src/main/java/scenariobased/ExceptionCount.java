package scenariobased;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ExceptionCount {
    public static void main(String[] args) {

        List<String> logs = Arrays.asList("ERROR / OrderService NullPointerException",
                                          "WARN / UserService close-user",
                                          "ERROR / PaymentService TimeoutException",
                                          "ERROR / UserService UserNotFoundException",
                                          "ERROR / UserService TimeoutException",
                                          "WARN / UserService TimeoutException",
                                          "ERROR / NotificationService TimeoutException",
                                          "INFO / PaymentService Payment Done",
                                          "ERROR / OrderService TimeoutException",
                                          "ERROR / PaymentService PaymentFailedException",
                                          "DEBUG / UserService debug user",
                                          "ERROR / PaymentService NullPointerException");

        logs.stream()
            .filter(log -> log.startsWith("ERROR"))
            .map(log -> log.split("\\s+"))
            .map(parts -> parts[3]) // ← Take the service name (index 2)
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            .entrySet()
            .stream()
            .sorted(Map.Entry.<String, Long>comparingByValue()
                             .reversed())
            .forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));
    }
}
