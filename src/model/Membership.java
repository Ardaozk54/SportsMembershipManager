package model;

import interfaces.IFinancial;

public abstract class Membership implements IFinancial {
    protected int memberId;
    protected String memberName;
    protected Coach assignedCoach;
    protected int durationTerm; // Üyelik süresi: 1, 6 veya 12 ay
    private static int totalMembers = 0;

    public Membership(int id, String name, Coach coach, int durationTerm) {
        this.memberId = id;
        this.memberName = name;
        this.assignedCoach = coach;
        this.durationTerm = durationTerm;
        totalMembers++;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public Coach getAssignedCoach() {
        return assignedCoach;
    }

    public int getDurationTerm() {
        return durationTerm;
    }

    public static int getTotalMembers() {
        return totalMembers;
    }

    public static void decreaseTotalMembers() {
        if (totalMembers > 0) {
            totalMembers--;
        }
    }

 
    protected double applyDiscount(double rawFee) {
        if (durationTerm == 12) {
            return rawFee * 0.80; // %20 
        } else if (durationTerm == 6) {
            return rawFee * 0.90; // %10 
        }
        return rawFee;     }

    public abstract void displayDetails();

    @Override
    public String toString() {
        return "ID: " + memberId + ", Name: " + memberName + ", Coach: " + assignedCoach + ", Duration: " + durationTerm + " Months";
    }
}