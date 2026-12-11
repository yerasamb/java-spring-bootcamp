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
        r.add(new Student("Аня", 90));
        r.add(new Student("Бек", 75));
        r.add(new Student("Вика", 90));
        r.add(new Student("Дана", 100));
        r.add(new Student("Ерлан", 60));


        // ===== Частотный словарь =====

        System.out.println("gradeFrequency() = " + r.gradeFrequency());
        System.out.println("пустой реестр: gradeFrequency() = " + new StudentRegistry().gradeFrequency());

        // ===== LRU-кэш на 3 =====
        // Прогноз (ДО запуска), впиши «кэш» или «список»:
        // Аня  — список
        // Бек  — список
        // Вика — список
        // Аня  — кэш
        // Дана — список
        // Бек  —  список
        System.out.println("findByName(\"Аня\") = " + r.findByName("Аня"));
        System.out.println("findByName(\"Бек\") = " + r.findByName("Бек"));
        System.out.println("findByName(\"Вика\") = " + r.findByName("Вика"));
        System.out.println("findByName(\"Аня\") = " + r.findByName("Аня"));
        System.out.println("findByName(\"Дана\") = " + r.findByName("Дана"));
        System.out.println("findByName(\"Бек\") = " + r.findByName("Бек"));

        // ===== Крайние случаи =====
        System.out.println("findByName(\"Нет такого\") = " + r.findByName("Нет такого"));
        try {
            r.findByName(null);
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


        // ===== День 15: очередь на пересдачу =====
        StudentRegistry q = new StudentRegistry();
        q.add(new Student("Аня", 90));
        q.add(new Student("Бек", 45));
        q.add(new Student("Вика", 55));
        q.add(new Student("Ерлан", 30));
        q.add(new Student("Дана", 45));

        PriorityQueue<Student> retake = q.retakeQueue();
        System.out.println("println(retakeQueue()) = " + retake);

        System.out.print("retakeQueue по poll: ");
        while (!retake.isEmpty()) {
            Student s = retake.poll();
            System.out.print(s.name() + "(" + s.grade() + ") ");
        }
        System.out.println();
        System.out.println("после цикла retake.size() = " + retake.size());

        // крайние случаи: пересдавать некому
        StudentRegistry allPassed = new StudentRegistry();
        allPassed.add(new Student("Гульнар", 60));
        allPassed.add(new Student("Жанна", 95));
        System.out.println("все сдали: retakeQueue() = " + allPassed.retakeQueue());
        System.out.println("пустой реестр: retakeQueue() = " + new StudentRegistry().retakeQueue());

        // ===== День 15: последние поиски =====
        q.findByName("Аня");
        q.findByName("Бек");
        q.findByName("Вика");
        q.findByName("Аня");
        q.findByName("Дана");
        System.out.println("recentSearches() = " + q.recentSearches());

        q.findByName("Нет такого");
        System.out.println("после поиска несуществующего: recentSearches() = " + q.recentSearches());
    }
}
