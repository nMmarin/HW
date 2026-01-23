package files;

import java.io.Serializable;

public class Employee implements Serializable {

    private String firstName;
    private String lastName;
    private int age;
    private String position;

    public Employee(String firstName, String lastName, int age, String position) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.position = position;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public String toFileString() {
        return firstName + ";" + lastName + ";" + age + ";" + position;
    }

    public static Employee fromFileString(String line) {
        String[] parts = line.split(";");
        return new Employee(
                parts[0],
                parts[1],
                Integer.parseInt(parts[2]),
                parts[3]
        );
    }

    @Override
    public String toString() {
        return firstName + " " + lastName +
                ", возраст: " + age +
                ", должность: " + position;
    }
}
