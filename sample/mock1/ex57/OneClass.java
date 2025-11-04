class OneClass { double value = 25.0; }
class Main {
    public static void main(String[] args) {
        OneClass one = new OneClass();              // (A)
        OneClass another = one;
        float x = 25.0F;
        float y = x;
        one.value -= 10;                            // (B)
        x *= 2;                                     // (C)
        System.out.println(x + ":" + y + ":"
                + one.value + ":" + another.value);
    }
}
