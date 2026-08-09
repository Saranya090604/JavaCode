package in.sp.patterns;
public class PatternO {
    public static void main(String[] args) {
        int n = 5;
        for (int row = 1; row <= n * 2 - 1; row++) {
            int rowChange = row > n ? (n * 2) - row : row;
            for (int i = 1; i <= n - rowChange; i++)
                System.out.print(" ");
            for (int col = 1; col <= rowChange * 2 - 1; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
