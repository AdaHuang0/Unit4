package U4T9_ProgrammingChallenge;
import java.util.ArrayList;

public class Fix34 {
    public Fix34() {}

    public ArrayList<Integer> fix34(ArrayList<Integer> list) {
        int count3 = 0;
        int count4 = 0;
        for (int num : list) {
            if (num == 3) {
               count3++;
            }
            if (num == 4) {
                count4++;
            }

        }
        while (count3 > 0 && count4 > 0) {
            for (int i =0; i < list.size(); i++) {
                //if 3, remove a 4 and add it next to 3
                if (list.get(i) == 3 && list.get(i+1) != 4) {
//                    count4--;
//                    //if there's no more 4
//                    if (count4 < 0) {
//                        break;
//                    }
                    //remove and adding 4
                    for (int j = 0; j < list.size(); j++) {
                        if (j ==0 && list.get(j) == 4) {
                            list.remove(j);
                            list.add(i+1,4);
                        } else if (list.get(j) == 4 && list.get(j-1) != 3) {
                            list.remove(j);
                            list.add(i+1,4);
                        }
                    }
                    count3--;
                }
            }
        }
        return list;

    }

}