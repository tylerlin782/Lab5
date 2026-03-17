import java.util.Scanner;
import java.io.*;

/**
 * Program Description
 * 1) Reads grades from an input file
 * 
 * 
 *
 * @author Tyler lin
 * @version v1.0
 * @since 3/15/2026
 */
public class Grades {

    public static void main(String[] args) throws IOException {
        String inFile, outFile;

        inFile = getInFile();
        outFile = getOutFile();

        processFile(inFile, outFile);
    }//end main

    /**
     * Uses Scanner to get and return input file name
     * @return name of file from Scanner
     */
    public static String getInFile() {
        String inFileName;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the name of the input file (ie input.txt): ");
        inFileName = keyboard.nextLine();

        File inFile = new File(inFileName);

        while (!inFile.exists()) {
            System.out.println("That input file cannot be found.");
            System.out.print("Enter the name of the input file (ie input.txt): ");
            inFileName = keyboard.nextLine();
            inFile = new File(inFileName);
        }

        return inFileName;
    }

    /**
     * Uses Scanner to get and return output file name
     * @return name of output file from Scanner
     */
    public static String getOutFile() {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the name of the output file (ie output.txt): ");
        return keyboard.nextLine();
    }

    /**
     * Reads grades from the input file and writes results to the output file.
     * Each line is treated as one set of grades ending with sentinel value -1.
     *
     * @param inFileName the input file name
     * @param outFileName the output file name
     * @throws IOException if file error occurs
     */
    public static void processFile(String inFileName, String outFileName) throws IOException {
        int number;
        int As, Bs, Cs, Ds, Fs, min, max;
        int total, count;
        double avg;
        int set = 1;

        File inFile = new File(inFileName);
        Scanner inStream = new Scanner(inFile);
        PrintWriter outStream = new PrintWriter(outFileName);

        while (inStream.hasNextLine()) {
            String line = inStream.nextLine();
            Scanner lineScanner = new Scanner(line);

            As = Bs = Cs = Ds = Fs = count = 0;
            avg = 0.0;
            total = 0;

            outStream.println("Set " + set + " of grades calculated");

            if (lineScanner.hasNextInt()) {
                number = lineScanner.nextInt();

                if (number != -1) {
                    min = number;
                    max = number;

                    while (number != -1) {
                        if (number < min) {
                            min = number;
                        }
                        if (number > max) {
                            max = number;
                        }

                        count++;
                        total += number;

                        if (number >= 90) {
                            As++;
                        } else if (number >= 80) {
                            Bs++;
                        } else if (number >= 70) {
                            Cs++;
                        } else if (number >= 60) {
                            Ds++;
                        } else {
                            Fs++;
                        }

                        if (lineScanner.hasNextInt()) {
                            number = lineScanner.nextInt();
                        } else {
                            number = -1;
                        }
                    }

                    outStream.println("Number of As: " + As);
                    outStream.println("Number of Bs: " + Bs);
                    outStream.println("Number of Cs: " + Cs);
                    outStream.println("Number of Ds: " + Ds);
                    outStream.println("Number of Fs: " + Fs);
                    outStream.println("The high score was: " + max);
                    outStream.println("The low score was: " + min);

                    avg = (double) total / count;
                    outStream.printf("The avg score is: %.1f%n", avg);
                } else {
                    outStream.println("No grades to average");
                }
            } else {
                outStream.println("No grades to average");
            }

            set++;
            lineScanner.close();
        }

        System.out.println("Grade processing completed");
        System.out.println("You can retrieve the output file at, " + outFileName);

        inStream.close();
        outStream.close();
    }//end processFile()

}//end Grades class