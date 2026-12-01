import java.util.*;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {
     
      String conname = "Saania";
      double price = 9000;
      int age = 20;
        
      Predicate<Integer> eligble = a->a >= 18;
   

    Function<Double, Double> discount  = p-> p -(p* 0.10);
      
    Consumer<String> confirm = name ->System.out.println("order placed by "+ name);

    Supplier<Integer> orderId = ()->new Random().nextInt(9000)+ 1000;
      
      if(eligble.test(age)){
        double finalprice = discount.apply(price);

        confirm.accept(conname);

        System.out.println("orderId "+ orderId.get());
     


      Consumer<String> print = System.out::println;

      print.accept("Thanks for shopping");

    }
}}