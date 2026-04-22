package U4T19;

public class Main {
    public static void main(String[] args) {
        int[][] testArr1 = { // true

                {1, 2, 3, 4},

                {1, 3, 4, 5},

                {3, 4, 5, 6}

        };

        int[][] testArr2 = { // true

                {1, 2, 3, 4},

                {2, 3, 4, 6},

                {3, 4, 5, 6}

        };

        int[][] testArr3 = { // true

                {7, 7, 3, 4},

                {2, 3, 4, 5},

                {3, 4, 5, 6}

        };

        int[][] testArr4 = { // true

                {1, 2, 3, 4},

                {2, 3, 4, 5},

                {3, 4, 2, 2}

        };

        int[][] testArr5 = { // true

                {1, 2, 3, 4, 5},

                {2, 3, 9, 5, 6},

                {3, 4, 9, 6, 7},

                {4, 5, 6, 7, 8}

        };

        int[][] testArr6 = { // true

                {1, 2, 3, 4, 5},

                {2, 3, 4, 5, 6},

                {3, 4, 1, 1, 7},

                {4, 5, 6, 7, 8}

        };

        int[][] testArr7 = { // true

                {1, 2, 3, 4, 5},

                {2, 3, 4, 5, 6},

                {3, 4, 5, 6, 8},

                {4, 5, 6, 7, 8}

        };

        int[][] testArr8 = { // true

                {1, 2, 3, 4, 5},

                {2, 3, 4, 5, 6},

                {3, 4, 5, 6, 7},

                {4, 5, 6, 8, 8}

        };

        int[][] testArr9 = { // false

                {1, 2, 3, 4},

                {2, 3, 4, 5},

                {3, 4, 5, 6}

        };

        int[][] testArr10 = { // false

                {1, 2, 3, 4, 5},

                {2, 3, 4, 5, 6},

                {3, 4, 5, 6, 7},

                {4, 5, 6, 7, 8}

        };

        boolean test1 = Algorithm2DArrays.consecutive(testArr1);

        System.out.println(test1);

        boolean test2 = Algorithm2DArrays.consecutive(testArr2);

        System.out.println(test2);

        boolean test3 = Algorithm2DArrays.consecutive(testArr3);

        System.out.println(test3);

        boolean test4 = Algorithm2DArrays.consecutive(testArr4);

        System.out.println(test4);

        boolean test5 = Algorithm2DArrays.consecutive(testArr5);

        System.out.println(test5);

        boolean test6 = Algorithm2DArrays.consecutive(testArr6);

        System.out.println(test6);

        boolean test7 = Algorithm2DArrays.consecutive(testArr7);

        System.out.println(test7);

        boolean test8 = Algorithm2DArrays.consecutive(testArr8);

        System.out.println(test8);

        boolean test9 = Algorithm2DArrays.consecutive(testArr9);

        System.out.println(test9);

        boolean test10 = Algorithm2DArrays.consecutive(testArr10);

        System.out.println(test10);

        if (test1 && test2 && test3 && test4 && test5 && test6 && test7 && test8 && !test9 && !test10) {

            System.out.println("\n--- ALL TESTS PASS! ---");

        } else {

            System.out.println("\n!!");
        }
    }
}
