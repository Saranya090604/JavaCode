package in.sp.patterns;
public class PatternP {
    public static void main(String[] args) {
        int n = 5;
        for (int row = 1; row <= (n * 2) - 1; row++) {
            int rowChange = row > n ? (n * 2) - row : row;
            for (int space = 1; space <= rowChange - 1; space++)
                System.out.print(" ");
            for (int col = 1; col <= n - rowChange + 1; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
