//251RDB277 Paula Upeniece

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("251RDB277 Paula Upeniece");
        System.out.println("25. variants");

        double x, y;

        System.out.print("x=");
        x = sc.nextDouble();

        System.out.print("y=");
        y = sc.nextDouble();

        System.out.println("result:");

        boolean inCircle = (x - 3) * (x - 3) + (y - 3) * (y - 3) < 4.0;

        boolean inWhiteSquare = (x > 2 && x < 3 && y > 2 && y < 3);

        boolean inTriangle = (x > 5 && y > 4 && y < (-1.333 * x + 14.666));

        boolean isGrey = (inCircle && !inWhiteSquare) || inTriangle;

        if (isGrey)
            System.out.print("grey");
        else
            System.out.print("white");

        sc.close();
    }

}