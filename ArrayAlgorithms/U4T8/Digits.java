package U4T8;
import java.util.ArrayList;

public class Digits {
    /**
     * The list of digits from the number used to construct this object.
     * The digits appear in the list in the same order in which they appear in the original number.
     */
    private ArrayList<Integer> digitList;

    /**
     * Constructs a Digits object that represents num.
     * PRECONDITION: num >= 0
     */
    public Digits(int num) {
        /* to be implemented in part (a) */
        String nums = "" + num;
        digitList = new ArrayList<>(nums.length());
        for (int i =0; i< nums.length();i++) {
            digitList.add(Integer.parseInt(nums.substring(i,i+1)));
        }
    }

    // GETTER METHOD: added to enable test code (not provided in original FRQ)
    public ArrayList<Integer> getDigitList() {
        return digitList;
    }

    /**
     * Returns true if the digits in this Digits object are in strictly increasing order;
     * false otherwise.
     */
    public boolean isStrictlyIncreasing() {

        /* to be implemented in part (b) */

        int check = digitList.get(0);
        for ( int i =1; i< digitList.size();i++) {
            if (digitList.get(i) < check) {
                return false;
            } else {
                check = digitList.get(i);
            }
        }
        return true;

    }
}
