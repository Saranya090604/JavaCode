package in.sp.patterns;
public class PatternN {
    public static void main(String[] args) {
        int n = 5;
        for (int row = 5; row >= 1; row--) {
            for (int i = 1; i <= n - row; i++)
                System.out.print(" ");
            for (int col = 1; col <= row * 2 - 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

