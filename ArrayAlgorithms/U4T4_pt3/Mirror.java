package U4T4_pt3;

public class Mirror{

    public Mirror(){}



    public String mirrorEnds(String numList) {

//implements here
        String str = "";
        String backwards= "";
        for (int i = numList.length(); i > 0; i--) {
            backwards += numList.substring(i-1, i);
        }
        if (numList.equals(backwards)) {
            return numList;
        } else {
            for (int j = 1; j < numList.length(); j++) {
                if (numList.substring(0,j).equals(numList.substring((numList.length()-j-1)))) {
                    str = numList.substring(0,j);
                }
            }
        }

        return str;
    }

    }
