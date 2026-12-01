import java.util.function.Predicate;
public class checkStudentEligibility {
    public static void main(String[] args) {
        Predicate<Double> eligible=percentage->percentage>=60;
        System.out.println(eligible.test(50.0));
        System.out.println(eligible.test(99.9));
    }
}
