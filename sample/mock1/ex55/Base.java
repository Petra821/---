import java.io.IOException;
class MyIOException extends IOException {}
class MyException extends Exception {}
class Base {
    public void calc(double d) throws IOException {}
}
class Sub extends Base {
    @Override
    // insert code here
}
