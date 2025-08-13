package nestedloops;

public class NestedLoops {

    //Nested Loopss
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println("");
        }

        System.out.println("******************");

        for (int i = 5; i > 0; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println("");
        }

        System.out.println("********************");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*" + " ");
            }
            System.out.println(" ");
        }
        for (int i = 5; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*" + " ");
            }
            System.out.println(" ");
        }

        System.out.println("-----------------------");

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i > j) {
                    System.out.print("  ");
                } else {
                    System.out.print(j + " ");
                }
            }
            System.out.println(" ");
        }

        System.out.println("--------------------");

        for (int i = 5; i > 0; i--) {
            for (int j = 1; j <= 5; j++) {
                if (i > j) {
                    System.out.print("  ");
                } else {
                    System.out.print(" *");
                }
            }
            System.out.println(" ");
        }

        System.out.println("-----------------------------");

        for (int i = 5; i > 0; i--) {
            for (int j = 1; j <= 5; j++) {
                if (i > j) {
                    System.out.print("  ");
                } else {
                    System.out.print(" *");
                }
            }
            System.out.println(" ");
        }
        for (int i = 2; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i > j) {
                    System.out.print("  ");
                } else {
                    System.out.print(" *");
                }
            }
            System.out.println(" ");
        }
        
        System.out.println("--------------------");
        
        for (int i = 1; i <= 5; i++)
        {
            // Print space in decreasing order
            for (int j = 5; j > i; j--)
            {
                System.out.print(" ");
            }
            // Print star in increasing order
            for (int k = 1; k <= (i * 2) - 1; k++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
