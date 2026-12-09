import java.util.*;

public class Main {
    public static void main(String[] args) {
        StudentRegistry reg = new StudentRegistry();
        reg.add(new Student("Ерасыл", 90));
        reg.add(new Student("Айман", 75));
        reg.add(new Student("Бакыт", 90));
        reg.add(new Student("Дана", 82));
        reg.add(new Student("Нурлан", 60));

        System.out.println("sortedByName() = " + reg.sortedByName());
        System.out.println("ranking() = " + reg.ranking());
        System.out.println("top(2) = " + reg.top(2));
        System.out.println("top(0) = " + reg.top(0));
        System.out.println("top(10) = " + reg.top(10));

        try {
            reg.top(-1);
            System.out.println("top(-1) = исключения не было ");
        } catch (IllegalArgumentException e) {
            System.out.println("top(-1) -> исключение: " + e.getMessage());
        }

        try {
            new Student("Ерасыл", 101);
            System.out.println("new Student(\"Ерасыл\", 101) = исключения не было ");
        } catch (IllegalArgumentException e) {
            System.out.println("grade = 101 -> исключение: " + e.getMessage());
        }

        Set<Student> onlyGrade = new TreeSet<>(Comparator.comparingInt(Student::grade));
        onlyGrade.addAll(reg.ranking());
        System.out.println("TreeSet только по оценке, size = " + onlyGrade.size());

        Set<Student> gradeThenName = new TreeSet<>(Comparator.comparingInt(Student::grade).thenComparing(Student::name));
        gradeThenName.addAll(reg.ranking());
        System.out.println("TreeSet по оценке + thenComparing, size = " + gradeThenName.size());
    }
}

//1 вопрос я не использовал твой метод