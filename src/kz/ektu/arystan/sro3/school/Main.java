package kz.ektu.arystan.sro3.school;
public class Main {
    public static void main(String[] args) {
        School school = new School();
        school.addStudent("Алия", 20);
        school.addStudent("Бекзат", 17);
        school.addStudent("Динара", 19);
        school.showStudents();
    }
}
