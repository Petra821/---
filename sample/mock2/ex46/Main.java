public class Main {
    public static void main(String[] args) {
        int i = 1; final int j = 5;
        var x = 5;
        System.out.println(
            switch (x) {                                // (A)
                case 3 & 5: yield "B";                  // (B)
                case i: yield "C";                      // (C)
                case j: yield "D";                      // (D)
                default: throw new RuntimeException();  // (E)
            });
    }
}
