package U4T9_ProgrammingChallenge;

import java.util.ArrayList;

public class ShiftLeft {
    public ShiftLeft() {}

    public ArrayList<Integer> shiftLeft(ArrayList<Integer> list) {
        if (list.size() >= 2) {
            int temp = list.get(0);
            list.remove(0);
            list.add(temp);
        } else {
            return list;
        }
        return list;
    }

}