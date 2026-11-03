import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import static org.junit.jupiter.api.Assertions.*;

public class StudentUtilsTest {

    @Test
    public void findStudentsByGradeRangeTest(){
        HashMap<Integer, Student> students = new HashMap<>();
        students.put(1,new Student(1,"Alex",5));
        students.put(2,new Student(2,"Bob",7));
        students.put(3,new Student(3,"David",8.5));
        students.put(4,new Student(4,"Jack",9));
        students.put(5,new Student(5,"Daniil",10));
        assertThrows(NullPointerException.class, () -> {StudentUtils.findStudentsByGradeRange(null, 5, 6);});
        assertThrows(IllegalArgumentException.class, () -> {StudentUtils.findStudentsByGradeRange(students, -1, 6);});
        assertThrows(IllegalArgumentException.class, () -> {StudentUtils.findStudentsByGradeRange(students, 5, 11);});
        assertThrows(IllegalArgumentException.class, () -> {StudentUtils.findStudentsByGradeRange(students, 9, 6);});
        assertThrows(IllegalArgumentException.class, () -> {StudentUtils.findStudentsByGradeRange(students, Double.NaN, 6);});
        assertThrows(IllegalArgumentException.class, () -> {StudentUtils.findStudentsByGradeRange(students, 5, Double.NaN);});
        List<Student> studentsList = StudentUtils.findStudentsByGradeRange(students, 6, 9);
        boolean mk1 = false;
        boolean mk2 = false;
        boolean mk3 = false;
        boolean mk4 = false;
        for (Student student : studentsList) {
            if (student.getId() == 2) {
                mk1 = true;
            }
            if (student.getId() == 3) {
                mk2 = true;
            }
            if (student.getId() == 4) {
                mk3 = true;
            }
        }
        if (studentsList.size() == 3) {
            mk4 = true;
        }
        assertTrue(mk1 && mk2 && mk3  && mk4);
        assertEquals(5, students.size());
        studentsList.add(new Student(6, "Tom", 8));
        assertEquals(4, studentsList.size());
        assertEquals(5, students.size());
    }

    @Test
    public void getTopNStudentsByIdTest() {
        TreeMap<Integer, Student> students = new TreeMap<>(Collections.reverseOrder());
        students.put(1,new Student(1,"Alex",5));
        students.put(2,new Student(2,"Bob",7));
        students.put(3,new Student(3,"David",8.5));
        students.put(4,new Student(4,"Jack",9));
        students.put(5,new Student(5,"Daniil",10));
        assertThrows(NullPointerException.class, () -> {StudentUtils.getTopNStudentsById(null, 5);});
        assertThrows(IllegalArgumentException.class, () -> {StudentUtils.getTopNStudentsById(students, -1);});
        List<Student> studentsList = StudentUtils.getTopNStudentsById(students, 0);
        assertTrue(studentsList.isEmpty());
        studentsList = StudentUtils.getTopNStudentsById(students, 3);
        assertEquals(3, studentsList.size());
        String s = "";
        for (Student student : studentsList) {
            s += student.getId();
        }
        assertEquals("543", s);
        studentsList.add(new Student(6, "Tom", 8));
        assertEquals(4, studentsList.size());
        assertEquals(5, students.size());
        studentsList = StudentUtils.getTopNStudentsById(students, 10);
        assertEquals(5, studentsList.size());
        TreeMap<Integer, Student> emptyStudents = new TreeMap<>(Collections.reverseOrder());
        assertTrue(StudentUtils.getTopNStudentsById(emptyStudents, 3).isEmpty());
    }
}
