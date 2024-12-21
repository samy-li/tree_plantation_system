package db;

import trees.Tree;

import java.util.ArrayList;

public class TreeDataManager {
    private ArrayList<Tree> trees;
    public TreeDataManager(ArrayList<Tree> trees) {
        this.trees = trees;
    }

    public ArrayList<Tree> getTeams() {
        return trees;
    }

    public Tree getTeamById(int id) {
        for (Tree tree : this.trees) {
            if (tree.getId() == id) {
                return tree;
            }
        }
        return null;
    }
}
