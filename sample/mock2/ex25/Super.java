sealed class Super permits Sub {
    private String name = "SUPER ";
    final String getName() { return name; }
    private void reset() { this.name = ""; }
    public String toString() { return "Super " + name; }
}
non-sealed class Sub extends Super {
    private String name = "SUB ";
    public String getName() { return name; }
    public void reset(){ this.name = ""; };
    public String toString() { return "Sub " + name; }
}
class Main {
    public static void main(String[] args) {
        Super s = new Sub();
        System.out.print(s);
        ((Sub)s).reset();
        System.out.print(s.getName());
    }
}
