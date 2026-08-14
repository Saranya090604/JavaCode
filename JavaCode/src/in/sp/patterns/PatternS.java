package in.sp.patterns;
public class PatternS {
    public static void main(String[] args) {
        int n = 5;
        for (int row = 1; row <= 2 * n - 1; row++) {
            int rowChange = row > n ? (n * 2) - row : row;
            for (int space = 1; space <= n - rowChange; space++) {
                System.out.print(" ");
            }
            for (int col = 1; col <= 2 * rowChange - 1; col++) {
                if (col == 1 || col == 2 * rowChange - 1)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}
