interface X {
    double POINT_RATE = 0.05;
    default Number calculate (int price) {
        return (int)(price * POINT_RATE);
    }
}
interface Y {                                           // (A)
    double TAX_RATE = 0.1;
    default Number calculate (int price) {
        return (int)(price * TAX_RATE);
    }
}
class One implements X,  Y {}                           // (A)
class Two extends One {}
