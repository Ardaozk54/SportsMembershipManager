package model;

public class TennisMembership extends Membership {
    private boolean includesCourtRes;
    private static final double BASE_FEE = 400.0;
    private static final double COURT_RES_FEE = 150.0;

    public TennisMembership(int id, String name, Coach coach, int durationTerm, boolean courtRes) {
        super(id, name, coach, durationTerm);
        this.includesCourtRes = courtRes;
    }

    public boolean isIncludesCourtRes() {
        return includesCourtRes;
    }

    @Override
    public double calculateMonthlyFee() {
        double total = BASE_FEE;
        if (includesCourtRes) {
            total += COURT_RES_FEE;
        }
        return applyDiscount(total);
    }

    @Override
    public void displayDetails() {
        System.out.println("=== Tennis Membership ===");
        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + memberName);
        System.out.println("Assigned Coach: " + assignedCoach);
        System.out.println("Duration: " + durationTerm + " Months");
        System.out.println("Includes Court Reservation: " + (includesCourtRes ? "Yes" : "No"));
        System.out.println("Monthly Fee: " + calculateMonthlyFee() + " TL");
    }

    @Override
    public String toString() {
        return "[Tennis] " + super.toString() + ", Court Res: " + (includesCourtRes ? "Yes" : "No") + ", Fee: " + calculateMonthlyFee() + " TL";
    }
}