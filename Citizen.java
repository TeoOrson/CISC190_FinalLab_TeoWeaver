/**
 * Citizen stores a person's first and last name for the State of Looney Tunes.
 *
 * @author Teo Weaver, dweaver006@student.sdccd.edu
 * @version v1.0
 * @since 12/16/2026
 */
public class Citizen
{
    /** the citizen's first name */
    private String firstName;
    /** the citizen's last name */
    private String lastName;

    public Citizen()
    {
        firstName = "No Name";
        lastName = "No Name";
    }

    /**
     * Constructor that sets the first and last name.
     * @param inFirst the citizen's first name
     * @param inLast the citizen's last name
     */
    public Citizen(String inFirst, String inLast)
    {
        firstName = inFirst;
        lastName = inLast;
    }

    /**
     * Sets the first name.
     * @param inFirst the new first name
     */
    public void setFirstName(String inFirst)
    {
        firstName = inFirst;
    }

    /**
     * Gets the first name.
     * @return the first name
     */
    public String getFirstName()
    {
        return firstName;
    }

    /**
     * Sets the last name.
     * @param inLast the new last name
     */
    public void setLastName(String inLast)
    {
        lastName = inLast;
    }

    /**
     * Gets the last name.
     * @return the last name
     */
    public String getLastName()
    {
        return lastName;
    }

    /**
     * Returns the citizen's first name, a space, and last name.
     * @return the full name as a String
     */
    public String toString()
    {
        return firstName + " " + lastName;
    }
}
