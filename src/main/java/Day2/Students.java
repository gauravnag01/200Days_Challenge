package Day2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Students {
    public record Student(
            String stu_name,
            String stu_ID,
            float stu_marks) {
    }

    void main() {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Gaurav Nag", "ME001", 45.8f));
        students.add(new Student("Akash Nag", "ME002", 43.2f));
        students.add(new Student("Atul Nag", "ME003", 45.8f));
        students.add(new Student("Burak Sharma", "ME004", 43.2f));
        students.add(new Student("Rahul Sharma", "ME005", 46.8f));
        students.add(new Student("Raj Sharma", "ME006", 41.8f));
        students.add(new Student("Rajiv Sharma", "ME007", 42.8f));
        students.add(new Student("Rajpal Sharma", "ME008", 46.1f));
        students.add(new Student("Rajesh Sharma", "ME009", 46.3f));
        students.add(new Student("Rajendra Sharma", "ME010", 46.8f));
        students.stream().max(Comparator.comparing(Student::stu_marks))
                .ifPresent(System.out::println);

    }
}
