/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project_3;


/**
 *
 * @author Büşra Karadeniz
 */
//node is generated from this class to be an element to BinarySearchTree.
public class Node {
    //attributes of the class
    String data;
    int number;
    Node left;
    Node right;
    //the constructor of the class produces the object of this class with the variable named data.
    public Node(String data) {
        this.data = data;
        //number is 1 when creating node.
        this.number = 1;
    }

}
