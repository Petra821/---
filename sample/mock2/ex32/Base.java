sealed interface I permits A, Base {}
public interface J {}
non-sealed class A implements I {}
final class B {}
// insert code here
