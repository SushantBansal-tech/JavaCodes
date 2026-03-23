//package LAB2;
import java.util.*;
public class university {
static class University {
    String name;
    int ranking;

    University(String name, int ranking) {
        this.name = name;
        this.ranking = ranking;
    }
}

static class Faculty extends University {
    String facultyName;

    Faculty(String universityName, int universityRanking, String facultyName) {
        super(universityName, universityRanking);
        this.facultyName = facultyName;
    }

    void details() {
        System.out.println("Faculty Details:");
        System.out.println("University Name: " + name);
        System.out.println("University Ranking: " + ranking);
        System.out.println("Faculty Name: " + facultyName);
    }
}

static class Department extends Faculty {
    String chairman;

    Department(String universityName, int universityRanking, String facultyName, String chairman) {
        super(universityName, universityRanking, facultyName);
        this.chairman = chairman;
    }

    void details() {
        super.details();
        System.out.println("Chairman: " + chairman);
    }

    void display() {
        System.out.println("Department Display:");
        details();
    }
}


    public static void main(String[] args) {
        Department department = new Department("NIT JALANDHAR ", 46, "Computer Science", "Dr. Vijay");
        department.display();
    }
}
