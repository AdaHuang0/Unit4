package U4T10Pt2;
import java.util.ArrayList;
public class WordPairList {
    private ArrayList<WordPair> allPairs;

    public WordPairList (String[] words) {
        for (int i = 0; i < words.length-1; i++) {
            for (int j = i+1; j < words.length; j++) {
                WordPair p = new WordPair(words[j], words[j+1] );
                allPairs.add(p);

            }

        }


    }

    public int numMatches () {
        int count =0;
        for (WordPair pair : allPairs) {
            if (pair.getFirst().equals(pair.getSecond())) {
               count++;
            }
        }
        return count;

    }

}
