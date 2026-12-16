class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Student extends Person {
    String rollNumber;
    String department;

    Student(String name, int age, String rollNumber, String department) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.department = department;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber + ", Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;

    GraduateStudent(String name, int age, String rollNumber, String department,
                    double cgpa, String thesisTitle) {
        super(name, age, rollNumber, department);
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    String getResultClass() {
        if (cgpa >= 8.5) {
            return "Distinction";
        } else if (cgpa >= 7.0) {
            return "First Class";
        } else {
            return "Pass";
        }
    }

    @Override
    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa + ", Thesis: " + thesisTitle);
        System.out.println("Result: " + getResultClass());
    }
}

public class StudentResultSystem {
    public static void main(String[] args) {
        GraduateStudent s1 = new GraduateStudent(
                "Ananya", 23, "CS201", "Computer Science", 9.1, "Neural Networks for Speech");
        GraduateStudent s2 = new GraduateStudent(
                "Rohan", 24, "EE114", "Electrical Engineering", 7.6, "Smart Grid Load Balancing");
        GraduateStudent s3 = new GraduateStudent(
                "Meera", 22, "ME089", "Mechanical Engineering", 6.4, "Solar Thermal Collectors");

        GraduateStudent[] students = {s1, s2, s3};
        for (GraduateStudent s : students) {
            s.display();
            System.out.println("----------------------------------------");
        }
    }
}