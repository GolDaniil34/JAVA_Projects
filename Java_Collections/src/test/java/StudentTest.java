import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    public void testConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {new Student(0, "Bob", 5);});
        assertThrows(IllegalArgumentException.class, () -> {new Student(-1, "Bob", 5);});
        assertThrows(NullPointerException.class, () -> {new Student(1, null, 5);});
        assertThrows(IllegalArgumentException.class, () -> {new Student(1, "", 5);});
        assertThrows(IllegalArgumentException.class, () -> {new Student(1, "Bob", -1);});
        assertThrows(IllegalArgumentException.class, () -> {new Student(1, "Bob", 11);});
        assertThrows(IllegalArgumentException.class, () -> {new Student(1, "Bob", Double.NaN);});
        assertDoesNotThrow(() -> {new Student(1, "Bob", 0);});
        assertDoesNotThrow(() -> {new Student(1, "Bob", 10);});
    }

    @Test
    public void testGet() {
        Student student = new Student(123, "Bob", 5);
        assertEquals(123, student.getId());
        assertEquals("Bob", student.getName());
        assertEquals(5, student.getGrade());
    }
}
