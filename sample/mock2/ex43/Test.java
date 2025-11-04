public class Test {
    public static void main(String... args) {
        String[] list = {"Mon", "Sat", "Friday", "Day", "Sun"};
        try {
            execute(list);
        } catch (DataTooLongException
                 | InvalidDataException ex) {
            ex.getMessage();
        }
    }
    public static void execute(String[] l)
          throws DataTooLongException, InvalidDataException {
        for (var s : l) {
            switch (s) {
                case "Mon", "Tue", "Wed", "Thu", "Fri" ->
                        System.out.print("Open ");
                case "Sat", "Sun" ->
                        System.out.print("Close ");
                case "Monday", "Tuesday", "Wednesday",
                        "Thursday", "Friday",
                        "Saturday", "Sunday" ->
                      throw new DataTooLongException(s + " ");
                default ->
                      throw new InvalidDataException(s + " ");
            }
        }
    }
}
class DataTooLongException extends Exception {
    public DataTooLongException(String message) {
        super(message);
    }
}
class InvalidDataException extends Exception {
    public InvalidDataException(String message) {
        super(message);
    }
}
