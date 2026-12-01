package consumer;
import java.util.function.Consumer;

class studentDetail{
        String name;
        int age;
        studentDetail(String name, int age){
            this.name=name;
            this.age= age;
        }

    }
    public class studentDetails{
    public static void main(String[] args) {
        Consumer<studentDetail> display=s->{
            System.out.println("Name:"+s.name);
            System.out.println("age:"+s.age);
        };
        studentDetail s = new studentDetail("anu", 21);
        display.accept(s);
    }
}
