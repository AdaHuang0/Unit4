package U4T9_ProgrammingChallenge;
import java.util.ArrayList;



public class ParseSentence {

    public ParseSentence() {}

    public ArrayList<String> parseSentence(String sentence) {
        String word = "";
        ArrayList<String> newSen = new ArrayList<String>();
        for (int i =0; i < sentence.length(); i++) {
            if (!sentence.substring(i, i+1).equals(" ")) {
                word += sentence.substring(i, i+1);
            } else if (sentence.substring(i, i+1).equals(" ")) {
                newSen.add(word);
                word = "";
            }



        }
        newSen.add(word);
        return newSen;
    }

}