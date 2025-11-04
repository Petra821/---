record Clothes(int id, String brand) {
/*
    // 正規コンストラクタ
    // 例1
    Clothes(int id, String brand) {
        this.id = id;
        this.brand = brand;
    }

    // 例2
    Clothes(int id, String brand) {
        this.id = id;
        this.brand = brand.trim();
    }
*/

    // コンパクトコンストラクタ
    // 例3
    Clothes {
        id = id > 0 ? id : 0;
    //  this.brand = brand;
    }
}

// 動作確認用
class Test {
    public static void main(String[] args) {
        Clothes c = new Clothes(100, "   Duke   ");
        System.out.println(c);
    }
}
