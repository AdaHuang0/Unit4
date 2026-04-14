package U4T9_ProgrammingChallenge;

import java.util.ArrayList;

public class ZeroFront {

    public ZeroFront() {}

    public void zeroFront(ArrayList<Integer> list) {

        for (int i = 0 ; i < list.size(); i++) {
            if (list.get(i) == 0) {
                list.remove(i);
                list.add(0, 0);
            }
        }

    }

}