package U4T9_ProgrammingChallenge;

import java.util.ArrayList;

public class NotAlone {

    public NotAlone() {}

    public void notAlone(ArrayList<Integer> list, int val) {
        for (int i = 0; i < list.size(); i++) {
            if ((list.get(i) != list.get(i-1)) && (i+1 < list.size()) && (i-1 >= 0) && (list.get(i) != list.get(i+1))) {
                if ( list.get(i) == val) {
                    if (i == (list.size()-1)) {
                        list.set(i, list.get(i-1));
                    }  else if (i == 0) {
                        list.set(i, list.get(i+1));
                    } else {
                        if ( list.get(i-1) > list.get(i+1)) {
                            list.set(i, list.get(i-1));
                        } else {
                            list.set(i, list.get(i+1));
                        }
                    }
                }

            }

        }
    }

}