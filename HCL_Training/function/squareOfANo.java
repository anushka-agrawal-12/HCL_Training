package function;
import java.util.function.Function;

public class squareOfANo {
    public static void main(String[] args) {
        Function<Integer,Integer> square= n->n*n;
        System.out.println(square.apply(5));
    }
}
