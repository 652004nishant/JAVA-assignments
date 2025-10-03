import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Student {
    String name;
    double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class StudentStreamOperations {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Anandi", 82));
        students.add(new Student("Rohan", 68));
        students.add(new Student("Meera", 91));
        students.add(new Student("Amit", 77));

        List<String> topStudents = students.stream()
                .filter(s -> s.marks > 75)       // Filter students with marks > 75
                .sorted((s1, s2) -> Double.compare(s1.marks, s2.marks)) // Sort by marks ascending
                .map(s -> s.name)                // Extract names
                .collect(Collectors.toList());

        System.out.println("Students scoring above 75% sorted by marks:");
        topStudents.forEach(System.out::println);
    }
}
