import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Set<Student> students = new HashSet<>();

        // Создание студентов
        Map<String, Integer> grades1 = new HashMap<>();
        grades1.put("Математика", 5);
        grades1.put("Физика", 4);

        Map<String, Integer> grades2 = new HashMap<>();
        grades2.put("Математика", 2);
        grades2.put("Физика", 3);

        students.add(new Student("Иванов", 101, 1, grades1));
        students.add(new Student("Петров", 102, 1, grades2));
        students.add(new Student("Сидоров", 101, 2));

        for (Student s : students) {
            if (s.getName().equals("Сидоров")) {
                s.addGrade("Математика", 4);
                s.addGrade("Физика", 5);
            }
        }

        StudentManager.printStudents(students, 1);

        StudentManager.removePoorStudents(students);

        StudentManager.promoteStudents(students);


        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Иванов", "+7-999-123-45-67");
        phoneBook.add("Петров", "+7-999-234-56-78");
        phoneBook.add("Иванов", "+7-999-345-67-89");
        phoneBook.add("Сидоров", "+7-999-456-78-90");
        phoneBook.add("Иванов", "+7-999-567-89-01");

        System.out.println("Телефоны Иванова: " + phoneBook.get("Иванов"));
        System.out.println("Телефоны Петрова: " + phoneBook.get("Петров"));
        System.out.println("Телефоны Смирнова: " + phoneBook.get("Смирнов"));
    }
}