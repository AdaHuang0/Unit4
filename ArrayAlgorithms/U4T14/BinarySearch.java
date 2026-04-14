package U4T14;

public class BinarySearch {
    // implements binary search on the elements list for target,
    // and returns the index at which the target is found, or -1 if

    public static int binarySearch(int[] elements, int target) {
        if (elements.length ==0) {
            return -1;
        } else if ( elements.length ==1) {
            if (target != elements[0]) {
                return -1;
            } else {
                return 0;
            }
        }
        int loopCounter = 0; // for testing
        int leftIdx = 0;// TODO: assign this initial value
        int rightIdx = elements.length-1;
       // TODO: assign this initial value
        while ( leftIdx <= rightIdx) { // TODO: determine this condition (hint: see slides 61-63)
            loopCounter++; // for testing
            System.out.print(loopCounter + " "); // for testing
            int middleIdx = (int)((rightIdx+leftIdx)/2);
            // TODO: determine what this should be
            // TODO: write the rest of the code to compare middleIdx to the target
            // and adjust leftIdx and rightIdx as appropriate (see slides if needed)
            if (target > elements[middleIdx] ) {
                    leftIdx = middleIdx +1;
            }
            if (target < elements[middleIdx]) {

                    rightIdx = middleIdx - 1;

            }
            if (target == elements[middleIdx]) {
                return middleIdx;
            }

        }

        return -1; // not found

    }

}