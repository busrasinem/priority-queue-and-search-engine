/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package project_3;

/**
 *
 * @author Büşra Karadeniz
 */
//binary search tree object is created from this class.
public class BinarySearchTree {

    //root of node tree.
    Node root;

    //method of adding data to the tree.
    void insert(String newData) {
        //new node is created.
        Node newNode = new Node(newData);
        //if the tree has no root, the new node becomes root.
        if (root == null) {
            root = newNode;
        } //if the tree has a root.
        else {
            //temp variable required to traverse the tree.
            Node temp = root;
            while (temp != null) {
                //By comparing the newData value with the temp.data, 1 is returned. If the newData
                //is greater than the temp.data, a node is added to the right of the root.
                if (newData.compareTo(temp.data) > 0) {
                    //if the temp right is empty, the new node is added.
                    if (temp.right == null) {
                        temp.right = newNode;
                        return;
                    }
                    //if temp is not null it will continue to traverse to the right.
                    temp = temp.right;
                } //By comparing the newData value with the temp.data,, -1 is returned. If the newData
                //is less than the temp.data. A node is added to the left of the root. 
                else if (newData.compareTo(temp.data) < 0) {
                    //if the temp left is empty, the new node is added.
                    if (temp.left == null) {
                        temp.left = newNode;
                        return;
                    }
                    //if temp is not null it will continue to traverse to the left.
                    temp = temp.left;
                } else {
                    return;
                }
            }
        }
    }

    //in this method, when adding a key to the tree, it searches to see if there is a value matching the key in the tree, and if it finds a match, the frequency of the encountered key is increased.
    boolean search(String key) {
        //if the tree has no root, returns false.
        if (root == null) {
            return false;
        } //if the tree has root.
        else {
            //temp variable required to traverse the tree.
            Node temp = root;
            //to travers tree for searching matching
            while (temp != null) {
                //if the data in temp is less than the key, the right of it is searched.
                if (temp.data.compareTo(key) < 0) {
                    //it will continue to traverse to the right.
                    temp = temp.right;
                    //if the data in temp is grater than the key, the right of it is searched.
                } else if (temp.data.compareTo(key) > 0) {
                    //it will continue to traverse to the left.
                    temp = temp.left;
                } else {
                    //if the data of the temp matches the key, the number of the temp's number is incremented.
                    temp.number++;
                    return true;
                }
            }
            //if the tree does not have the same data, false is returned.
            return false;
        }
    }

    //this method searches the tree for the key parameter and returns the frequency of the relevant key.
    int wordFrequency(String key) {
        //if the tree has no root, returns false.
        if (root == null) {
            return 0;
        }//if the tree has root. 
        else {
            //temp variable required to traverse the tree.
            Node temp = root;
            //to travers tree for searching matching
            while (temp != null) {
                //if the data in temp is less than the key, the right of it is searched.
                if (temp.data.compareTo(key) < 0) {
                    //it will continue to traverse to the right.
                    temp = temp.right;
                    //if the data in temp is grater than the key, the right of it is searched.
                } else if (temp.data.compareTo(key) > 0) {
                    //it will continue to traverse to the left.
                    temp = temp.left;
                } else {
                    //if the data of the temp matches the key, the number of the temp's number is returned.
                    return temp.number;
                }
            }
            //if the tree does not have the same data, 0 is returned.
            return 0;
        }
    }
}
