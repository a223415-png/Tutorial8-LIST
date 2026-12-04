import java.util.*;

public class NumOfWords {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String passage = scanner.nextLine();
        List<String> wordList = new ArrayList<>();

      
        String[] words = passage.split("\\W+");

        for (String w : words) {
            if (!w.isEmpty())
                wordList.add(w);
        }

        System.out.println("\nTotal number of words: " + wordList.size());
        scanner.close();
    }
}
