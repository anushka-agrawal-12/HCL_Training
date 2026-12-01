package function;
import java.util.function.Function;

public class andThenfunction {
    public static void main(String[] args) {
        Function<Integer,Integer> multiply=n->n*10;
        Function<Integer,Integer> add = n->n+10;
        Function<Integer,Integer> result = multiply.compose(add);
        System.out.println(result.apply(5));
    }
}
