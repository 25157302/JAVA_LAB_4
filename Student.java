class Student {

    int rollNo;
    String name;

    // Constructor
    Student(int r, String n) {
        rollNo = r;
        name = n;
    }

    // Overriding equals() method
    public boolean equals(Object obj) {

        Student s = (Student) obj;

        if (this.rollNo == s.rollNo && this.name.equals(s.name)) {
            return true;
        } else {
            return false;
        }
    }
}

public class CompareStudents {

    public static void main(String[] args) {

        Student s1 = new Student(101, "Amit");
        Student s2 = new Student(101, "Amit");

        if (s1.equals(s2)) {
            System.out.println("Both students are equal");
        } else {
            System.out.println("Students are not equal");
        }
    }
}
