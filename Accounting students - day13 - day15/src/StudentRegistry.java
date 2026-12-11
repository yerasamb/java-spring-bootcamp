import java.util.*;

public class StudentRegistry {
    List<Student> students = new ArrayList<>();
    LruCache<String, Student> cache = new LruCache<>(3);
    // ArrayDeque, а не ArrayList: добавляем в начало (addFirst) и удаляем с конца (removeLast).
    // У ArrayList add(0, x) сдвигает все элементы вправо — O(n).
    // ArrayDeque — кольцевой массив: двигается только индекс начала, оба конца за O(1).

    Deque<String> recent = new ArrayDeque<>();


    void add(Student s){
        if(s == null) throw new IllegalArgumentException("This can not be null");
        students.add(s);
    }
    List<Student> sortedByName(){
        List<Student> copy = new ArrayList<>(students);
        Collections.sort(copy);
        return copy;
    }
    //потому что если у нас совпадет баллы
    // срабатывает только когда первое сравнение вернуло 0.
    List<Student> ranking(){

      Comparator<Student> byGrade =Comparator.comparingInt(Student::grade).reversed()
                .thenComparing(Student::name);
      List<Student> copy = new ArrayList<>(students);
      copy.sort(byGrade);
       return copy;
    }

    List<Student> top(int n){
        if(n < 0) throw new IllegalArgumentException("Ranking can not be lower than 0");
        List<Student> rank = ranking();
        int count = Math.min(n, rank.size());
        List<Student> result = new ArrayList<>();
        for(int i = 0; i < count;i++){
            result.add(rank.get(i));
        }
        return result;
    }

    Map<Integer, Integer> gradeFrequency(){
        // TreeMap, а не HashMap: TreeMap хранит ключи отсортированными,
        // поэтому оценки выводятся по возрастанию (60, 75, 82, 90).
        // HashMap порядок не гарантирует.
        Map<Integer, Integer> myMap = new TreeMap<>();
        for(Student i : students){
            int grade = i.grade();
            if(myMap.containsKey(grade)){
                myMap.put(grade, myMap.get(grade) + 1);
            }else{
                myMap.put(grade, 1);
            }
        }
        return myMap;
    }

    Student findByName(String name) {
        if (name == null) throw new IllegalArgumentException("Name can not be null");


        recent.remove(name);
        recent.addFirst(name);
        if(recent.size() > 3){
            recent.removeLast();
        }
        Student cached = cache.get(name);
        if (cached != null) {
            System.out.println("кэш: " + name);
            return cached;
        }

        System.out.println("поиск по списку: " + name);
        for (Student s : students) {
            if (s.name().equals(name)) {
                cache.put(s.name(), s);
                return s;
            }
        }
        return null;
    }

    PriorityQueue<Student> retakeQueue(){
        Comparator<Student> lowFirst = Comparator.comparingInt(Student::grade)
                .thenComparing(Student::name);
        PriorityQueue<Student> myQueue = new PriorityQueue<>(lowFirst);
        for(Student s : students){
            if(s.grade() < 60){
                myQueue.offer(s);
            }
        }

        return myQueue;
    }

    List<String> recentSearches(){
        return new ArrayList<>(recent);
    }
}
