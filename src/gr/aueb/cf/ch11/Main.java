package gr.aueb.cf.ch11;

public class Main {

    public static void main(String[] args) {
        Student alice = new Student();                      // default constructor
        Student bob = new Student();                        // default constructor
        Student student = new Student(3, "John", "Lock");   // overloaded constructor

        student.setLastname("Don");

        alice.setId(1);
        alice.setFirstname("Alice");
        alice.setLastname("Wonderland");

        System.out.println("id: " + alice.getId());
        System.out.println("firstname: " + alice.getFirstname());
        System.out.println("lastname: " + alice.getLastname());
    }
}
