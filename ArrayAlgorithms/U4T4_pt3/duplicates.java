package U4T4_pt3;

public class duplicates{

    public duplicates(){}


    public boolean hasDuplicates(int[] numList) {

//implements here
        for (int i =0; i < numList.length; i++) {
            for (int j = 0; j< numList.length; j++) {
                if (j == i) {

                } else if ( numList[i] == numList[j]) {
                    return true;
                }
            }
        }
        return false;
    }

}
