import java.util.Scanner;

public class CommandLineProcessor {

    private Database database;
    private Transaction transaction;

    // using Dependency Injection pattern to inject necessary dependencies
    public CommandLineProcessor(Database database, Transaction transaction) {
        this.database = database;
        this.transaction = transaction;
    }

    public void execute(String cmd, Scanner scanner) {
        switch (cmd) {
            case "SET" -> {
                String variable = scanner.next();
                int value = scanner.nextInt();
                database.set(variable, value);
            }
            case "GET" -> {
                String variable = scanner.next();
                Integer value = database.get(variable);
                System.out.println((value != null) ? value : null);
            }
            case "UNSET" -> {
                String variable = scanner.next();
                database.unset(variable);
            }
            case "NUMEQUALTO" -> {
                int target = scanner.nextInt();
                System.out.println(database.numEqualsTo(target));
            }
            case "BEGIN" -> {
                transaction.begin();
            }
            case "ROLLBACK" -> {
                if (!transaction.rollback()) {
                    System.out.println("NO TRANSACTION");
                }
            }
            case "COMMIT" -> {
                if (!transaction.commit()) {
                    System.out.println("COMMITTED");
                }
            }
            default -> {
                System.out.println("Invalid Input.");
            }
        }
    }
}
