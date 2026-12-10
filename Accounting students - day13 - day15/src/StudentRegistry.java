import java.util.*;

public class StudentRegistry {
    List<Student> students = new ArrayList<>();
    LruCache<String, Student> cache = new LruCache<>(3);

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
        List<Integer> grades = new ArrayList<>();
        for(Student s : students){
            grades.add(s.grade());
        }
        System.out.println(grades);
        Map<Integer, Integer> myMap = new HashMap<>();
        int count = 1;
        for(int i : grades){
            if(myMap.containsKey(i)){
                count++;
                myMap.put(i, count);
            }else{
                myMap.put(i, 1);
            }
        }

        return myMap;
    }

    Student findByName(String name) {
        if (name == null) throw new IllegalArgumentException("Name can not be null");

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
}
