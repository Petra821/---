public class Sample {
    public void printItem(String s) {}                           // 1
    public void printItem(String[] s, int i) {}                  // 2
    public boolean printItem(int i, String[] s) { return true; } // 3
    void printItem() {}                                          // 4
    // public void printItem(String item) {}                     // 5
}
