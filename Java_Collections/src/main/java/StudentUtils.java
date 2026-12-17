import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;

public class StudentUtils {
    private StudentUtils() {}

    public static List<Student> findStudentsByGradeRange(Map<Integer, Student> students, double minGrade, double maxGrade) {
        if (students == null) {
            throw new NullPointerException("students cannot be null");
        }
        if (Double.isNaN(maxGrade) || Double.isNaN(minGrade) || minGrade > maxGrade || minGrade < 0 || maxGrade > 10) {
            throw new IllegalArgumentException("Grade must be between 0 and 10");
        }
        List<Student> studentList = new ArrayList<>();
        for (Student student : students.values()) {
            if (student.getGrade() < minGrade || student.getGrade() > maxGrade) {
                continue;
            }
            studentList.add(student);
        }
        return studentList;
    }

    public static List<Student> getTopNStudentsById(NavigableMap<Integer, Student> students, int n) {
        if (students == null) {
            throw new NullPointerException("Student list is null");
        }
        if (n < 0) {
            throw new IllegalArgumentException("Number of students must be >= 0");
        }
        List<Student> studentList = new ArrayList<>();
        int cnt = 0;
        for (Student student : students.values()) {
            if (cnt >= n) {
                break;
            }
            studentList.add(student);
            cnt++;
        }
        return studentList;
    }
}
