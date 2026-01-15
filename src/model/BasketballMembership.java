package model;

public class BasketballMembership extends Membership {
    private static final double BASE_FEE = 450.0;

    public BasketballMembership(int id, String name, Coach coach, int durationTerm) {
        super(id, name, coach, durationTerm);
    }

    @Override
    public double calculateMonthlyFee() {
        return applyDiscount(BASE_FEE);
    }

    @Override
    public void displayDetails() {
        System.out.println("=== Basketball Membership ===");
        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + memberName);
        System.out.println("Assigned Coach: " + assignedCoach);
        System.out.println("Duration: " + durationTerm + " Months");
        System.out.println("Monthly Fee: " + calculateMonthlyFee() + " TL");
    }

    @Override
    public String toString() {
        return "[Basketball] " + super.toString() + ", Fee: " + calculateMonthlyFee() + " TL";
    }
}