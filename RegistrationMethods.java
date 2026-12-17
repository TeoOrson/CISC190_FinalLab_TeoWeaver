import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

/**
 * RegistrationMethods holds the DMV logic for the State of Looney Tunes. It
 * reads car owners from a csv file, writes lists to an output file, and finds
 * owners whose registration is expired or almost due.
 *
 * @author Teo Weaver, dweaver006@student.sdccd.edu
 * @version v1.0
 * @since 12/16/2026
 */
public class RegistrationMethods
{
    /** the current registration month */
    public static final int REG_MONTH = 4;
    /** the current registration year */
    public static final int REG_YEAR = 2026;
    /** the name/path of the registration csv file */
    private String inputFileName;
    /** the name/path of the output file */
    private String outputFileName;

    /**
     * Asks the user for the csv file path (repeating until the file exists)
     * and for the output file path.
     * @throws IOException if the output file cannot be created
     */
    public void setFileNames() throws IOException
    {
        Scanner keyboard = new Scanner(System.in);

        // keep asking until the input file exists
        System.out.print("Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
        String path = keyboard.nextLine();
        File file = new File(path);
        while (!file.exists())
        {
            System.out.print("File not found. Enter the path to the registrations.csv file: ");
            path = keyboard.nextLine();
            file = new File(path);
        }
        inputFileName = path;

        System.out.print("Enter the path where output.txt should be saved (ie c:/tmp/output.txt): ");
        outputFileName = keyboard.nextLine();

        // start with an empty output file so running again doesn't add duplicates
        PrintWriter clear = new PrintWriter(outputFileName);
        clear.close();
    }

    /**
     * Counts the number of data lines in the csv file (not counting the header).
     * @return the number of car owners in the file
     * @throws IOException if the input file cannot be opened
     */
    public int getArraySize() throws IOException
    {
        File file = new File(inputFileName);
        Scanner input = new Scanner(file);
        int count = 0;

        input.nextLine();   // skip the header line
        while (input.hasNextLine())
        {
            String line = input.nextLine();
            if (!line.trim().isEmpty())
                count++;
        }
        input.close();
        return count;
    }

    /**
     * Reads each line of the csv file and adds a CarOwner object to the array.
     * @param inArray the array to fill with CarOwner objects
     * @throws IOException if the input file cannot be opened
     */
    public void processTextToArray(CarOwner[] inArray) throws IOException
    {
        File file = new File(inputFileName);
        Scanner inputStream = new Scanner(file);
        int element = 0;

        String input = inputStream.nextLine();   // clear the header line
        while (inputStream.hasNextLine())
        {
            input = inputStream.nextLine();
            if (input.trim().isEmpty())
                continue;

            // csv order: last,first,license,month,year
            String[] parts = input.split(",");
            String last = parts[0];
            String first = parts[1];
            String license = parts[2];
            int month = Integer.parseInt(parts[3].trim());
            int year = Integer.parseInt(parts[4].trim());

            inArray[element] = new CarOwner(first, last, license, month, year);
            element++;
        }
        inputStream.close();
    }

    /**
     * Appends a header message and every car owner in the array to the output file.
     * @param inMsg the header message to print first
     * @param inArray the car owners to print
     * @throws IOException if the output file cannot be written
     */
    public void printArrayToFile(String inMsg, CarOwner[] inArray) throws IOException
    {
        FileWriter fw = new FileWriter(outputFileName, true);   // true = append
        PrintWriter outputFile = new PrintWriter(fw);

        outputFile.println(inMsg);
        for (CarOwner owner : inArray)
        {
            outputFile.println(owner);
        }
        outputFile.println();   // blank line for spacing
        outputFile.close();
    }

    /**
     * Finds the owners whose registration is more than 12 months old.
     * @param inArray the array of all car owners
     * @return a new array of owners with expired registration
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray)
    {
        int monthsTotal = REG_YEAR * 12 + REG_MONTH;

        // pass 1: count the overdue owners
        int counter = 0;
        for (int i = 0; i < inArray.length; i++)
        {
            int age = monthsTotal - (inArray[i].getYear() * 12 + inArray[i].getMonth());
            if (age > 12)
                counter++;
        }

        // pass 2: fill the new array
        CarOwner[] overdue = new CarOwner[counter];
        int index = 0;
        for (int i = 0; i < inArray.length; i++)
        {
            int age = monthsTotal - (inArray[i].getYear() * 12 + inArray[i].getMonth());
            if (age > 12)
            {
                overdue[index] = inArray[i];
                index++;
            }
        }
        return overdue;
    }

    /**
     * Finds the owners whose registration expires in three months or less
     * (registration that is 10 to 12 months old).
     * @param inArray the array of all car owners
     * @return a new array of owners whose registration is almost due
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray)
    {
        int monthsTotal = REG_YEAR * 12 + REG_MONTH;

        // pass 1: count the almost due owners
        int counter = 0;
        for (int i = 0; i < inArray.length; i++)
        {
            int age = monthsTotal - (inArray[i].getYear() * 12 + inArray[i].getMonth());
            if (age > 9 && age <= 12)
                counter++;
        }

        // pass 2: fill the new array
        CarOwner[] almostDue = new CarOwner[counter];
        int index = 0;
        for (int i = 0; i < inArray.length; i++)
        {
            int age = monthsTotal - (inArray[i].getYear() * 12 + inArray[i].getMonth());
            if (age > 9 && age <= 12)
            {
                almostDue[index] = inArray[i];
                index++;
            }
        }
        return almostDue;
    }

    /**
     * Gets the path of the output file.
     * @return the output file name/path
     */
    public String getOutputFileName()
    {
        return outputFileName;
    }
}
