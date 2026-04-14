package U4T9_ProgrammingChallenge;

import java.util.ArrayList;

public class RemoveDuplicates {
    public RemoveDuplicates() {}

    public void removeDuplicates(ArrayList<Integer> intList) {

        for (int i = 0; i < intList.size(); i++) {
            int check = intList.get(i);
            int j = i+1;
            while (j < intList.size()) {
                if (check == intList.get(j)) {
                    intList.remove(j);
                    continue;
                }
                j++;
            }
        }
    }
}
