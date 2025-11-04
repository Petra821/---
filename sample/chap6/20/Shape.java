public sealed class Shape
          /* permits Circle, Triangle, Square */ {}
final class Circle extends Shape {}
non-sealed class Triangle extends Shape {}
sealed class Square extends Shape {}
final class Cube extends Square {}
