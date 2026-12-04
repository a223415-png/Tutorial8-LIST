import java.util.*;

public class WordFrequencies {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String passage = scanner.nextLine();

        String[] words = passage.split("\\W+");
        List<Data> list = new ArrayList<>();
        int total = 0;

        for (String w : words) {
            if (w.isEmpty())
                continue;
            total++;

            // look for the word in the list
            Data found = null;
            for (Data d : list) {
                if (d.getWord().equals(w)) {
                    found = d;
                    break;
                }
            }

            if (found == null)
                list.add(new Data(w));                      
            else
                found.setFreq(found.getFreq() + 1);         
        }

        // sort in ascending order of word (uppercase letters come before lowercase)
        Collections.sort(list, Data.WordComparator);

        int repeated = 0;
        Data mostUsed = null;

        for (Data d : list) {
            System.out.println(d.getWord() + "(" + d.getFreq() + ")");
            if (d.getFreq() > 1)
                repeated++;
            if (mostUsed == null || d.getFreq() > mostUsed.getFreq())
                mostUsed = d;
        }

        System.out.println("Total words: " + total);
        System.out.println("Number of repeated words: " + repeated);
        System.out.println("Number of unique words: " + list.size());
        if (mostUsed != null)
            System.out.println("Most used word: " + mostUsed.getWord());

        scanner.close();
    }
}
