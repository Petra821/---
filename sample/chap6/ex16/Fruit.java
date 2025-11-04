public sealed class Fruit permits Lemon, Orange {}
abstract class Apple {}
final class Mango extends Fruit {}
non-sealed class Lemon extends Fruit {}
class Orange extends Fruit permits Mandarin {}
final class Mandarin extends Orange {}
