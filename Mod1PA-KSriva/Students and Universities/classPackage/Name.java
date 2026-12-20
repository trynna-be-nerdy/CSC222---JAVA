package classPackage;

import java.io.Serializable;

/* Name class implementation */
public class Name implements Comparable<Name>, Serializable {

    private static final long serialVersionUID = 1L;

    private final String firstName;
    private final String middleName;
    private final String lastName;

    public Name(String firstName, String middleName, String lastName) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getLastName() {
        return lastName;
    }

    // Returns true when first, middle and last names all match.
    public boolean equals(Name other) {
        if (other == null) {
            return false;
        }
        return firstName.equals(other.firstName)
                && middleName.equals(other.middleName)
                && lastName.equals(other.lastName);
    }

    // Override of equals(Object) so ArrayList.contains() uses equals(Name).
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Name)) {
            return false;
        }
        return equals((Name) obj);
    }

    @Override
    public int hashCode() {
        int result = firstName.hashCode();
        result = 31 * result + middleName.hashCode();
        result = 31 * result + lastName.hashCode();
        return result;
    }

    // Returns -1, 0 or 1. Order: last name, first name, middle name.
    @Override
    public int compareTo(Name other) {
        int result = lastName.compareTo(other.lastName);
        if (result == 0) {
            result = firstName.compareTo(other.firstName);
        }
        if (result == 0) {
            result = middleName.compareTo(other.middleName);
        }
        return Integer.signum(result);
    }

    // Returns the full name, for example "Fred Lee Jones".
    @Override
    public String toString() {
        return firstName + " " + middleName + " " + lastName;
    }
}
