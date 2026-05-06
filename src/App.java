import controllers.PersonController;
import models.Person;

public class App {
    public static void main(String[] args) throws Exception {
        Person [] personas = {
            new Person("Juan", 25),
            new Person("Ana", 19),
            new Person("Carlos", 30),
            new Person("Maria", 22),
            new Person("Diego", 15)
        };

        for (Person person : personas) {
            System.out.println(person);
        }

        PersonController controller = new PersonController();
        controller.sortPersonsByAge(personas);
        System.out.println("\n------Personas ordenadas por edad------");

        for (Person person : personas) {
            System.out.println(person);
        }

        controller.sortPersonsByName(personas);
        System.out.println("\n------Personas ordenadas por nombre------");
        for (Person person : personas) {
            System.out.println(person);
        }
    }
}
