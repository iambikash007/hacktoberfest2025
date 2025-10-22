public class PlusStarSimple {
    public static void main(String[] args) {
        int n = 7; // preferred: odd number for a symmetric plus
        if (args.length > 0) {
            try { n = Integer.parseInt(args[0]); }
            catch (NumberFormatException e) { /* keep default */ }
        }
        if (n % 2 == 0) n++; // make it odd if user passed even

        int mid = n / 2;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == mid || j == mid) System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
