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

        StudentRegistry r = new StudentRegistry();
        r.add(new Student("Ерасыл", 90));
        r.add(new Student("Айман", 75));
        r.add(new Student("Бакыт", 90));
        r.add(new Student("Дана", 82));
        r.add(new Student("Нурлан", 60));


        // ===== Частотный словарь =====

        System.out.println("gradeFrequency() = " + r.gradeFrequency());
        System.out.println("пустой реестр: gradeFrequency() = " + new StudentRegistry().gradeFrequency());

        // ===== LRU-кэш на 3 =====
        // Прогноз (ДО запуска), впиши «кэш» или «список»:
        // Аня  — список
        // Бек  — список
        // Вика — список
        // Аня  — список
        // Дана — кэш
        // Бек  — список
        System.out.println("findByName(\"Аня\") = " + reg.findByName("Аня"));
        System.out.println("findByName(\"Бек\") = " + reg.findByName("Бек"));
        System.out.println("findByName(\"Вика\") = " + reg.findByName("Вика"));
        System.out.println("findByName(\"Аня\") = " + reg.findByName("Аня"));
        System.out.println("findByName(\"Дана\") = " + reg.findByName("Дана"));
        System.out.println("findByName(\"Бек\") = " + reg.findByName("Бек"));

        // ===== Крайние случаи =====
        System.out.println("findByName(\"Нет такого\") = " + reg.findByName("Нет такого"));
        try {
            reg.findByName(null);
        } catch (IllegalArgumentException e) {
            System.out.println("findByName(null) → " + e.getMessage());
        }

        LruCache<String, Integer> c = new LruCache<>(2);   // стол на 2 места

        c.put("X", 1);
        c.put("Y", 2);
        System.out.println(c);   // {X=1, Y=2}

        c.get("X");              // обратились к X → он стал «свежим»
        System.out.println(c);   // {Y=2, X=1}

        c.put("Z", 3);           // мест 2, а элементов 3 → выкинуть самого старого
        System.out.println(c);   // {X=1, Z=3}  ← Y ушёл «в шкаф»
    }
}

//1 вопрос я не использовал твой метод