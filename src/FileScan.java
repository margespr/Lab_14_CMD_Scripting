import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class FileScan
{
    public static void main(String[] args)
    {
        File selectedFile;

        if(args.length > 0)
        {
            selectedFile = new File(args[0]);
        }
        else
        {
            JFileChooser chooser = new JFileChooser();

            chooser.setCurrentDirectory(new File("src"));

            int result = chooser.showOpenDialog(null);

            if(result != JFileChooser.APPROVE_OPTION)
            {
                return;
            }

            selectedFile = chooser.getSelectedFile();
        }

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try
        {
            List<String> lines = Files.readAllLines(selectedFile.toPath());

            System.out.println("FILE CONTENTS");
            System.out.println("-------------------");

            for(String line : lines)
            {
                System.out.println(line);

                lineCount++;

                if(!line.trim().isEmpty())
                {
                    wordCount += line.trim().split("\\s+").length;
                }

                charCount += line.length();
            }

            System.out.println();
            System.out.println("FILE SUMMARY");
            System.out.println("-------------------");
            System.out.println("File Name: " + selectedFile.getName());
            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);
        }
        catch(IOException e)
        {
            System.out.println("Error reading file.");
        }
    }
}