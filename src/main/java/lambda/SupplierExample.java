package lambda;

import java.util.Random;
import java.util.function.Supplier;

public class SupplierExample {
    public static void main(String[] args) {

        Random random = new Random();

        Supplier<Integer> randomNumber = () -> random.nextInt(100) + 1;

        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());
    }
}
