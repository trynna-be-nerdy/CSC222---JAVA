package classPackage;

/* Student class implementation */
public class Student extends Person {

    private static final long serialVersionUID = 1L;

    private final String studentId;
    private String universityName;
    private int creditsEnrolled;
    private boolean instate;
    private boolean lateFeeAssessed;
    private char foodOption;     // A, B, C, or D for no plan
    private boolean healthOption;

    public Student(Name name, int age, char gender, String streetAddress, String city,
            String state, String zip, String phoneNumber, String studentId,
            String universityName, int creditsEnrolled, boolean instate,
            boolean healthOption, char foodOption, boolean lateFeeAssessed) {
        super(name, age, gender, streetAddress, city, state, zip, phoneNumber);
        this.studentId = studentId;
        this.universityName = universityName;
        this.creditsEnrolled = creditsEnrolled;
        this.instate = instate;
        this.healthOption = healthOption;
        this.foodOption = Character.toUpperCase(foodOption);
        this.lateFeeAssessed = lateFeeAssessed;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }

    public int getCreditsEnrolled() {
        return creditsEnrolled;
    }

    public void setCreditsEnrolled(int creditsEnrolled) {
        this.creditsEnrolled = creditsEnrolled;
    }

    public boolean isInstate() {
        return instate;
    }

    public void setInstate(boolean instate) {
        this.instate = instate;
    }

    public boolean isLateFeeAssessed() {
        return lateFeeAssessed;
    }

    public void setLateFeeAssessed(boolean lateFeeAssessed) {
        this.lateFeeAssessed = lateFeeAssessed;
    }

    public char getFoodOption() {
        return foodOption;
    }

    public void setFoodOption(char foodOption) {
        this.foodOption = Character.toUpperCase(foodOption);
    }

    public boolean isHealthOption() {
        return healthOption;
    }

    public void setHealthOption(boolean healthOption) {
        this.healthOption = healthOption;
    }

    // Returns true when the names and student IDs match.
    public boolean equals(Student other) {
        if (other == null) {
            return false;
        }
        return getName().equals(other.getName()) && studentId.equals(other.studentId);
    }

    // Override of equals(Object) so ArrayList.contains() uses equals(Student).
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Student)) {
            return false;
        }
        return equals((Student) obj);
    }

    @Override
    public int hashCode() {
        return 31 * getName().hashCode() + studentId.hashCode();
    }

    // Returns -1, 0 or 1. Order: Person first (name, age, gender), then student ID.
    public int compareTo(Student other) {
        int result = super.compareTo(other);
        if (result == 0) {
            result = studentId.compareTo(other.studentId);
        }
        return Integer.signum(result);
    }

    // Comparable<Person> calls this one, so send it to compareTo(Student)
    // when both are students. Otherwise the sort would skip the student ID.
    @Override
    public int compareTo(Person other) {
        if (other instanceof Student) {
            return compareTo((Student) other);
        }
        return super.compareTo(other);
    }

    @Override
    public String toString() {
        return super.toString() + ", " + studentId + ", " + universityName + ", "
                + creditsEnrolled + " credits, instate: " + (instate ? "yes" : "no")
                + ", health: " + (healthOption ? "yes" : "no") + ", food: " + foodOption
                + ", late fee: " + (lateFeeAssessed ? "yes" : "no");
    }
}
