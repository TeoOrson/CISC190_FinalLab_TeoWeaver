/**
 * CarOwner is a Citizen who owns a car. It stores the license plate and the
 * month and year the registration was last renewed.
 *
 * @author Teo Weaver, dweaver006@student.sdccd.edu
 * @version v1.0
 * @since 12/16/2026
 */
public class CarOwner extends Citizen
{
    /** the car's license plate */
    private String license;
    /** the registration month */
    private int month;
    /** the registration year */
    private int year;

    public CarOwner()
    {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }

    /**
     * Constructor that sets the name, license, month and year.
     * @param inFirst the owner's first name
     * @param inLast the owner's last name
     * @param inLicense the car's license plate
     * @param inMonth the registration month
     * @param inYear the registration year
     */
    public CarOwner(String inFirst, String inLast, String inLicense, int inMonth, int inYear)
    {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }

    /**
     * Sets the license plate.
     * @param inLicense the new license plate
     */
    public void setLicense(String inLicense)
    {
        license = inLicense;
    }

    /**
     * Gets the license plate.
     * @return the license plate
     */
    public String getLicense()
    {
        return license;
    }

    /**
     * Sets the registration month.
     * @param inMonth the new registration month
     */
    public void setMonth(int inMonth)
    {
        month = inMonth;
    }

    /**
     * Gets the registration month.
     * @return the registration month
     */
    public int getMonth()
    {
        return month;
    }

    /**
     * Sets the registration year.
     * @param inYear the new registration year
     */
    public void setYear(int inYear)
    {
        year = inYear;
    }

    /**
     * Gets the registration year.
     * @return the registration year
     */
    public int getYear()
    {
        return year;
    }

    /**
     * Returns the owner's name, license, and month/year separated by tabs.
     * @return a String describing the car owner
     */
    public String toString()
    {
        return super.toString() + "\t\t" + license + "\t\t" + month + "/" + year;
    }
}
