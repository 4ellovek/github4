package kz.ektu.arystann.sro3.grades;
import java.util.HashMap;
import java.util.Map;
public class GradeChecker {
    public static void findGrade(Map<String, Integer> grades, String student)
            throws StudentNotFoundException, LowGradeException {

        if (!grades.containsKey(student)) {
            throw new StudentNotFoundException("Студент " + student + " не найден.");
        }

        int grade = grades.get(student);
        if (grade < 50) {
            throw new LowGradeException("Оценка " + student + " ниже проходного балла: " + grade);
        }

        System.out.println(student + " сдал экзамен с оценкой " + grade);
    }
    public static void main(String[] args) {
        Map<String, Integer> grades = new HashMap<>();
        grades.put("Алия", 90);
        grades.put("Бекзат", 40);

        try {
            findGrade(grades, "Алия");
            findGrade(grades, "Бекзат");
            findGrade(grades, "Динара");
        } catch (StudentNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (LowGradeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}