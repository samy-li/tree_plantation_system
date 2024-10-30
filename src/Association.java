import com.sun.java.util.jar.pack.Package;

import java.util.ArrayList;

public class Association {
    private String name;
    private ArrayList<Member> members;
    public Association(String name){
        this.name = name;
        this.members = new ArrayList<>();

    }
    public void addMember(Member member){
        this.members.add(member);
    }
}