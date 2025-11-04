class Item {
    String name;
    String getName() {
        return name;
    }
    void setName(String name) {
        this.name = name;
    }
    // main()メソッドを宣言し、Itemインスタンスの生成とアクセス
    public static void main(String[] args) {
        Item item = new Item();
        item.setName("Jacket");
        System.out.println("item : " + item.getName());
    }
}
