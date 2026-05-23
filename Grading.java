class Student {
    String name;
    int marks;

    Student(String n, int m) {
        name = n;
        marks = m;
    }

    void calculateGrade() {

        if (marks >= 90) {
            System.out.println(name + " Grade: A");
        } 
        else if (marks >= 80) {
            System.out.println(name + " Grade: B");
        } 
        else if (marks >= 70) {
            System.out.println(name + " Grade: C");
        } 
        else if (marks >= 60) {
            System.out.println(name + " Grade: D");
        } 
        else {
            System.out.println(name + " Grade: F");
        }
    }
}

public class Grading {
    public static void main(String[] args) {

        Student s1 = new Student("Kabir", 92);
        Student s2 = new Student("Rabil", 75);
        Student s3 = new Student("Rupak", 55);

        s1.calculateGrade();
        s2.calculateGrade();
        s3.calculateGrade();
    }
}