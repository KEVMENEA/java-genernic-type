package generics.javamegenernictype.main;

import generics.javamegenernictype.Person;
import generics.javamegenernictype.School;
import generics.javamegenernictype.Student;
import generics.javamegenernictype.Teacher;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class SchoolSystem {
    public static  void main(String[] args) {
        School<Person> school = getPersonSchool();

        school.getData().forEach(person -> {
            System.out.println("Name:" + person.getName());
            System.out.println("Gender: " + person.getGender());
            System.out.println("Height: " + person.getHeight());

            // information of subtype
            if (person instanceof Student obj) {
                System.out.println("Score: " + obj.getScore());
            } else if (person instanceof Teacher obj) {
                System.out.println("Salary: " + obj.getSalary());
            } else {
                System.out.println("Information Valid");
            }
            System.out.println("---------------");
        });
    }

    private static School<Person> getPersonSchool() {
        Person student = new Student("Dara", "male", 1.9F, 99.90);
        Person teacher = new Teacher("Menea", "Female", 1.9F, BigDecimal.valueOf(1500));

        Person student2 = new Student("Thida", "Female", 1.4F, 99.80);
        Person teacher2 = new Teacher("Yary", "Female", 1.4F, BigDecimal.valueOf(1200));

        List<Person> people = new ArrayList<>();
        people.add(student);
        people.add(teacher);
        people.add(student2);
        people.add(teacher2);


        School<Person> school = new School<>();
        school.setData(people);
        return school;
    }
}
