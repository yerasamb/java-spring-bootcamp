public class Main {
    public static void main(String[] args) {
        System.out.println("uniqueWords(\"Java, java! JAVA.\") = " + UniqueWords.uniqueWords("Java, java! JAVA."));
        System.out.println("uniqueWords(\"!!! ...\") = " + UniqueWords.uniqueWords("!!! ..."));
        System.out.println("uniqueWords(\"\") = " + UniqueWords.uniqueWords(""));
        System.out.println("sortedUnique(\"Aiman, Yssayer! Oknar, Bakir\") = " + UniqueWords.sortedUnique("Aiman, Yssayer! Oknar, Bakir"));
        System.out.println("duplicates(\"кот пёс кот мышь пёс кот\") = " + UniqueWords.duplicates("кот пёс кот мышь пёс кот"));
        System.out.println("common(\"я учу java\", \"java учу я тоже\") = " + UniqueWords.common("я учу java", "java учу я тоже"));
        System.out.println("common(\"java java java\", \"spring\") = " + UniqueWords.common("java java java", "spring"));


        String myText = "Ерас, Amanb, hy!, hi, HY , IO... , io";
        System.out.println("uniqueWords(myText) = " + UniqueWords.uniqueWords(myText));
        System.out.println("duplicates(myText) = " + UniqueWords.duplicates(myText));

        try {
            UniqueWords.uniqueWords(null);
            System.out.println("uniqueWords(null) = исключения не было ");
        } catch (IllegalArgumentException e) {
            System.out.println( "uniqueWords(null) -> исключение: " + e.getMessage());
        }
    }
}