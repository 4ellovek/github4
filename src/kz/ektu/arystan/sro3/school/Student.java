package kz.ektu.arystan.sro3.school;

public class Student {
    private String name;
    private int age;
    public Student(String name, int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Возраст должен быть не менее 18 лет.");
        }
        this.name = name;
        this.age = age;
    }
    public String toString() {
        return name + " (" + age + ")";
    }
}
