package system;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Collections;
import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Scanner;

import model.Membership;
import model.Coach;
import model.FootballMembership;
import model.BasketballMembership;
import model.TennisMembership;
import model.EliteFootballMembership;
import comparator.MemberIdComparator;
import comparator.MemberNameComparator;

public class SportsManagementSystem {
    private static ArrayList<Membership> memberList = new ArrayList<Membership>();
    private static HashSet<Integer> memberIds = new HashSet<Integer>();

    public static boolean addMember(Membership m) {
        if (memberIds.contains(m.getMemberId())) {
            return false;
        }
        memberList.add(m);
        memberIds.add(m.getMemberId());
        return true;
    }

    public static boolean deleteMember(int id) {
        for (int i = 0; i < memberList.size(); i++) {
            if (memberList.get(i).getMemberId() == id) {
                memberList.remove(i);
                memberIds.remove(id);
                Membership.decreaseTotalMembers();
                return true;
            }
        }
        return false;
    }

    public static String displayAllMembers() {
        String result = "";
        for (Membership m : memberList) {
            result += m.toString() + "\n";
        }
        if (result.equals("")) {
            result = "No members found.";
        }
        return result;
    }

    public static String displayByType(String type) {
        String result = "";
        if (type.equalsIgnoreCase("Football")) {
            for (Membership m : memberList) {
                if (m instanceof FootballMembership && !(m instanceof EliteFootballMembership)) {
                    result += m.toString() + "\n";
                }
            }
        } else if (type.equalsIgnoreCase("Basketball")) {
            for (Membership m : memberList) {
                if (m instanceof BasketballMembership) {
                    result += m.toString() + "\n";
                }
            }
        } else if (type.equalsIgnoreCase("Tennis")) {
            for (Membership m : memberList) {
                if (m instanceof TennisMembership) {
                    result += m.toString() + "\n";
                }
            }
        } else if (type.equalsIgnoreCase("EliteFootball")) {
            for (Membership m : memberList) {
                if (m instanceof EliteFootballMembership) {
                    result += m.toString() + "\n";
                }
            }
        }
        if (result.equals("")) {
            result = "No members found for type: " + type;
        }
        return result;
    }

    public static double calculateTotalRevenue() {
        double total = 0;
        for (Membership m : memberList) {
            total += m.calculateMonthlyFee();
        }
        return total;
    }

    public static String search(String keyword) {
        String result = "";
        String lowerKeyword = keyword.toLowerCase();
        
        for (Membership m : memberList) {
            boolean found = false;
            if (String.valueOf(m.getMemberId()).contains(keyword)) found = true;
            if (m.getMemberName().toLowerCase().contains(lowerKeyword)) found = true;
            if (m.getAssignedCoach() != null && 
                m.getAssignedCoach().getName().toLowerCase().contains(lowerKeyword)) found = true;
            
            if (m instanceof FootballMembership) {
                FootballMembership fm = (FootballMembership) m;
                if (fm.getTeamName().toLowerCase().contains(lowerKeyword)) found = true;
            }
            
            if (found) {
                result += m.toString() + "\n";
            }
        }
        if (result.equals("")) {
            result = "No members found matching: " + keyword;
        }
        return result;
    }

    public static void sortById() {
        Collections.sort(memberList, new MemberIdComparator());
    }

    public static void sortByName() {
        Collections.sort(memberList, new MemberNameComparator());
    }

    public static boolean validateCoachSpecialization(String sportType, String specialization) {
        if (sportType.equalsIgnoreCase("Football") || sportType.equalsIgnoreCase("EliteFootball")) {
            return specialization.equalsIgnoreCase("Football");
        } else if (sportType.equalsIgnoreCase("Basketball")) {
            return specialization.equalsIgnoreCase("Basketball");
        } else if (sportType.equalsIgnoreCase("Tennis")) {
            return specialization.equalsIgnoreCase("Tennis");
        }
        return false;
    }

    public static String readFromFile(String filename) {
        String result = "";
        int addedCount = 0;
        int failedCount = 0;
        
        try {
            File file = new File(filename);
            Scanner input = new Scanner(file);
            
            while (input.hasNext()) {
                String type = input.next();
                int id = input.nextInt();
                String memberName = input.next();
                String coachName = input.next();
                String specialization = input.next();
                
                
                int duration = 1; 
                if(input.hasNextInt()) {
                    duration = input.nextInt();
                }

                Coach coach = new Coach(coachName, specialization);
                Membership member = null;
                
                if (type.equalsIgnoreCase("Football")) {
                    String teamName = input.next();
                    member = new FootballMembership(id, memberName, coach, duration, teamName);
                } else if (type.equalsIgnoreCase("Basketball")) {
                    member = new BasketballMembership(id, memberName, coach, duration);
                } else if (type.equalsIgnoreCase("Tennis")) {
                    boolean courtRes = input.nextBoolean();
                    member = new TennisMembership(id, memberName, coach, duration, courtRes);
                } else if (type.equalsIgnoreCase("EliteFootball")) {
                    String teamName = input.next();
                    boolean cleats = input.nextBoolean();
                    member = new EliteFootballMembership(id, memberName, coach, duration, teamName, cleats);
                }
                
                if (member != null) {
                    if (addMember(member)) {
                        addedCount++;
                    } else {
                        failedCount++;
                        Membership.decreaseTotalMembers();
                    }
                }
            }
            input.close();
            result = "File read successfully!\nAdded: " + addedCount + " members\nFailed (duplicate ID): " + failedCount;
            
        } catch (Exception e) {
            result = "Error reading file: " + e.getMessage();
        }
        
        return result;
    }
    
        public static String saveToFile(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Membership m : memberList) {
                StringBuilder line = new StringBuilder();
                
                String type = "";
                if (m instanceof EliteFootballMembership) type = "EliteFootball";
                else if (m instanceof FootballMembership) type = "Football";
                else if (m instanceof BasketballMembership) type = "Basketball";
                else if (m instanceof TennisMembership) type = "Tennis";
                
                line.append(type).append(" ")
                    .append(m.getMemberId()).append(" ")
                    .append(m.getMemberName()).append(" ")
                    .append(m.getAssignedCoach().getName()).append(" ")
                    .append(m.getAssignedCoach().getSpecialization()).append(" ")
                    .append(m.getDurationTerm()).append(" ");

                if (m instanceof EliteFootballMembership) {
                    EliteFootballMembership em = (EliteFootballMembership) m;
                    line.append(em.getTeamName()).append(" ")
                        .append(em.isIncludesCleats());
                } else if (m instanceof FootballMembership) {
                    line.append(((FootballMembership) m).getTeamName());
                } else if (m instanceof TennisMembership) {
                    line.append(((TennisMembership) m).isIncludesCourtRes());
                } 

                writer.write(line.toString());
                writer.newLine();
            }
            return "Members saved successfully to " + filename;
        } catch (IOException e) {
            return "Error saving file: " + e.getMessage();
        }
    }

    public static int getMemberCount() {
        return memberList.size();
    }

    public static ArrayList<Membership> getMemberList() {
        return memberList;
    }

    public static boolean isIdExists(int id) {
        return memberIds.contains(id);
    }
}