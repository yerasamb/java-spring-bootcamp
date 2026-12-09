import java.util.*;

public class UniqueWords {
    static List<String> toWords(String text){
        if(text == null) throw new IllegalArgumentException("It can not be null");
        List<String> words;
        List<String> res = new ArrayList<>();
         text = text.toLowerCase();
        words = List.of(text.split("[^\\p{L}\\p{N}]+"));
        for(String w : words){
            if(!w.isBlank()){
                res.add(w);
            }
        }
        return res;
    }
    static Set<String> uniqueWords(String text){
        List<String> words = toWords(text);
        //потому что нам надо вывести как точно так же
        LinkedHashSet<String> w = new LinkedHashSet<>(words);
         return w;
    }

    static Set<String> sortedUnique(String text){
        List<String> words = toWords(text);
        TreeSet<String> t = new TreeSet<>(words);
        return t;
    }

    static Set<String> duplicates(String text){
        List<String> words = toWords(text);
        Set<String> seen = new HashSet<>();
        Set<String> res = new HashSet<>();
        for(String s : words){
            if(!seen.add(s)){
                res.add(s);
            }
        }
        return res;
    }

    static Set<String> common(String a, String b){
        List<String> word1 = toWords(a);
        List<String> word2 = toWords(b);

        Set<String> set1 = new HashSet<>(word1);
        Set<String> set2 = new HashSet<>(word2);

        List<String> copy1 = new ArrayList<>(set1);
        List<String> copy2 = new ArrayList<>(set2);

        List<String> complete = new ArrayList<>();
        complete.addAll(copy1);
        complete.addAll(copy2);

        Set<String> seen = new HashSet<>();
        Set<String> res = new HashSet<>();

        for(String s : complete){
            if(!seen.add(s)){
                res.add(s);
            }
        }
        return res;
    }
}
