public class Student {
    private final int id;
    private final String name;
    private final double grade;

    public Student(int id, String name, double grade) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be greater than zero");
        }
        if (name == null) {
            throw new NullPointerException("Name must not be null");
        }
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        if (Double.isNaN(grade) || grade < 0 || grade > 10) {
            throw new IllegalArgumentException("Grade must be between 0 and 10");
        }
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getGrade() {
        return grade;
    }
}
