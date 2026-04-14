package U4T9_ProgrammingChallenge;

import java.util.ArrayList;

public class SwapEnds {

    public SwapEnds() {}

    public void swapEnds(ArrayList<Integer> list) {
        if (list.size() > 1) {
            int temp = list.get(0);
            list.set(0, list.get(list.size()-1));
            list.set(list.size()-1,temp);
        }

    }

}