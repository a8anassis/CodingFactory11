package gr.aueb.cf.ch11;

public class Main {

    public static void main(String[] args) {
        Student alice = new Student();                      // default constructor
        Student bob = new Student();                        // default constructor
        Student student = new Student(3, "John", "Lock");   // overloaded constructor

        Teacher teacher = new Teacher();
        Teacher teacher2 = new Teacher(1, "Anna", "Smith");

        teacher2.setLastname("Smithou");

        System.out.printf("Teacher2: id: %d, firstname: %s, lastname: %s\n",
                teacher2.getId(), teacher2.getFirstname(), teacher2.getLastname());


        student.setLastname("Don");

        alice.setId(1);
        alice.setFirstname("Alice");
        alice.setLastname("Wonderland");

        System.out.println("id: " + alice.getId());
        System.out.println("firstname: " + alice.getFirstname());
        System.out.println("lastname: " + alice.getLastname());
    }
}
