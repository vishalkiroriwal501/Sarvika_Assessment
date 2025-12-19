
 public class LeftTriangle {

    public static void main(String[] args) {
        int n = 7;
        // System.out.println("tringle:");
        for (int i = 0; i <= n; i++) {
            for (int j =0; j <= n; j++) {
                if (j>=n-i) {
                    System.out.print("* ");
                } else {
                    System.out.print("- ");
                }

            }
            System.out.println();
        }
    }
}
