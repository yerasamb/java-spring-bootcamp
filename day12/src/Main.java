public class Main {
    public static void main(String[] args) {
        System.out.println(UniqueWords.toWords("Java, java! JAVA."));
        System.out.println(UniqueWords.uniqueWords("Java, java! JAVA."));
        System.out.println(UniqueWords.sortedUnique("Aiman,Yssayer!,Oknar>>,Bakir..."));
        System.out.println(UniqueWords.duplicates("Ana, Hum,Ana<,Mike,kyle,Mike"));

        System.out.println(UniqueWords.common("Ajax, sor, part, Yeras!!", "hum, urr, Yeras, Ajax"));
    }
}