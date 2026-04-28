package U4T21;

public class Main {
    public static int iterativeFib(int n){
        int x1 = 0;
        int x2 = 0;
        for (int i =0; i <= n; i++) {
            if (i == 0) {
                x1 = 0;
            }
            if (i== 1) {
                x2 = 1;
            }
            int temp = x2;
            x2 += x1;
            x1 = temp;
        }
        return x2;

    }

}
