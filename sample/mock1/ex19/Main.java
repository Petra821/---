public class Main {
    public static void main(String[] args) {
        int c = 'c';
        String text = "";
        switch (c) {
            case 97:
            case 98:
                text = "a | b | "; break;
            case 99:
            case 100:
                text = "c | d | "; break;
            case 101:
                text = "e | ";     break;
            default:
                text = "the others";
        }
    }
}
