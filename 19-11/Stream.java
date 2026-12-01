//Optional
public class Stream {
    public static void main(String[] args) {

        System.out.println(user.isPresent());
        System.out.println(user.isPresent());
        user.isPresent(name->System.out.println("welcome"+name););
        System.out.println(user.OrElseGet(()->"default"));
    }
}
