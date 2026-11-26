import java.util.Scanner;

public class VariableManagementSystemFactory {

    private static Database database = new Database();
    private static Transaction transaction = new Transaction(database);
    private static CommandLineProcessor commandLineProcessor = new CommandLineProcessor(database, transaction);

    // to protect and abstract client from creating objects
    private VariableManagementSystemFactory() {};

    public static void run() {
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNext()) {
            String cmd = scanner.next();
            if (cmd.equals("END")) {
                System.out.println("Exiting");
                System.exit(0);
            }
            commandLineProcessor.execute(cmd, scanner);
        }
        // close the input data resources
        scanner.close();
    }
}
