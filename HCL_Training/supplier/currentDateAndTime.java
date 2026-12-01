package supplier;
import java.time.LocalDateTime;
import java.util.function.Supplier;

public class currentDateAndTime {
    public static void main(String[] args) {
        Supplier<LocalDateTime> dateAndTime=()->LocalDateTime.now();
        System.out.println(dateAndTime.get());
    }
}
