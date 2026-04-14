package U4T9_ProgrammingChallenge;
import java.util.ArrayList;

public class Modes {

    public Modes() {}

    public ArrayList<Integer> modes(int[] numList) {
        int mode = 0;
        int currC = 0;
        int pastC = 0;
        ArrayList<Integer> mod = new ArrayList<Integer>();
        for (int i = 0; i < numList.length; i++) {

            for (int j = 0; j < numList.length; j++) {
                if ( j != i && numList[i] == numList[j]) {
                    currC++;
                }
            }
            if (currC > pastC) {
                mod.clear();
                mod.add(numList[i]);
//                if (mod.isEmpty()) {
//                    mod.add(numList[i]);
//                } else {
//                    mod.set(mod.size()-1, numList[i] );
//                }

            }
            if (currC == pastC && !mod.contains(numList[i])) {

                mod.add(numList[i]);

            }
            if (currC == numList.length-1) {
                mod.clear();
                mod.add(numList[i]);
                return mod;
            }
            pastC = currC;
            currC = 0;

        }
        boolean same = true;
        for (int num : numList) {
            if (mod.contains(num)) {
                same = true;
            } else {
                same = false;
                break;
            }
        }


        if (same) {
            mod.clear();
        }
        return mod;

    }

}