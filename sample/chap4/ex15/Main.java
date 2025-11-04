public class Main {
    public static void main(String[] args) {
        String[] cities = {"Paris ", null, "Tokyo ", "Rio ", null};
        for (String city : cities) {
            int count = 0;
            if (city == null) {
                count++;
                continue;
            }
            System.out.print(city);
        }
        System.out.println(", N/A:" + count);
    }
}
