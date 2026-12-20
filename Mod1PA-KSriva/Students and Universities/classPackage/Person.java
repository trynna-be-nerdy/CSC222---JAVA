package classPackage;

import java.io.Serializable;

/* Person class implementation */
public class Person implements Comparable<Person>, Serializable {

    private static final long serialVersionUID = 1L;

    private final Name name;
    private final char gender;
    private int age;
    private String streetAddress;
    private String city;
    private String state;
    private String zip;
    private String phoneNumber;

    public Person(Name name, int age, char gender, String streetAddress, String city,
            String state, String zip, String phoneNumber) {
        this.name = name;
        this.age = age;
        this.gender = Character.toUpperCase(gender);
        this.streetAddress = streetAddress;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phoneNumber = phoneNumber;
    }

    public Name getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public char getGender() {
        return gender;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // Returns true when name, age, gender and every address field match.
    public boolean equals(Person other) {
        if (other == null) {
            return false;
        }
        return name.equals(other.name)
                && age == other.age
                && gender == other.gender
                && streetAddress.equals(other.streetAddress)
                && city.equals(other.city)
                && state.equals(other.state)
                && zip.equals(other.zip);
    }

    // Override of equals(Object) so ArrayList.contains() uses equals(Person).
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Person)) {
            return false;
        }
        return equals((Person) obj);
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + age;
        result = 31 * result + gender;
        result = 31 * result + streetAddress.hashCode();
        result = 31 * result + city.hashCode();
        result = 31 * result + state.hashCode();
        result = 31 * result + zip.hashCode();
        return result;
    }

    // Returns -1, 0 or 1. Order: name, age, gender (F before M).
    @Override
    public int compareTo(Person other) {
        int result = name.compareTo(other.name);
        if (result == 0) {
            result = Integer.compare(age, other.age);
        }
        if (result == 0) {
            result = Integer.compare(genderRank(gender), genderRank(other.gender));
        }
        return Integer.signum(result);
    }

    private static int genderRank(char g) {
        return g == 'F' ? 0 : 1;
    }

    @Override
    public String toString() {
        return name + ", " + age + ", " + gender + ", " + streetAddress + ", " + city
                + ", " + state + " " + zip + ", " + phoneNumber;
    }
}
