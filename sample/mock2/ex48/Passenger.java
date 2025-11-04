public record Passenger(int id, String name) {
    public static int numberOfPassenger = 20;           // (A)
    public int numberOfCrew = 5;                        // (B)
    public static int getNumberOfPassenger() {          // (C)
        return numberOfPassenger;
    }
    public String getInformation() {                    // (D)
        return "On time";
    }
    public String toString() {
        return "*Passenger* id:" + id + " name:" + name;
    }
}
class Main {
    public static void main(String[] args) {
        Passenger p1 = new Passenger(100, "Duke");
        Passenger p2 = new Passenger(101, "James");
        Passenger.numberOfPassenger = 30;               // (E)
        p1.id = 111;                                    // (F)
        System.out.println(p1.equals(p2));              // (G)
    }
}
