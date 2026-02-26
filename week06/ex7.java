package week06;

public class ex7 {
    public static void main(String[] args) {
        MathDemo mdem = new MathDemo();
        System.out.println(mdem.factorial(13));
    }
}

class MathDemo {
    int min (int a, int b) {
        return (a > b) ? b : a;
    }

    int max (int a, int b) {
        return (a > b) ? a : b;
    }

    int sum (int[] args) {
        int sum = 0;
        for (int i = 0; i < args.length; i++) {
            sum += args[i];
        }

        return sum;
    }

    float mean (int[] args) {
        return (1.0f * sum(args)) / args.length;
    }

    int factorial (int n) {
        if (n > 12) {
            System.out.println("The number " + n + " is too big, and cannot be contained within a signed 32-bit integer. Please, input a number less or equal to 12. Returning -1.");
            return -1;
        }
        int res = 1;
        for (int i = 1; i <= n; i++) {
            res *= i;
        }

        return res;
    }
}





