package db;

import users.Member;

import java.util.ArrayList;

public class MemberDataManager {
    private ArrayList<Member> members;
    public MemberDataManager(ArrayList<Member> members) {
        this.members = members;
    }
    public ArrayList<Member> getMembers() {
        return members;
    }


    public Member getMemberById(int memberId) {
        for (Member member : members) {
            if (member.getId() == memberId) {
                return member;
            }
        }
        return null;
    }
}
