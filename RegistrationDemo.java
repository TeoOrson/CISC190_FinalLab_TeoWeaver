import java.io.IOException;

/**
 * RegistrationDemo runs the State of Looney Tunes registration tracking
 * system: it reads the car owners, writes the full list, the expired list,
 * and the almost due list to an output file.
 *
 * @author Teo Weaver, dweaver006@student.sdccd.edu
 * @version v1.0
 * @since 12/16/2026
 */
public class RegistrationDemo
{
    /**
     * Runs the DMV steps 1-11 from the final project.
     * @param args not used
     * @throws IOException if a file cannot be read or written
     */
    public static void main(String[] args) throws IOException
    {
        // 1-2) create the dmv object and get the file names
        RegistrationMethods dmv = new RegistrationMethods();
        dmv.setFileNames();

        // 3-5) size the array and fill it from the csv
        int size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];
        dmv.processTextToArray(ltState);

        // 6) print every owner
        dmv.printArrayToFile("List of Car Owners", ltState);

        // 7-8) expired registrations
        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile("Owners with Expired Registration", overdue);

        // 9-10) registrations expiring in three months or less
        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile("Owners with registration expiring in three months or less", almostDue);

        // 11) tell the user where the output file is
        System.out.println("The output file can be found at: " + dmv.getOutputFileName());
    }
}
