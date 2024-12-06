package users;

import db.Database;
import organization.Organization;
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
    private String focusArea;
    private List<Member> teamMembers;
    private Organization organization;

    public Team(int id, String teamName, int organizationId, String leaderName, String leaderEmail, int numberOfMembers, String focusArea) {
        this.id = id;
        this.teamName = teamName;
        this.organizationId = organizationId;
        this.leaderName = leaderName;
        this.leaderEmail = leaderEmail;
        this.numberOfMembers = numberOfMembers;
        this.focusArea = focusArea;
        this.teamMembers = new ArrayList<>();
        this.organization = null;

    }


    public int getId() {
        return id;
    }


    public String getTeamName() {
        return teamName;
    }


    public List<Member> getMembers() {
        return teamMembers;
    }


    public Member getMemberById(int id) {
        for (Member member : this.teamMembers) {
            if (member.getId() == id) {
                return member;
            }
        }
        return null;
    }


    public void addMember(Member member) {
        this.teamMembers.add(member);
    }

   public ArrayList<Tree> getPlantedTrees() {
        return null;
   }

    public int getOrganizationId() {
        return organizationId;
    }

    public void setOrganization(Organization org) {
        this.organization = org;
    }
    public Organization getOrganization(){
        return this.organization;
    }


}