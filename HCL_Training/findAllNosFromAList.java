import java.util.List;
import java.util.function.Predicate;
import java.util.*;
public class findAllNosFromAList {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10,15,20,25,30,35);
        Predicate<Integer> isEven= n->n%2==0;
        numbers.stream()
        .filter(isEven)
        .forEach(System.out::println);

    }
}
