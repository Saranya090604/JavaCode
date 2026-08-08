package in.sp.patterns;
public class PatternJ {
    public static void main(String[] args) {
        int n = 5;
        for(int row=1; row<= n * 2 - 1; row++){
            int rowChange = row > n ? (n*2) -row : row;
            for(int j=1; j<= rowChange; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
