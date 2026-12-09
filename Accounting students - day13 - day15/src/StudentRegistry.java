import java.util.*;

public class StudentRegistry {
    List<Student> students = new ArrayList<>();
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
    // то будем сравнивать по именам(как в 2 теории сет может не посчитать другой элемент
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
}
