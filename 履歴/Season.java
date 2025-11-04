public enum Season {
    SPRING("花見"), SUMMER("海"), FALL("紅葉"), WINTER("鍋");

    private String activity;

    Season(String activity) {
        this.activity = activity;
    }

    public String getActivity() {
        return activity;
    }
    public static void main(String[] args) {
        System.out.println(SPRING);
        System.out.println(Season.SPRING);
        System.out.println(Season.SPRING.getActivity());
        System.out.println(values());
        System.out.println(java.util.Arrays.toString(values()));
        SPRING.maffin();
    }
    public void maffin() {
        System.out.println(ordinal());
        System.out.println(name());
        System.out.println(compareTo(Season.WINTER));
    }

}