package classPackage;

import java.io.Serializable;

/* University class implementation */
public class University implements Comparable<University>, Serializable {

    private static final long serialVersionUID = 1L;

    private String universityName;
    private String streetAddress;
    private String city;
    private String state;
    private String zip;
    private String phoneNumber;

    // Tuition per credit
    private double instateTuition1To11;
    private double instateTuition12To18;
    private double instateTuitionOver18;
    private double outOfStateTuition1To11;
    private double outOfStateTuition12To18;
    private double outOfStateTuitionOver18;

    // Meal plans
    private double mealPlanA;
    private double mealPlanB;
    private double mealPlanC;

    // Optional health care per credit
    private double healthCare1To10;
    private double healthCare11To15;
    private double healthCareOver15;

    // Other fees
    private double lateFeeRate;
    private double incidentalFeeRate;
    private double incidentalFeeMax;

    public University(String universityName, String streetAddress, String city, String state,
            String zip, String phoneNumber,
            double instateTuition1To11, double instateTuition12To18, double instateTuitionOver18,
            double outOfStateTuition1To11, double outOfStateTuition12To18,
            double outOfStateTuitionOver18,
            double mealPlanA, double mealPlanB, double mealPlanC,
            double healthCare1To10, double healthCare11To15, double healthCareOver15,
            double lateFeeRate, double incidentalFeeRate, double incidentalFeeMax) {
        this.universityName = universityName;
        this.streetAddress = streetAddress;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phoneNumber = phoneNumber;
        this.instateTuition1To11 = instateTuition1To11;
        this.instateTuition12To18 = instateTuition12To18;
        this.instateTuitionOver18 = instateTuitionOver18;
        this.outOfStateTuition1To11 = outOfStateTuition1To11;
        this.outOfStateTuition12To18 = outOfStateTuition12To18;
        this.outOfStateTuitionOver18 = outOfStateTuitionOver18;
        this.mealPlanA = mealPlanA;
        this.mealPlanB = mealPlanB;
        this.mealPlanC = mealPlanC;
        this.healthCare1To10 = healthCare1To10;
        this.healthCare11To15 = healthCare11To15;
        this.healthCareOver15 = healthCareOver15;
        this.lateFeeRate = lateFeeRate;
        this.incidentalFeeRate = incidentalFeeRate;
        this.incidentalFeeMax = incidentalFeeMax;
    }

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = universityName;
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

    public double getInstateTuition1To11() {
        return instateTuition1To11;
    }

    public void setInstateTuition1To11(double instateTuition1To11) {
        this.instateTuition1To11 = instateTuition1To11;
    }

    public double getInstateTuition12To18() {
        return instateTuition12To18;
    }

    public void setInstateTuition12To18(double instateTuition12To18) {
        this.instateTuition12To18 = instateTuition12To18;
    }

    public double getInstateTuitionOver18() {
        return instateTuitionOver18;
    }

    public void setInstateTuitionOver18(double instateTuitionOver18) {
        this.instateTuitionOver18 = instateTuitionOver18;
    }

    public double getOutOfStateTuition1To11() {
        return outOfStateTuition1To11;
    }

    public void setOutOfStateTuition1To11(double outOfStateTuition1To11) {
        this.outOfStateTuition1To11 = outOfStateTuition1To11;
    }

    public double getOutOfStateTuition12To18() {
        return outOfStateTuition12To18;
    }

    public void setOutOfStateTuition12To18(double outOfStateTuition12To18) {
        this.outOfStateTuition12To18 = outOfStateTuition12To18;
    }

    public double getOutOfStateTuitionOver18() {
        return outOfStateTuitionOver18;
    }

    public void setOutOfStateTuitionOver18(double outOfStateTuitionOver18) {
        this.outOfStateTuitionOver18 = outOfStateTuitionOver18;
    }

    public double getMealPlanA() {
        return mealPlanA;
    }

    public void setMealPlanA(double mealPlanA) {
        this.mealPlanA = mealPlanA;
    }

    public double getMealPlanB() {
        return mealPlanB;
    }

    public void setMealPlanB(double mealPlanB) {
        this.mealPlanB = mealPlanB;
    }

    public double getMealPlanC() {
        return mealPlanC;
    }

    public void setMealPlanC(double mealPlanC) {
        this.mealPlanC = mealPlanC;
    }

    public double getHealthCare1To10() {
        return healthCare1To10;
    }

    public void setHealthCare1To10(double healthCare1To10) {
        this.healthCare1To10 = healthCare1To10;
    }

    public double getHealthCare11To15() {
        return healthCare11To15;
    }

