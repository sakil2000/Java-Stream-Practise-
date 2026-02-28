package com.collection.practise;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CollectionDemo {

    public static void main(String[] args) {
        
        // --- Integer and String Operations ---
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8);
        System.out.println("Even Numbers: " + getEvenNumbers(numbers));
        System.out.println("Squared Numbers: " + getSquareNumbers(numbers));

        List<Integer> duplicateNumbers = List.of(1, 1, 2, 2, 3, 4, 4);
        System.out.println("Distinct Numbers: " + removeDuplicates(duplicateNumbers));

        List<Integer> sumNumbers = List.of(10, 20, 30, 40);
        System.out.println("Sum of Numbers: " + getSum(sumNumbers));

        List<String> input = List.of("sakil", "john", "ram");
        System.out.println("Uppercase Names: " + convertToUppercase(input));

        List<Integer> dcNumbers = List.of(5, 2, 8, 1);
        System.out.println("Original: " + dcNumbers + " | Descending: " + sortDescending(dcNumbers));

        System.out.println("\n--------------------------------------------------\n");

        // --- Student Operations ---
        List<Student> students = new ArrayList<>();
        students.add(new Student(2, "Alan", 80));
        students.add(new Student(3, "Harish", 60));
        students.add(new Student(4, "Ganesh", 90));
        students.add(new Student(5, "Kevin", 95));
        students.add(new Student(6, "Muthu", 50));

        System.out.println("1. Passed Students (>60):");
        getPassedStudents(students).forEach(System.out::println);

        System.out.println("\n2. Only Student Names:");
        getStudentNames(students).forEach(System.out::println);

        System.out.println("\n3. Highest Mark: " + getHighestMark(students));

        System.out.println("\n4. Sorted by Marks (Ascending):");
        sortMarksAscending(students).forEach(System.out::println);

        System.out.println("\n5. Number of Students Passed: " + countStudentsAboveSixty(students));

        System.out.println("\n6. Failed Students (<60):");
        getFailedStudents(students).forEach(System.out::println);

        System.out.println("\n7. Sorted by Marks (Descending):");
        sortMarksDescending(students).forEach(System.out::println);

        System.out.println("\n8. Top Three Students:");
        getTopThreeStudents(students).forEach(System.out::println);

        System.out.println("\n9. Did anyone score full marks (100)? " + hasPerfectScore(students));

        System.out.println("\n10. Class Average Marks: " + getAverageMarks(students));
    }

   
    static List<Integer> getEvenNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(e -> e % 2 == 0)
                .collect(Collectors.toList());
    }

    static List<Integer> getSquareNumbers(List<Integer> numbers) {
        return numbers.stream()
                .map(e -> e * e)
                .collect(Collectors.toList());
    }

    static List<Integer> removeDuplicates(List<Integer> numbers) {
        return numbers.stream()
                .distinct()
                .collect(Collectors.toList());
    }

    static int getSum(List<Integer> numbers) {
        return numbers.stream()
                .reduce(0, (x, y) -> x + y);
    }

    static List<String> convertToUppercase(List<String> input) {
        return input.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
    }

    static List<Integer> sortDescending(List<Integer> input) {
        return input.stream()
                .sorted((a, b) -> b - a)
                .collect(Collectors.toList());
    }

    // ==========================================
    // STUDENT HELPER METHODS
    // ==========================================
    static List<Student> getPassedStudents(List<Student> students) {
        return students.stream()
                .filter(e -> e.getMarks() > 60)
                .collect(Collectors.toList());
    }

    static List<String> getStudentNames(List<Student> students) {
        return students.stream()
                .map(Student::getName)
                .collect(Collectors.toList());
    }

    static int getHighestMark(List<Student> students) {
        return students.stream()
                .max((s1, s2) -> s1.getMarks().compareTo(s2.getMarks()))
                .get()
                .getMarks();
    }

    static List<Student> sortMarksAscending(List<Student> students) {
        return students.stream()
                .sorted((s1, s2) -> s1.getMarks() - s2.getMarks())
                .collect(Collectors.toList());
    }

    static long countStudentsAboveSixty(List<Student> students) {
        return students.stream()
                .filter(e -> e.getMarks() > 60)
                .count();
    }

    static List<Student> getFailedStudents(List<Student> students) {
        return students.stream()
                .filter(e -> e.getMarks() < 60)
                .collect(Collectors.toList());
    }

    static List<Student> sortMarksDescending(List<Student> students) {
        return students.stream()
                .sorted((s1, s2) -> s2.getMarks() - s1.getMarks())
                .collect(Collectors.toList());
    }

    static List<Student> getTopThreeStudents(List<Student> students) {
        return students.stream()
                .sorted((s1, s2) -> s2.getMarks() - s1.getMarks())
                .limit(3)
                .collect(Collectors.toList());
    }

    static boolean hasPerfectScore(List<Student> students) {
        return students.stream()
                .anyMatch(e -> e.getMarks() == 100);
    }

    static double getAverageMarks(List<Student> students) {
        return students.stream()
                .mapToDouble(Student::getMarks)
                .average()
                .orElse(0);
    }
}

class Student {
    Integer id;
    String name;
    Integer marks;

    public Student(Integer id, String name, Integer marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getMarks() { return marks; }
    public void setMarks(Integer marks) { this.marks = marks; }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
    }
}