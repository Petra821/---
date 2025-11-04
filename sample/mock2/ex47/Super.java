class Super {
    int no;
    public Super(int no) { this.no = no; }
}
class Sub extends Super {
    String code;
    public Sub(int no, String code) {
        super(no);
        this.code = code;
    }
    // insert code here
}
