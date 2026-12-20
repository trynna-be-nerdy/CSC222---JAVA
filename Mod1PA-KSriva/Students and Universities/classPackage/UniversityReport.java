package classPackage;

import java.io.PrintWriter;
import java.util.ArrayList;

/* UniversityReport class implementation */
public class UniversityReport {

    private static final int PAGE_WIDTH = 80;

    private final PrintWriter out;

    public UniversityReport(PrintWriter out) {
        this.out = out;
    }

    // Both lists must already be sorted.
    public void printAll(ArrayList<University> universities, ArrayList<Student> students) {
        for (University university : universities) {
            printUniversity(university, students);
        }
    }

    private void printUniversity(University u, ArrayList<Student> students) {
        printHeader(u);

        int studentCount = 0;
        int instateCount = 0;
        int[] planCounts = new int[3];        // 0 = A, 1 = B, 2 = C
        double[] planTotals = new double[3];
        double tuitionTotal = 0.0;
        double lateFeeTotal = 0.0;
        double incidentalTotal = 0.0;
        double healthTotal = 0.0;

        for (Student s : students) {
            if (!s.getUniversityName().equalsIgnoreCase(u.getUniversityName())) {
                continue;
            }

            int credits = s.getCreditsEnrolled();
            double tuition = u.calculateTuition(credits, s.isInstate());
            double lateFee = u.calculateLateFee(tuition, s.isLateFeeAssessed());
            double incidental = u.calculateIncidentalFee(credits);
            double health = u.calculateHealthCare(credits, s.isHealthOption());
            double meal = u.getMealPlanCost(s.getFoodOption());
            double total = tuition + lateFee + incidental + health + meal;

            printStudent(s, tuition, lateFee, incidental, health, meal, total);

            studentCount++;
            if (s.isInstate()) {
                instateCount++;
            }
            int planIndex = s.getFoodOption() - 'A';
            if (planIndex >= 0 && planIndex <= 2) {
                planCounts[planIndex]++;
                planTotals[planIndex] += meal;
            }
            tuitionTotal += tuition;
            lateFeeTotal += lateFee;
            incidentalTotal += incidental;
            healthTotal += health;
        }

        printTotals(u, studentCount, instateCount, planCounts, planTotals,
                tuitionTotal, lateFeeTotal, incidentalTotal, healthTotal);
    }

    private void printHeader(University u) {
        out.println();
        out.println(center(u.getUniversityName().toUpperCase()));
        out.println(center(u.getStreetAddress()));
        out.println(center(u.getCity() + ", " + u.getState() + " " + u.getZip()));
        out.println(center(formatPhone(u.getPhoneNumber())));
        out.println();
    }

    private void printStudent(Student s, double tuition, double lateFee, double incidental,
            double health, double meal, double total) {
        out.printf("%-14s%-46s%-10s%3d%n", "NAME", s.getName().toString(), "CREDITS",
                s.getCreditsEnrolled());
        out.printf("%-14s%s%n", "ADDRESS", s.getStreetAddress() + ", " + s.getCity() + ", "
                + s.getState() + " " + s.getZip());
        out.printf("%-14s%s%n", "PHONE", formatPhone(s.getPhoneNumber()));
        out.printf("%-14s%s%n", "TUITION", money(tuition));
        out.printf("%-14s%s%n", "LATE FEE", money(lateFee));
        out.printf("%-14s%s%n", "INCIDENTAL", money(incidental));
        out.printf("%-14s%s%n", "HEALTH CARE", money(health));
        out.printf("%-14s%-34s%-10s%s%n", "MEAL PLAN", money(meal), "TOTAL", money(total));
        out.println();
    }

    private void printTotals(University u, int studentCount, int instateCount,
            int[] planCounts, double[] planTotals, double tuitionTotal, double lateFeeTotal,
            double incidentalTotal, double healthTotal) {
        double foodSubTotal = planTotals[0] + planTotals[1] + planTotals[2];
        double grandTotal = foodSubTotal + tuitionTotal + lateFeeTotal + incidentalTotal
                + healthTotal;

        out.println();
        out.println(center(u.getUniversityName().toUpperCase() + " TOTALS"));
        out.println();
        out.printf("%-22s%d%n", "NUMBER OF STUDENTS", studentCount);
        out.printf("%-22s%d%n", "INSTATE", instateCount);
        out.printf("%-22s%d%n", "OUT OF STATE", studentCount - instateCount);
        out.printf("%-22s%-18s%4d     %s%n", "MEAL PLAN", "3 Meals a day", planCounts[0],
                money(planTotals[0]));
        out.printf("%-22s%-18s%4d     %s%n", "", "2 Meals a day", planCounts[1],
                money(planTotals[1]));
        out.printf("%-22s%-18s%4d     %s%n", "", "1 Meal a day", planCounts[2],
                money(planTotals[2]));
        out.printf("%-22s%-27s%s%n", "", "FOOD SUB TOTAL", money(foodSubTotal));
        out.printf("%-22s%s%n", "TUITION", money(tuitionTotal));
        out.printf("%-22s%s%n", "LATE FEE", money(lateFeeTotal));
        out.printf("%-22s%s%n", "INCIDENTAL", money(incidentalTotal));
        out.printf("%-22s%-26s%-8s%s%n", "HEALTH CARE", money(healthTotal), "TOTAL",
                money(grandTotal));
        out.println();
        out.println(repeat('-', PAGE_WIDTH));
    }

    // Prints the students whose university is not in the university file.
    public void printUnmatched(ArrayList<Student> unmatched) {
        if (unmatched.isEmpty()) {
            return;
        }
        out.println();
        out.println(center("STUDENTS WITH NO MATCHING UNIVERSITY RECORD"));
        out.println();
        for (Student s : unmatched) {
            out.printf("%-30s%-12s%s%n", s.getName().toString(), s.getStudentId(),
                    s.getUniversityName());
        }
        out.println();
    }

    private static String money(double amount) {
        return String.format("$%,11.2f", amount);
    }

    private static String center(String text) {
        int padding = Math.max(0, (PAGE_WIDTH - text.length()) / 2);
        return repeat(' ', padding) + text;
    }

    private static String repeat(char c, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(c);
        }
        return sb.toString();
    }

    // Returns the phone as (703) 334-5343 from 7033345343.
    private static String formatPhone(String phone) {
        String digits = phone.replaceAll("\\D", "");
        if (digits.length() != 10) {
            return phone;
        }
        return "(" + digits.substring(0, 3) + ") " + digits.substring(3, 6) + "-"
                + digits.substring(6);
    }
}
