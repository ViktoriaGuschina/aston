import java.util.*;

public class Student {
    private String name;
    private int group;
    private int course;
    private Map<String, Integer> subjectGrades;

    public Student(String name, int group, int course) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.subjectGrades = new HashMap<>();
    }

    public Student(String name, int group, int course, Map<String, Integer> subjectGrades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.subjectGrades = new HashMap<>(subjectGrades);
    }

    public String getName() {
        return name;
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    public void addGrade(String subject, int grade) {
        subjectGrades.put(subject, grade);
    }

    public double getAverageGrade() {
        if (subjectGrades.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int grade : subjectGrades.values()) {
            sum += grade;
        }
        return (double) sum / subjectGrades.size();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    public int getGroup() {
        return group;
    }

    public void setGroup(int group) {
        this.group = group;
    }
}