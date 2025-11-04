public class Main {
    public static void main(String... args) {
        var list = new String[][]{{"Amy", "Clara"}, {"Lewis", null}};
        for (var i = 0; i < list.length ; i++) {
            for (var j = 0; j < 2; j++) {
                System.out.print(list[i][j] + ":");
            }
        }
    }
}
