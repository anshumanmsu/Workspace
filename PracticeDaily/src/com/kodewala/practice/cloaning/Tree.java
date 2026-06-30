package com.kodewala.practice.cloaning;

public class Tree implements Cloneable {

    String treeName;
    String treeAddress;
    int treePrice;

    Tree(String treeName, String treeAddress, int treePrice) {
        this.treeAddress = treeAddress;
        this.treeName = treeName;
        this.treePrice = treePrice;
    }

    @Override
    public Tree clone() throws CloneNotSupportedException {
        return (Tree) super.clone(); // real cloning
    }

    public static void main(String[] args) throws CloneNotSupportedException {

        Tree t = new Tree("Banyan", "Sultanpur", 25000);

        Tree t1 = t.clone();

        System.out.println("Original Tree:");
        System.out.println(t.treeName + " " + t.treeAddress + " " + t.treePrice);

        System.out.println("Cloned Tree:");
        System.out.println(t1.treeName + " " + t1.treeAddress + " " + t1.treePrice);
    }
}