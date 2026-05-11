import controllers.PersonController;
import models.Person;

public class App {
    public static void main(String[] args) throws Exception {
        Person [] personas = {
            new Person("Juan", 25, new int[]{10, 15, 20}),
            new Person("Ana", 19, new int[]{15, 15, 20}),
            new Person("Carlos", 30, new int[]{10, 10, 10}),
            new Person("Maria", 22, new int[]{20, 15, 20}),
            new Person("Diego", 15, new int[]{20, 10, 20})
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

        controller.sortPersonByAvrNotas(personas);
        System.out.println("\n------Personas ordenadas por promedio de notas------");
        for (Person person : personas) {
            System.out.println(person);
        }

        controller.sortPersojByNameValue(personas);
        System.out.println("\n------Personas ordenadas por valor del nombre------");    
        for (Person person : personas) {
            System.out.println(person);
        }
    }
}
