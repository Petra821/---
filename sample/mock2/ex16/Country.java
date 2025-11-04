import java.util.Arrays;
class Country {
    private static String[] countries =
                            {"GB", "India", "USA", "Canada", "JP"};
    String toShortName(String country) {
            return country.substring(0, 2).toUpperCase();
    }
    public static void main(String[] args) {
        for (int i = 0; i < countries.length; i++) {            // (A)
            String country = countries[i];
            if(country.length() == 2) continue;
            countries[i] = new Country().toShortName(country);  // (B)
        }
        System.out.println(Arrays.toString(countries));
    }
}
