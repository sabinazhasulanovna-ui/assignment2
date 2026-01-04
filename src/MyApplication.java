import java.util.ArrayList;
import java.util.Collections;
import models.Person;
import models.Student;
import models.Employee;

public class MyApplication {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        people.add(new Employee("Aldyar", "Azat", "Manager", 27045.78));
        people.add(new Student("Sabina", "Issembayeva", 2.1));
        people.add(new Student("Zhasulan", "Serikov", 3.5));
        people.add(new Employee("Nursaya", "Klusheva", "Developer", 50000.00));

        Collections.sort(people);

        printData(people);
    }

    public static void printData(Iterable<Person> list) {
        for (Person p : list) {
            System.out.printf("%s earns %.2f tenge\n", p.toString(), p.getPaymentAmount());
        }
    }
}