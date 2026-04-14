public class ArrayAlgorithms {
    /** Returns the average of all values in numList as a double.

     *

     *  PRECONDITION: numList.length > 0

     */

    public static double average(int[] numList) {

        // IMPLEMENT ME
        int sum=0;
        for (int i =0; i < numList.length; i++) {
            sum += numList[i];
        }
        return ((double)sum / numList.length);
    }

    public static int minimum(int[] numList) {

        // IMPLEMENT ME
        int min = numList[0];
        for (int i =0; i< numList.length; i++) {
            if (numList[i] < min) {
                min = numList[i];
            }
        }
        return min;
    }

    /** Returns the number of Strings in strList that contain the target.

     *

     *  PRECONDITION: strList.length > 0

     */

    public static int howManyContain(String[] strList, String target) {

        // IMPLEMENT ME
        int count =0;
        for (int i =0; i < strList.length; i++) {
            if (strList[i].contains(target)) {
                count++;
            }
        }
        return count;

    }

    /** Returns an array containing all characters in myStr, in order.

     *

     *  PRECONDITION: myStr.length() > 0

     */

    public static String[] stringToArray(String myStr) {

        // IMPLEMENT ME
        String[] list = new String[myStr.length()];
        for (int i = 0; i < myStr.length(); i++) {
            list[i]= myStr.substring(i, i+1);
        }
        return list;
    }

    /**  This method checks each Person in the people array, and if they

     *  are an adult (at least 18 years old), they introduce themselves

     *  (i.e. by calling the introduce() method)

     *

     *  PRECONDITION: people.length > 0

     */

    public static void introduceAdults(Person[] people) {

        // IMPLEMENT ME!
        for (int i = 0; i < people.length;  i++) {
            if (people[i].getAge() >= 18) {
                people[i].introduce();
            }
        }
    }

    /** Prints each String in wordList, on its own line, in reverse order;

     *  the characters of each string are also reversed.

     *

     *  PRECONDITION: wordList.length > 0

     */

    public static void reversePrint(String[] wordList) {

        // IMPLEMENT ME
        for (int i = wordList.length-1; i >= 0; i--) {
            for (int j = wordList[i].length()-1; j >= 0; j--) {
                System.out.print(wordList[i].charAt(j));
            }
            System.out.println("");
        }

    }

    /** Returns a new array containing all elements from arr1 combined with

     *  all elements from arr2; arr1's elements should be followed by

     *  arr2's elements

     *

     *  PRECONDITION: arr1.length > 0, arr2.length > 0

     */

    public static int[] combine(int[] arr1, int[] arr2) {

    // IMPLEMENT ME
        int[] combine = new int[arr1.length + arr2.length-1];
        int pos = 0;

        for (int i = 0; i < arr1.length; i++) {
            combine[i] = arr1[i];
            pos = i;
        }
        for (int j =0; j < arr2.length; j++) {
            combine[pos] = arr2[j];
            pos++;
        }
        return combine;

    }

    /** Changes the first and last element of nums to be num

     *

     *  THIS METHOD MUTATES (MODIFIES) ORIGINAL ARRAY

     * PRECONDITION: nums.length > 0

     */

    public static void bookEnd(int[] nums, int num) {


        // IMPLEMENT ME
        nums[0] = num;
        nums[nums.length-1] = num;

    }
    /** Multiplies each number in numList by multiplier.

     *

     *  THIS METHOD MUTATES (MODIFIES) ORIGINAL ARRAY

     *  PRECONDITION: numList.length > 0

     */

    public static void multiplyBy(int[] numList, int multiplier) {

        // IMPLEMENT ME
        for (int i = 0;  i < numList.length; i++) {
            numList[i] = numList[i] * multiplier;
        }
    }

    /** Returns an array of ints where each element is the product

     *  of the corresponding element in numList and multiplier.

     *  THIS METHOD DOES NOT MUTATE (MODIFY) ORIGINAL ARRAY

     *  PRECONDITION: numList.length > 0

     */

    public static int[] multiplyByNoModify(int[] numList, int multiplier) {

        // IMPLEMENT ME
        int[] list = new int[numList.length];
        for (int i = 0; i < numList.length; i++) {
            list[i] = multiplier * numList[i];

        }
        return list;
    }

    /** Adds a "!" to the end of each String in wordList.  However, if a

     *  a string already ends in an exclamation point, do NOT add another.

     *

     *  THIS METHOD MUTATES (MODIFIES) ORIGINAL ARRAY

     *  PRECONDITION: wordList.length > 0

     */

    public static void addExclamation(String[] wordList) {

        // IMPLEMENT ME
        for (int i =0; i < wordList.length; i++) {
            if (!wordList[i].substring(wordList[i].length()-1).equals("!")) {
                wordList[i] += "!";
            }

        }

    }

    public static boolean[] isFreezing(int[] tempList) {

        // IMPLEMENT ME
        boolean[] list = new boolean[tempList.length];
        for (int i = 0; i < tempList.length; i++) {
            if (tempList[i] <= 32) {
                list[i] = true;
            } else {
                list[i] = false;
            }
        }
        return list;
    }


    public static void shiftLeft(int[] numList) {

        // IMPLEMENT ME
        int[] shift = new int[numList.length];

        for (int i = 0; i < numList.length-1; i++) {
            shift[i] = numList[i+1];
        }
        shift[shift.length-1] = numList[0];
        for (int i = 0 ; i < numList.length; i++) {
            numList[i] = shift[i];
        }

        /*     public static void shiftLeft(int[] numList) {

        // IMPLEMENT ME
        int temp = numList[numList.length-1];
        for (int i = 0; i < numList.length-1; i++) {
            numList[i] = numList[i+1];
        }
        numList[0] = temp;
    }

         */
    }

    public static void shiftRight(int[] numList) {

        // IMPLEMENT ME
        int temp = numList[numList.length-1];
        for (int i = numList.length-1; i > 0; i--) {
            numList[i] = numList[i-1];
        }
        numList[0] = temp;
    }

    public static void reverse(int[] numList) {

        // IMPLEMENT ME: You should solve this two different ways; see below
        int[] reverse = new int[numList.length];
        for (int i = 0; i < numList.length; i++) {
            reverse[i] = numList[numList.length -1 -i];

        }
        for (int i = 0; i < numList.length; i++) {
            numList[i] = reverse[i];
        }

//        int start = 0;
//        int end = numList.length -1;
//        while (start < end) {
//            int temp = numList[start];
//            numList[start] = numList[end];
//            numList[end] = temp;
//            start++;
//            end--;
//        }
    }

}
