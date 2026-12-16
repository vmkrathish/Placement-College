class Institution implements AutoCloseable {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("[BUILD] Institution created: " + name + " (" + location + ")");
    }

    @Override
    public void close() {
        System.out.println("[CLEANUP] Institution closed: " + name);
    }
}

class College extends Institution {
    String affiliatedUniversity;
    int numberOfDepartments;

    College(String name, String location, String affiliatedUniversity, int numberOfDepartments) {
        super(name, location);
        this.affiliatedUniversity = affiliatedUniversity;
        this.numberOfDepartments = numberOfDepartments;
        System.out.println("[BUILD] College created under " + affiliatedUniversity
                + " with " + numberOfDepartments + " departments");
    }

    @Override
    public void close() {
        System.out.println("[CLEANUP] College closed: " + affiliatedUniversity);
        super.close();
    }
}

class Department extends College {
    String deptName;
    String hod;

    Department(String name, String location, String affiliatedUniversity, int numberOfDepartments,
               String deptName, String hod) {
        super(name, location, affiliatedUniversity, numberOfDepartments);
        this.deptName = deptName;
        this.hod = hod;
        System.out.println("[BUILD] Department created: " + deptName + " (HOD: " + hod + ")");
    }

    @Override
    public void close() {
        System.out.println("[CLEANUP] Department closed: " + deptName);
        super.close();
    }
}


public class UniversityHierarchyDemo {
    public static void main(String[] args) {
        try (Department dept = new Department(
                "Anna University Campus",
                "Chennai",
                "Anna University",
                12,
                "Computer Science and Engineering",
                "Dr. Karthik")) {
            System.out.println("--- Department active: " + dept.deptName + " ---");
        }
    }
}