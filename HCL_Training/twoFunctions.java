
import java.util.function.Predicate;
public class twoFunctions {
    public static void main(String[] args) {
        Predicate<Integer> p1 = n->n>10;
        Predicate<Integer> p2 = n->n%2==0;
        Predicate<Integer> result = p1.and(p2);
        System.out.println(result.test(15));
    }
}
