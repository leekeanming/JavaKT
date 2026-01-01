package myKaleidoText;

public class ConsoleMain {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java -jar KaleidoText.jar <transform> <text>");
            System.out.println("Available transforms: " + Transformations.AVAILABLE.keySet());
            return;
        }
        String transform = args[0];
        String input = args[1];
        TextTransformer func = Transformations.AVAILABLE.get(transform);
        if (func == null) {
            System.out.println("Unknown transform: " + transform);
            return;
        }
        String result = func.transform(input);
        System.out.println("Result: " + result);
    }
}
