package U4L3;

import java.util.Arrays;

public class Fibonacci {

    // instance variable

    private int[] sequence;

    public Fibonacci(int seqLen) {

        /* implement me */
        if (seqLen >= 2) {
            sequence = new int[seqLen];
            sequence[0] = 0;
            sequence[1] = 1;
            for (int i = 2; i < seqLen; i++) {
                sequence[i] = sequence[i-1] + sequence[i-2];
            }
        }

    }

    public int[] getSequence() {

        /* implement me */
        return sequence;
    }


    public int getIndexOf(int searchVal) {

        /* implement me */
        if (searchVal == 1) {
            return sequence[1];
        }

        for (int i =0; i< sequence.length; i++) {
            if (sequence[i] == searchVal) {
                return i;
            }
        }
        return -1;
    }


    public static String printableString(int[] numList) {

        String str = "[";



        // iterate through all elements, EXCEPT the last one (which we will

        // append after the loop); so terminate loop when i < numList - 1

        for (int i = 0; i < numList.length - 1; i++) {

            str += numList[i];

            str += ", ";

        }

        int lastIndex = numList.length - 1;

        str += numList[lastIndex];

        str += "]";



        return str;

    }


    public void extendBy(int howManyMore) {

        /* implement this method */
        int[] arr = new int[sequence.length + howManyMore];
        int count = 0;
        for (int i = 0; i < sequence.length; i++) {
            arr[i] = sequence[i];
            count++;
        }
        for (int i = count; i < arr.length; i++) {
            arr[i] = arr[i-1] + arr[i-2];
        }
        sequence = arr;


    }

    public String fibonacciString() {

        /* implement this method using the utility class */
        return printableString(sequence);

    }


}

