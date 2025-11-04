record Country(String name) {}
public class Customer {
    String name;
    Country country;
    Customer(String name, Country country) {
        this.name = name; this.country = country;
    }
}
class Main {
    public static void main(String[] args) {
        Customer c1 = new Customer("Duke", new Country("US"));
        Customer c2 = c1;
        Customer c3 = new Customer("Carol", new Country("US"));
        Customer c4 = new Customer("Johann", new Country("Germany"));
        String result = "";
        result += c1 == c2 ?  "Y:" : "N:";
        result += !(c2.country == c3.country) ?  "Y:" : "N:";
        result += c2.country.name() == c3.country.name() ?  "Y:" : "N:";
        result += c3.name == c4.name ?  "Y:" : "N:";
        System.out.println(result);
    }
}
