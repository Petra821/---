class Super {
    public void methodA(int i) {}
}
class Sub extends Super {
    public void methodA() {}        // オーバーロード
    public void method(int i) {}    // 別メソッドの定義
}
