class Animal {
    // 共通の特性があってもいいが、ここでは省略
}

class Dog extends Animal {
    void bark() {
        System.out.println("ワンワン！");
    }
}

class Cat extends Animal {
    void meow() {
        System.out.println("ニャーニャー！");
    }
}

class Fox extends Animal {
    void scream() {
        System.out.println("コンコン...（？）");
    }
}

class Rabi extends Animal {
    void anger() {
        System.out.println("booo!");
    }
}

public class AnimalCheckpoint {
    public static void main(String[] args) {
        Animal[] animals = { new Dog(), new Cat(), new Fox(), new Rabi() };

        for (Animal animal : animals) {
            checkSound(animal);
        }
    }

    static void checkSound(Animal animal) {
        System.out.println("動物がやってきた！");

        if (animal instanceof Dog d) {
            d.bark();  // Dogとしてキャスト済み
        } else if (animal instanceof Cat c) {
            c.meow();  // Catとしてキャスト済み
        } else if (animal instanceof Fox f) {
            f.scream(); // Foxとしてキャスト済み
        } else {
            System.out.println("不明な生き物だ...");
        }

        System.out.println("--------");
    }
}
// 敢えてanimal型にすることで、Animalのみの配列にできる
// Object型にしてしまうと、Animalクラスの共通メソッドを使うためにはキャストが必要になる