package U4L3;

public class ArrayAlgorithms {


    public static String longestString(String[] stringList) {

        // IMPLEMENT ME using an enhanced for loop
        String longest = stringList[0];
        for (String str : stringList) {
            if (str.length() >= longest.length()) {
                longest = str;
            }
        }
        return longest;
    }


    public static boolean containsPositive(int[] numList) {

        // IMPLEMENT ME using an enhanced for loop and early return
        for (int num : numList) {
            if (num > 0) {
                return true;
            }
        }
        return false;
    }

}
