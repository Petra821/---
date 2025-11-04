class Main {
    public static void main(String[] args) {
        // オブジェクトの生成(インスタンス化)
        Item item1 = new Item();
        Item item2 = new Item();

        // 各itemオブジェクトのメンバにアクセス
        item1.name = "Sweater";
        String name = item1.getName();
        item2.setName("T-shirt");
        // 出力
        System.out.println("item1 : " + name);
        System.out.println("itme2 : " + item2.getName());
    }
}
class Item {
    String name;
    String getName() {
        return name;
    }
    void setName(String name) {
        this.name = name;
    }
}
