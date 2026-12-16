import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ValidatorTest {
    static class User {
        @NotNull
        @Size(min = 3, max = 10)
        String name = "Bob";

        @Range(min = 18, max = 120)
        int age = 18;

        @Email
        String email = "bob@gmail.com";
    }

    static class InvalidSizeUser {
        @Size(min = 10, max = 3)
        String name = "Bob";
    }

    static class InvalidSizeTypeUser {
        @Size(min = 3, max = 10)
        int age = 18;
    }

    static class InvalidRangeUser1 {
        @Range(min = 120, max = 18)
        int age = 18;
    }

    static class InvalidRangeUser2 {
        @Range(min = Double.NaN, max = Double.POSITIVE_INFINITY)
        int age = 18;
    }

    static class InvalidRangeTypeUser {
        @Range(min = 18, max = 120)
        String name = "Bob";
    }

    static class InvalidEmailTypeUser {
        @Email
        int email = 123;
    }

    static class Parent {
        @NotNull
        private String parentName = "Parent";
    }

    static class Child extends Parent {
        @NotNull
        private String childName = "Child";

        @NotNull
        static String staticName = null;
    }

    @Test
    void validateUserTest1() {
        User user = new User();
        ValidationResult result = Validator.validate(user);
        assertTrue(result.isValid());
        assertTrue(result.getErrors().isEmpty());
    }

    @Test
    void validateUserTest2() {
        User user = new User();
        user.name = "Bbboooobbb";
        user.age = 120;
        ValidationResult result = Validator.validate(user);
        assertTrue(result.isValid());
        assertTrue(result.getErrors().isEmpty());
    }

    @Test
    void validateUserTest3() {
        User user = new User();
        user.name = null;
        user.age = 150;
        user.email = "@nullcomgmail";
        ValidationResult result = Validator.validate(user);
        assertEquals(3, result.getErrors().size());
        List<String> fieldNames = result.getErrors().stream()
                .map(x -> x.fieldName())
                .toList();
        assertTrue(fieldNames.contains("name"));
        assertTrue(fieldNames.contains("age"));
        assertTrue(fieldNames.contains("email"));
        List<String> annotationsNames = result.getErrors().stream()
                .map(x -> x.annotationName())
                .toList();
        assertTrue(annotationsNames.contains("NotNull"));
        assertTrue(annotationsNames.contains("Range"));
        assertTrue(annotationsNames.contains("Email"));
    }

    @Test
    void validateInvalidSizeUserTest() {
        InvalidSizeUser user = new InvalidSizeUser();
        assertThrows(ValidationConfigurationException.class, () -> Validator.validate(user));
    }

    @Test
    void validateInvalidSizeTypeUserTest() {
        InvalidSizeTypeUser user = new InvalidSizeTypeUser();
        assertThrows(ValidationConfigurationException.class, () -> Validator.validate(user));
    }

    @Test
    void validateInvalidRangeUser1Test() {
        InvalidRangeUser1 user = new InvalidRangeUser1();
        assertThrows(ValidationConfigurationException.class, () -> Validator.validate(user));
    }

    @Test
    void validateInvalidRangeUser2Test() {
        InvalidRangeUser2 user = new InvalidRangeUser2();
        assertThrows(ValidationConfigurationException.class, () -> Validator.validate(user));
    }

    @Test
    void validateInvalidRangeTypeUserTest() {
        InvalidRangeTypeUser user = new InvalidRangeTypeUser();
        assertThrows(ValidationConfigurationException.class, () -> Validator.validate(user));
    }

    @Test
    void validateInvalidEmailTypeUserTest() {
        InvalidEmailTypeUser user = new InvalidEmailTypeUser();
        assertThrows(ValidationConfigurationException.class, () -> Validator.validate(user));
    }

    @Test
    void validateChildTest() throws IllegalAccessException {
        Child child = new Child();
        ValidationResult result = Validator.validate(child);
        assertTrue(result.isValid());
        assertTrue(result.getErrors().isEmpty());
        Field[] fields = Parent.class.getDeclaredFields();
        for (Field field : fields) {
            if (field.getName().equals("parentName")) {
                field.setAccessible(true);
                field.set(child, null);
            }
        }
        ValidationResult result2 = Validator.validate(child);
        assertEquals(1, result2.getErrors().size());
        assertEquals("parentName", result2.getErrors().get(0).fieldName());
        assertEquals("NotNull", result2.getErrors().get(0).annotationName());
    }

    @Test
    void validateImmutabilityTest() {
        User user = new User();
        user.name = null;
        ValidationResult result = Validator.validate(user);
        assertThrows(UnsupportedOperationException.class, () -> result.getErrors().clear());
    }

    @Test
    void validateNullTest() {
        assertThrows(NullPointerException.class, () -> Validator.validate(null));
    }

    @Test
    void validateNotNullTest() {
        User user = new User();
        user.name = null;
        ValidationResult result = Validator.validate(user);
        assertEquals(1, result.getErrors().size());
        assertEquals("name", result.getErrors().get(0).fieldName());
        assertEquals("NotNull", result.getErrors().get(0).annotationName());
    }

    @Test
    void validateSizeSmallTest() {
        User user = new User();
        user.name = "Vi";
        ValidationResult result = Validator.validate(user);
        assertEquals(1, result.getErrors().size());
        assertEquals("name", result.getErrors().get(0).fieldName());
        assertEquals("Size", result.getErrors().get(0).annotationName());
    }

    @Test
    void validateSizeBigTest() {
        User user = new User();
        user.name = "Bbbbbooooobbbbb";
        ValidationResult result = Validator.validate(user);
        assertEquals(1, result.getErrors().size());
        assertEquals("name", result.getErrors().get(0).fieldName());
        assertEquals("Size", result.getErrors().get(0).annotationName());
    }

    @Test
    void validateRangeLessTest() {
        User user = new User();
        user.age = 17;
        ValidationResult result = Validator.validate(user);
        assertEquals(1, result.getErrors().size());
        assertEquals("age", result.getErrors().get(0).fieldName());
        assertEquals("Range", result.getErrors().get(0).annotationName());
    }

    @Test
    void validateRangeMoreTest() {
        User user = new User();
        user.age = 121;
        ValidationResult result = Validator.validate(user);
        assertEquals(1, result.getErrors().size());
        assertEquals("age", result.getErrors().get(0).fieldName());
        assertEquals("Range", result.getErrors().get(0).annotationName());
    }

    @Test
    void validateEmailTest1() {
        User user = new User();
        user.email = "bobgmail.com";
        ValidationResult result = Validator.validate(user);
        assertEquals(1, result.getErrors().size());
        assertEquals("email", result.getErrors().get(0).fieldName());
        assertEquals("Email", result.getErrors().get(0).annotationName());
    }

    @Test
    void validateEmailTest2() {
        User user = new User();
        user.email = "@bobgmail.com";
        ValidationResult result = Validator.validate(user);
        assertEquals(1, result.getErrors().size());
        assertEquals("email", result.getErrors().get(0).fieldName());
        assertEquals("Email", result.getErrors().get(0).annotationName());
    }

    @Test
    void validateEmailTest3() {
        User user = new User();
        user.email = "bob@gmailcom";
        ValidationResult result = Validator.validate(user);
        assertEquals(1, result.getErrors().size());
        assertEquals("email", result.getErrors().get(0).fieldName());
        assertEquals("Email", result.getErrors().get(0).annotationName());
    }
}
