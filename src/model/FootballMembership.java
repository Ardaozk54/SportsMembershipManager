package model;

public class FootballMembership extends Membership {
    protected String teamName;
    private static final double BASE_FEE = 500.0;

    public FootballMembership(int id, String name, Coach coach, int durationTerm, String team) {
        super(id, name, coach, durationTerm);
        this.teamName = team;
    }

    public String getTeamName() {
        return teamName;
    }

    @Override
    public double calculateMonthlyFee() {
        return applyDiscount(BASE_FEE);
    }

    @Override
    public void displayDetails() {
        System.out.println("=== Football Membership ===");
        System.out.println("Member ID: " + memberId);
        System.out.println("Member Name: " + memberName);
        System.out.println("Assigned Coach: " + assignedCoach);
        System.out.println("Duration: " + durationTerm + " Months");
        System.out.println("Team Name: " + teamName);
        System.out.println("Monthly Fee: " + calculateMonthlyFee() + " TL");
    }

    @Override
    public String toString() {
        return "[Football] " + super.toString() + ", Team: " + teamName + ", Fee: " + calculateMonthlyFee() + " TL";
    }
}