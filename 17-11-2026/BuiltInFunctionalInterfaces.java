import java.util.*;
import java.util.function.*;


public class BuiltInFunctionalInterfacesDemo {
    public static void main(String[] args) {
        Predicate<Double> isHighValue = amount -> amount >= 1000.0;

        Function<Double, Double> applyTenPercentGst = amount -> amount * 1.10;

        Consumer<String> logger = System.out::println; // method reference

        Supplier<String> invoiceIdSupplier = () -> "INV-" + (int) (Math.random() * 10000);

        double price = 1500.0;
        if (isHighValue.test(price)) {
            double finalAmount = applyTenPercentGst.apply(price);
            logger.accept("Invoice " + invoiceIdSupplier.get() + " -> Final Amount: ₹" + finalAmount);
        }

        List<String> items = Arrays.asList("Laptop", "Mouse", "Keyboard");
        items.sort(String::compareToIgnoreCase);
        items.forEach(System.out::println);
    }
}