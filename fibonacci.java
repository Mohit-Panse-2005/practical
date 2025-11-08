import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int[] result = fibWithSteps(n);
        System.out.println("Fibonacci(" + n + ") = " + result[0]);
        System.out.println("Step count = " + result[1]);
        sc.close();
    }

    static int[] fibWithSteps(int n) {
        int steps = 0;
        if (n == 0) return new int[]{0, 0};
        if (n == 1) return new int[]{1, ++steps};

        int a = 0, b = 1, c = 0;
        steps = 1; // for initializations
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
            steps++;
        }
        return new int[]{b, steps};
    }
}
