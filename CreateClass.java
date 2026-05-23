
class Student {
    String name;
    int age;
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class CreateClass {
    public static void main(String[] args) {

        // Create object
        Student s1 = new Student();

        // Assign values
        s1.name = "Kabir Lama";
        s1.age = 22;

        // Call method
        s1.displayInfo();
    }
}
