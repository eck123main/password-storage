import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class passwordStore {
    private List<passwordEntry> entries = new ArrayList<>();
    private final String fileName = "passwords.txt";

    public passwordStore() {
        loadFromFile();
    }

    public void addEntry(String website, String username, String password) {
        entries.add(new passwordEntry(website, username, password));
    }

    public List<passwordEntry> getEntries() {
        return entries;
    }

    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (passwordEntry e : entries) {
                pw.println(e.toString());
            }
        } catch (IOException e) {
            System.out.println("Error for file saving");
        }
    }

    private void loadFromFile() {
        File file = new File(fileName);
        if (!file.exists())
            return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                entries.add(passwordEntry.fromString(line));
            }
        } catch (IOException e) {
            System.out.println("Error for file loading");
        }
    }

    public passwordEntry searchWebsite(String website) {
        for (passwordEntry entry : entries) {
            if (entry.getWebsite().equalsIgnoreCase(website)) {
                return entry;
            }
        }
        return null;
    }
}
