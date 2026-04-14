package U4T9_ProgrammingChallenge;

import java.util.ArrayList;

public class SameFirstLast {

    public SameFirstLast() {}



    public boolean sameFirstLast(ArrayList<Integer> list) {
        if (list.size() == 0) {
            return true;
        }
        if (list.get(0) == list.get(list.size()-1)) {
            return true;
        }
        return false;

    }

}
