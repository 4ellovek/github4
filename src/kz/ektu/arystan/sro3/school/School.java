package kz.ektu.arystan.sro3.school;
import java.util.ArrayList;
import java.util.List;
public class School {
    private List<Student> students = new ArrayList<>();

    public void addStudent(String name, int age) {
        try {
            Student student = new Student(name, age);
            students.add(student);
            System.out.println("Добавлен: " + name + " (" + age + ")");
        } catch (InvalidAgeException e) {
            System.out.println("Ошибка для " + name + ": " + e.getMessage());
        }
    }

    public void showStudents() {
        System.out.println("Список студентов: " + students);
    }
}
