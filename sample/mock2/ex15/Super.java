package app;
public class Super {
    protected String name;                              // (A)
    { this.name = "Super!";}
    protected void print() {
        System.out.print(name);
    }
}
