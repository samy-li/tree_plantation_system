package db;

import users.Member;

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
}
