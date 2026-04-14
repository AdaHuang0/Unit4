package U4T4_pt3;

public class primes{



    public primes(){}


    public int howManyPrimes(int[] numList) {

//implements here
        int numPri = 0;
        boolean pri = true;
        for (int i =0; i < numList.length; i++) {
            if (numList[i] > 1) {
                for (int j = 2; j < numList[i]; j++) {

                    if ((numList[i] % j == 0)) {
                        pri = false;
                        break;
                    }

                }
                if (pri) {
                    numPri++;
                }

            }
        }
        return numPri;

    }

}