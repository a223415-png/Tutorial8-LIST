import java.util.*;

public class TextAnalyzer {
    private List<String> wordList;
    private List<String> uniqueWords;
    private int totalWords;
    private int repeatedWordTypes;

    public TextAnalyzer(String passageInput) {
        wordList = new ArrayList<>();
        uniqueWords = new ArrayList<>();

        
        String[] words = passageInput.toLowerCase().split("\\W+");
        for (String w : words) {
            if (!w.isEmpty())
                wordList.add(w);
        }
        totalWords = wordList.size();
    }

    public void setUniqueWords() {
        repeatedWordTypes = 0;
        uniqueWords.clear();

        List<String> countedRepeated = new ArrayList<>();
        for (String word : wordList) {
            if (!uniqueWords.contains(word)) {
                uniqueWords.add(word);
            }
            else {
                if (!countedRepeated.contains(word)) {
                    countedRepeated.add(word);
                    repeatedWordTypes++;
                }
            }
        }
        Collections.sort(uniqueWords); // case-sensitive sort
    }

    public int getTotalWords() {
        return totalWords;
    }

    public int getRepeatedWordTypes() {
        return repeatedWordTypes;
    }

    public int getUniqueWordCount() {
        return uniqueWords.size();
    }

    public List<String> getSortedUniqueWords() {
        return uniqueWords;
    }
}
