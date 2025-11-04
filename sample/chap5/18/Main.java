public class Main {
    public static void main(String[] args) {
        // 参照変数にnull代入
        Item item1 = new Item();
        Item item2 = item1;
        item1 = null;
        item2 = null;
        
        // 参照変数に別のオブジェクト代入
        Item item3 = new Item();
        item3 = new Item();
    }
}
class Item {}
