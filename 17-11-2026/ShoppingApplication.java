import java.util.*;

public class ShoppingApplication {

    @FunctionalInterface
    interface WelcomeMessage {
        void display();
    }

    @FunctionalInterface
    interface GSTCalculator {
        double calculate(double price);
    }

    @FunctionalInterface
    interface BillCalculator {
        double calculate(double price, int quantity);
    }

    @FunctionalInterface
    interface DiscountCalculator {
        double applyDiscount(double amount);
    }

    @FunctionalInterface
    interface FinalPayableCalculator {
        double calculateFinal(double price, int quantity);
    }

    public static void main(String[] args) {

        WelcomeMessage welcome = () -> System.out.println("Welcome to our Shopping Application!");

        GSTCalculator gst = (price) -> price * 0.18;

        BillCalculator bill = (price, quantity) -> price * quantity;

        DiscountCalculator discount = (amount) -> amount * 0.10;

        FinalPayableCalculator finalPayable = (price, quantity) -> {
            double total = price * quantity;
            double discountAmount = total * 0.10;
            return total - discountAmount;
        };

        double itemPrice = 500.0;
        int itemQuantity = 3;

        welcome.display();

        System.out.println("Product Price: ₹" + itemPrice);
        System.out.println("Quantity: " + itemQuantity);

        double totalBill = bill.calculate(itemPrice, itemQuantity);
        System.out.println("Total Bill (Before Tax & Discount): ₹" + totalBill);

        double gstAmount = gst.calculate(itemPrice);
        System.out.println("18% GST on single item price: ₹" + gstAmount);

        double totalDiscount = discount.applyDiscount(totalBill);
        System.out.println("10% Discount Amount on Total Bill: ₹" + totalDiscount);

        double payableAmount = finalPayable.calculateFinal(itemPrice, itemQuantity);
        System.out.println("Final Payable Amount (After 10% Discount): ₹" + payableAmount);
    }
}