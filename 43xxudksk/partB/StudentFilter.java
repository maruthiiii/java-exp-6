package partB;

import java.util.*;
import java.util.stream.*;

public class StudentFilter {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Aarav", 82),
            new Student("Meera", 74),
            new Student("Ravi", 91),
            new Student("Tanya", 65),
            new Student("Ishaan", 78)
        );

        System.out.println("Students scoring above 75%, sorted by marks:");
        students.stream()
            .filter(s -> s.getMarks() > 75)
            .sorted(Comparator.comparingDouble(Student::getMarks))
            .map(Student::getName)
            .forEach(System.out::println);
    }
}
