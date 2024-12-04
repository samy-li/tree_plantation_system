package users;

import db.DataBase;
import trees.Tree;
import java.util.ArrayList;
import java.util.List;

public class Team {

    private int id;
    private String teamName;
    private int organizationId;
    private String leaderName;
    private String leaderEmail;
    private int numberOfMembers;
    private  String focusArea;
    private List<Member> teamMembers;
    public Team(int id, String teamName,int organizationId, String leaderName, String leaderEmail, int numberOfMembers, String focusArea) {
        this.id = id;
        this.teamName = teamName;
        this.organizationId = organizationId;
        this.leaderName = leaderName;
        this.leaderEmail = leaderEmail;
        this.numberOfMembers = numberOfMembers;
        this.focusArea = focusArea;
        this.teamMembers = new ArrayList<>();

    }