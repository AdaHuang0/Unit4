package U4T4_pt3;

public class FindMode{

    public FindMode(){}



    public int mode(int[] numList) {

//implements here
        for (int i =0; i < numList.length; i++) {
            int check = numList[i];
            int count = 0;
            for (int j =0; j < numList.length; j++) {
                if (j == i) {

                } else if (check == numList[j]) {
                    count++;
                }

            }
        }

        return -1;
    }

}
