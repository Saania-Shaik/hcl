import java.util.function.*;

public class ShopApp {

    public static void main(String[] args) {

        Runnable welcome = () -> System.out.println("Welcome to Shopping Application!");

        welcome.run();


        Function<Double, Double> gst = price -> price * 0.18;

        double price = 1000;

        System.out.println("GST Amount: " + gst.apply(price));

        BiFunction<Double, Integer, Double> totalBill =
            (p, q) -> p * q;

        double bill = totalBill.apply(1000.0, 3);

        System.out.println("Total Bill: " + bill);


        Function<Double, Double> discount =
            amount -> amount * 0.10;

        double discountAmount = discount.apply(bill);

        System.out.println("10% Discount: " + discountAmount);


        Function<Double, Double> finalAmount = amount -> {
            double discountValue = amount * 0.10;
            double payable = amount - discountValue;

            System.out.println("Discount Applied: " + discountValue);
            System.out.println("Final Payable Amount: " + payable);

            return payable;
        };

        finalAmount.apply(bill);

    }
}