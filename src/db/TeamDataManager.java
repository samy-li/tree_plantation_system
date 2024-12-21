package db;

import users.Team;

import java.util.ArrayList;

public class TeamDataManager {
    private ArrayList<Team> teams;
    public TeamDataManager(ArrayList<Team> teams) {
        this.teams = teams;
    }

    public ArrayList<Team> getTeams() {
        return teams;
    }

    public Team getTeamById(int id) {
        for (Team team : this.teams) {
            if (team.getId() == id) {
                return team;
            }
        }
        return null;
    }
}
