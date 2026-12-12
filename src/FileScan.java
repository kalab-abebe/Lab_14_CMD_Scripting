import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JFileChooser;

public class FileScan {

    public static void main(String[] args) {
        Path selectedPath = null;

        if (args.length > 0) {
            selectedPath = Path.of(args[0]);
            if (!Files.exists(selectedPath) || Files.isDirectory(selectedPath)) {
                System.err.println("Error: File not found -> " + selectedPath);
                return;
            }
        } else {
            JFileChooser chooser = new JFileChooser();
            File srcDir = new File("src");
            if (srcDir.exists() && srcDir.isDirectory()) {
                chooser.setCurrentDirectory(srcDir);
            } else {
                chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));
            }

            chooser.setDialogTitle("Select a Text File to Inspect");
            int result = chooser.showOpenDialog(null);

            if (result != JFileChooser.APPROVE_OPTION || chooser.getSelectedFile() == null) {
                System.out.println("No file selected. Exiting.");
                return;
            }

            selectedPath = chooser.getSelectedFile().toPath();
        }

        long lineCount = 0;
        long wordCount = 0;
        long charCount = 0;

        System.out.println("=== Echoing File Contents: " + selectedPath.getFileName() + " ===");

        try (BufferedReader reader = Files.newBufferedReader(selectedPath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                lineCount++;
                charCount += line.length();

                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    wordCount += trimmed.split("\\s+").length;
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("\n=== Summary Report ===");
        System.out.println("File Name:  " + selectedPath.getFileName());
        System.out.println("Lines:      " + lineCount);
        System.out.println("Words:      " + wordCount);
        System.out.println("Characters: " + charCount);
    }
}