package HCL_Training.hackathon1;
import java.util.function.*;
import java.util.*;
class Employee{
    String name;
    int id;
    double salary;

    Employee(int id,String name, double salary){
        this.name = name;
        this.id = id;
        this.salary = salary;
    }
    public String toString(){
  return id + " " + name + " " + salary;
    }
}
public class employeeManagementSystem {

    public static void main(String[] args) {

        //1
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Anushka", 50000));
        employees.add(new Employee(2, "Anu", 40000));
        employees.add(new Employee(3, "Ansh", 60000));
        employees.add(new Employee(4, "Anushka", 70000));

        //2
        Predicate<Employee> p = e->e.salary>40000;
        System.out.println("Employees with salary greater than 40k:");
        employees.stream()
        .filter(p)
        .forEach(System.out::println);

        //3
        Function<Employee,String>f = e->e.name.toUpperCase();
        System.out.println("Name:");
        employees.stream().map(f).forEach(System.out::println);

        //4
        Consumer<Employee> c = e->System.out.println(e);
        System.out.println("Employee Details:");
        employees.forEach(c);

        //5
        Supplier<String>s = ()->"Unknown employee";
        System.out.println("default employee name:" + s.get());

        //6
        System.out.println("All Employees names:");
        employees.stream().map(e->e.name).forEach(System.out::println);





    }
}
