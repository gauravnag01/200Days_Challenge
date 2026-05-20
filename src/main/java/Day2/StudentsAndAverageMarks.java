package Day2;

import java.util.ArrayList;
import java.util.List;

public class StudentsAndAverageMarks {
    public record Student(
            String name,
            float eng_marks,
            float hin_marks,
            float mat_marks,
            float sci_marks)
    {
        public float averageMarks() {
            return (eng_marks + hin_marks + mat_marks + sci_marks)/4;
        }
    }
    void main(){
        List<Student> students = new ArrayList<Student>();
        students.add(new Student("Gaurav Nag",42.3f,39.5f,47.9f,49.1f));
        students.add(new Student("Salman",23.3f,34.6f,40.5f,40.1f));
        students.forEach(student ->
                System.out.println(student.name() + " Average Marks: " + student.averageMarks())
        );
    }
}
