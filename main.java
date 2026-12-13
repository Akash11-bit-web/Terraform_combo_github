
import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter file name:");
        String fileName = sc.nextLine();

        File file = new File("/app/files/" + fileName);

        System.out.println(file.getAbsolutePath());

        sc.close();
    }
}