    public void setHealthCare11To15(double healthCare11To15) {
        this.healthCare11To15 = healthCare11To15;
    }

    public double getHealthCareOver15() {
        return healthCareOver15;
    }

    public void setHealthCareOver15(double healthCareOver15) {
        this.healthCareOver15 = healthCareOver15;
    }

    public double getLateFeeRate() {
        return lateFeeRate;
    }

    public void setLateFeeRate(double lateFeeRate) {
        this.lateFeeRate = lateFeeRate;
    }

    public double getIncidentalFeeRate() {
        return incidentalFeeRate;
    }

    public void setIncidentalFeeRate(double incidentalFeeRate) {
        this.incidentalFeeRate = incidentalFeeRate;
    }

    public double getIncidentalFeeMax() {
        return incidentalFeeMax;
    }

    public void setIncidentalFeeMax(double incidentalFeeMax) {
        this.incidentalFeeMax = incidentalFeeMax;
    }

    // Returns tuition. Credits 1-11 use the first rate, 12-18 the second, over 18 the third.
    // Example: 19 credits = 11 at rate 1 + 7 at rate 2 + 1 at rate 3.
    public double calculateTuition(int credits, boolean instate) {
        double low = instate ? instateTuition1To11 : outOfStateTuition1To11;
        double mid = instate ? instateTuition12To18 : outOfStateTuition12To18;
        double high = instate ? instateTuitionOver18 : outOfStateTuitionOver18;

        int lowCredits = Math.min(credits, 11);
        int midCredits = Math.max(0, Math.min(credits, 18) - 11);
        int highCredits = Math.max(0, credits - 18);

        return roundToCents(lowCredits * low + midCredits * mid + highCredits * high);
    }

    // Returns the late fee, a percent of tuition only. Returns 0 if no late fee.
    public double calculateLateFee(double tuition, boolean lateFeeAssessed) {
        return lateFeeAssessed ? roundToCents(tuition * lateFeeRate) : 0.0;
    }

    // Returns the per credit incidental fee, capped at the max.
    public double calculateIncidentalFee(int credits) {
        return roundToCents(Math.min(credits * incidentalFeeRate, incidentalFeeMax));
    }

    // Returns health care cost. First 10 credits use rate 1, next 5 use rate 2,
    // over 15 use rate 3. Returns 0 if the student did not pick the health plan.
    public double calculateHealthCare(int credits, boolean healthOption) {
        if (!healthOption) {
            return 0.0;
        }
        int firstCredits = Math.min(credits, 10);
        int nextCredits = Math.max(0, Math.min(credits, 15) - 10);
        int overCredits = Math.max(0, credits - 15);
        return roundToCents(firstCredits * healthCare1To10 + nextCredits * healthCare11To15
                + overCredits * healthCareOver15);
    }

    // Returns the A, B or C plan cost. Returns 0 for D (no plan).
    public double getMealPlanCost(char plan) {
        switch (Character.toUpperCase(plan)) {
            case 'A':
                return mealPlanA;
            case 'B':
                return mealPlanB;
            case 'C':
                return mealPlanC;
            default:
                return 0.0;
        }
    }

    // Returns the amount with fractions of a cent cut off, like the assignment
    // example (174.865 -> 174.86).
    // The 1e-6 stops 1412.04 from turning into 1412.03.
    private static double roundToCents(double amount) {
        return Math.floor(amount * 100.0 + 1e-6) / 100.0;
    }

    // Returns true when the name and full address match.
    public boolean equals(University other) {
        if (other == null) {
            return false;
        }
        return universityName.equals(other.universityName)
                && streetAddress.equals(other.streetAddress)
                && city.equals(other.city)
                && state.equals(other.state)
                && zip.equals(other.zip);
    }

    // Override of equals(Object) so ArrayList.contains() uses equals(University).
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof University)) {
            return false;
        }
        return equals((University) obj);
    }

    @Override
    public int hashCode() {
        int result = universityName.hashCode();
        result = 31 * result + streetAddress.hashCode();
        result = 31 * result + city.hashCode();
        result = 31 * result + state.hashCode();
        result = 31 * result + zip.hashCode();
        return result;
    }

    // Returns -1, 0 or 1. Order: university name, state, city.
    @Override
    public int compareTo(University other) {
        int result = universityName.compareTo(other.universityName);
        if (result == 0) {
            result = state.compareTo(other.state);
        }
        if (result == 0) {
            result = city.compareTo(other.city);
        }
        return Integer.signum(result);
    }

    @Override
    public String toString() {
        return universityName + ", " + streetAddress + ", " + city + ", " + state + " " + zip
                + ", " + phoneNumber;
    }
}
