package U7T3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> words = new ArrayList<String>();
        words.add("candle");
        words.add("dandelion");
        words.add("eagle");
        words.add("garage");
        words.add("hamburger");
        words.add("imitate");
        words.add("jello");


        String sum = "";

        // use an index-based for loop here to sum up the numbers in nums
        for (int i = words.size()-1;i >0;i-- ) {
            sum += words.get(i) + "\n";
        }

//        for (String word : words) {
//            if (word.charAt(0)== 'h') {
//                break;
//            }
//            sum += word;
//        }

        System.out.println(sum);  // TEST: this should print 225




    }
}
