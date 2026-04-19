import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Date;

public class Logger {
    private static Logger instance;
    private String logFile = "log.txt";

    private Logger() {}

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String username, String action) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(logFile, true))) {
            oos.writeObject(new Date() + " - " + username + ": " + action);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void viewLogs() {
        System.out.println("\n--- Viewing Log File ---");
        try (FileInputStream fis = new FileInputStream(logFile);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            while (true) {
                try {
                    System.out.println(ois.readObject());
                } catch (EOFException e) {
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Could not read log file or file is empty.");
        }
    }
}
