package partA;

import java.util.*;

public class EmployeeSorter {
    public static void main(String[] args) {
        List<Employee> list = Arrays.asList(
            new Employee("Alice", 30, 70000),
            new Employee("Bob", 25, 50000),
            new Employee("Charlie", 28, 60000)
        );

        System.out.println("Sorted by Name:");
        list.stream().sorted((e1, e2) -> e1.getName().compareTo(e2.getName()))
            .forEach(Employee::display);

        System.out.println("\nSorted by Age:");
        list.stream().sorted(Comparator.comparingInt(Employee::getAge))
            .forEach(Employee::display);

        System.out.println("\nSorted by Salary (Descending):");
        list.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
            .forEach(Employee::display);
    }
}
