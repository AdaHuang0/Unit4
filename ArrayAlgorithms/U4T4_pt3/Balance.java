package U4T4_pt3;

public class Balance{

    public Balance(){}



    public boolean canBalance(int[] numList) {

//implements here
        int sum  = 0;
        int split = 0;
        int halfSum;
        for (int i = 0; i < numList.length; i++) {
            sum += numList[i];
        }
        halfSum = sum/2;
        int firstHalf = 0;
        for (int i = 0; i < numList.length; i++) {
            firstHalf += numList[i];
            if (firstHalf == halfSum) {
                split = i;
                break;
            }
        }
        int secHalf = 0;
        for (int i = (split+1); i < numList.length; i++) {
            secHalf+= numList[i];
        }
        if (secHalf == firstHalf) {
            return true;
        }
        return false;
    }

}
