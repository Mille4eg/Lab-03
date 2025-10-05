import javax.swing.JFileChooser;
import javax.swing.UIManager;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Scanner;

public class ShortLister {

    // Split on anything that's not a letter (keeps words clean like "book", "it's"
    // -> "it", "s")
    private static String[] tokenize(String text) {
        return text.split("[^A-Za-z]+");
    }

    public static void main(String[] args) {
        // Nice system look for the file picker (won't crash if it fails)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Choose a text file to list short words (< 5 chars)");

        int result = chooser.showOpenDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file selected. Exiting.");
            return;
        }

        File file = chooser.getSelectedFile();
        System.out.println("Reading: " + file.getAbsolutePath());
        Filter filter = new ShortWordFilter();

        LinkedHashSet<String> shortWords = new LinkedHashSet<>(); // de-dupe, keep order
        try (Scanner scanner = new Scanner(file)) {
            scanner.useLocale(Locale.US);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                for (String token : tokenize(line)) {
                    if (token.isEmpty())
                        continue;
                    String word = token.toLowerCase(Locale.US);
                    if (filter.accept(word)) {
                        shortWords.add(word);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Could not open file: " + e.getMessage());
            return;
        }

        System.out.println("\nShort words (length < 5):");
        if (shortWords.isEmpty()) {
            System.out.println("(none found)");
        } else {
            int count = 0;
            for (String w : shortWords) {
                System.out.println(w);
                count++;
            }
            System.out.println("\nTotal unique short words: " + count);
        }
    }
}
