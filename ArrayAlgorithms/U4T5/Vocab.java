package U4T5;

public class Vocab {

    private String[] theVocab;

    public Vocab(String[] vocab) {
        theVocab = vocab;
    }

    public boolean findWord(String str) {
        for (String word : theVocab) {
            if (word.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public int countNotInVocab(String[] wordArray) {
        int count = 0;
        for (int i = 0; i < wordArray.length; i++) {
            if (findWord(wordArray[i]) == false) {
                count++;
            }
        }
        return count;
    }

    public String[] notInVocab(String[] wordArray) {
        String[] str = new String[countNotInVocab(wordArray)];
        int count = 0;
        for (int i = 0; i < wordArray.length; i++) {
            if (findWord(wordArray[i]) == false) {
                str[count] = wordArray[i];
                count++;
            }

        }
        return str;
    }

    public String[] getTheVocab() {
        return theVocab;
    }

}



