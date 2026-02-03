public class Main {

    public static void main(String[] args) {
        Logger logger = new Logger();
        logger.log("ERROR", "This is an error");
        logger.log("WARNING", "This is a warning");
        logger.log("INFO", "This is info");

        NumberProcessor processor = new NumberProcessor();
        processor.printPositiveNumbers(new int[]{-5, 0, 3, 7});
        System.out.println(processor.divide(10, 2));
        System.out.println(processor.divide(10, 0));

        User user = new User();
        user.setName("Ерасыл");
        user.setEmail("erasyl@example.com");

        FileReader fileReader = new FileReader();
        System.out.println(fileReader.readFile("file.txt"));

        ReportGenerator reportGenerator = new ReportGenerator();
        reportGenerator.generatePdfReport();
    }
}

class Logger {
    public void log(String level, String message) {
        System.out.println(level + ": " + message);
    }
}

class AppConfig {
    public static final String CONNECTION_STRING =
            "Server=myServer;Database=myDb;User Id=myUser;Password=myPass;";
}

class DatabaseService {
    public void connect() {
        String connectionString = AppConfig.CONNECTION_STRING;
    }
}

class LoggingService {
    public void logToDatabase(String message) {
        String connectionString = AppConfig.CONNECTION_STRING;
    }
}

class NumberProcessor {
    public void printPositiveNumbers(int[] numbers) {
        if (numbers == null) return;
        for (int number : numbers) {
            if (number > 0) System.out.println(number);
        }
    }

    public int divide(int a, int b) {
        if (b == 0) return 0;
        return a / b;
    }
}

class User {
    private String name;
    private String email;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

class FileReader {
    public String readFile(String filePath) {
        return "file content";
    }
}

class ReportGenerator {
    public void generatePdfReport() {
    }
}