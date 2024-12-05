package db;

import users.Member;
import users.Team;

import java.util.ArrayList;

public class DataManager {
    public static Member getMemberById(int id, ArrayList<Member> members) {
        for (Member member : members) {
            if (member.getId() == id) {
                return member;
            }
        }
        return null;
    }

    public static Team getTeamById(int id, ArrayList<Team> teams) {
        for (Team team : teams) {
            if (team.getId() == id) {
                return team;
            }
        }
        return null;
    }


    public static ArrayList<Team> getTeamsWithMembers(ArrayList<Team> teams, ArrayList<Member> members) {
        for (Team team : teams) {
            for (Member member : members) {
                if (member.getId() == team.getId()) {
                    team.addMember(member);
                }
            }
        }
        return teams;
    }

}
