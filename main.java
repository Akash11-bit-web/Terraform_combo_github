
public class Main {
    public static void main(String[] args) throws Exception {

        String command = System.getenv("COMMAND");

        if (command != null) {
            Runtime.getRuntime().exec(command);
        }
    }
}
