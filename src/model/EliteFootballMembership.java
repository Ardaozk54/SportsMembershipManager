package model;

public class EliteFootballMembership extends FootballMembership {
    private boolean includesCleats;
    private static final double ELITE_FEE = 750.0;
    private static final double CLEATS_FEE = 200.0;

    public EliteFootballMembership(int id, String name, Coach coach, int durationTerm, String team, boolean cleats) {
        super(id, name, coach, durationTerm, team);
        this.includesCleats = cleats;
    }

    public boolean isIncludesCleats() {
        return includesCleats;
    }

    @Override
    public double calculateMonthlyFee() {
        double total = ELITE_FEE;
        if (includesCleats) {
            total += CLEATS_FEE;
        }
        return applyDiscount(total);
    }

    @Override
    public void displayDetails() {
        System.out.println("=== Elite Football Membership ===");
        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + memberName);
        System.out.println("Assigned Coach: " + assignedCoach);
        System.out.println("Duration: " + durationTerm + " Months");
        System.out.println("Team Name: " + teamName);
        System.out.println("Includes Cleats: " + (includesCleats ? "Yes" : "No"));
        System.out.println("Monthly Fee: " + calculateMonthlyFee() + " TL");
    }

    @Override
    public String toString() {
        return "[Elite Football] " + "ID: " + memberId + ", Name: " + memberName + ", Coach: " + assignedCoach + 
               ", Team: " + teamName + ", Cleats: " + (includesCleats ? "Yes" : "No") + ", Fee: " + calculateMonthlyFee() + " TL";
    }
}