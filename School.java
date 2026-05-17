import java.util.ArrayList;

public class School {

    private ArrayList<Person> people;

    public School() {
        people = new ArrayList<>();
    }

    public void addPerson(Student student) {
        people.add(student);
    }

    public void addPerson(Teacher teacher) {
        people.add(teacher);
    }

    public void displayAllPeople() {
        System.out.println("\n===== SCHOOL MEMBERS =====");

        for (Person person : people) {
            person.displayRole();
            person.displayInfo();
            System.out.println("----------------------");
        }
    }
}

