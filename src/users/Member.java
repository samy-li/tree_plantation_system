package users;


import trees.Tree;
import java.util.ArrayList;

public class Member {
    private int id;
    private String name;
    private String role;

    public Member(int id, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;

    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public ArrayList<Tree> getPlantedTrees() {
        return null;
    }
}

