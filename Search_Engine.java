/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project_3;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Büşra Karadeniz
 */
public class Search_Engine {

    public static void main(String[] args) throws FileNotFoundException, IOException {
        String answer = "y";
        //used loop to get query from user.
        do {
            //a heap of size 10 was created for the files.
            MinHeap heap = new MinHeap(10);
            //to get query from user.
            Scanner input = new Scanner(System.in);
            System.out.print("Enter Query: ");
            String queryLine = input.nextLine();
            //a few word query can be entered.
            String[] query = queryLine.split(" ");
            //array that holds the trees, where the words' frequencies on the files are kept.
            ArrayList<BinarySearchTree> bstArray = new ArrayList<BinarySearchTree>();
            //creating trees of 10 files and performing heap operations.
            for (int i = 1; i < 11; i++) {
                //regarding the names of the project given names.
                String str = "cse225";
                if (i == 10) {
                    str += 10;
                } else {
                    str += "0" + i;
                }
                //the binarysearchtree object from the createBST method is added to the bstArray.
                bstArray.add(createBST(str));
            }
            //searching the query in the trees that in the array and throwing to heap.
            IntoTheHeap(heap, bstArray, query);
            //to sort frm max to min.
            heap.heapSort();
            //print to heap
            heap.print();
            //does the user want to continue the query as a result of the operations?
            do {
                System.out.println("Do you want to quit? y/n");
                answer = input.next();
                if (answer.equalsIgnoreCase("n") || answer.equalsIgnoreCase("y")) {
                    break;
                }
            } while (true);
            if (answer.equalsIgnoreCase("y")) {
                System.out.println("Search Ended\nBye.");
                break;
            }
        } while (true);
    }

    //this method opens the files given in the project according to the filename in the parameter it receives, creates a binary search tree from the files given in the project and returns it.
    public static BinarySearchTree createBST(String docName) throws FileNotFoundException, IOException {
        //get file name to read file from user.
        FileReader fileReader_from = new FileReader(docName + ".html");
        //variable required to read the file line by line.
        String line1;
        //first file is read.
        BufferedReader br1 = new BufferedReader(fileReader_from);
        //word_tree keeps the words in the file read and their frequency.
        BinarySearchTree word_tree = new BinarySearchTree();
        //array required to not pass punctuation marks and html tags in the file to word_tree.
        String[] punctuationOrTags = {".", ",", ":", ";", "!", "", "?", "-", "...", "/", "<DOC>", "<DOCNO>", "</DOCNO>", "<TITLE>", "</TITLE>", "<AUTHOR>", "</AUTHOR>", "<BIBLIO>", "</BIBLIO>", "<TEXT>", "</TEXT>", "</DOC>"};
        //required to check for satisfying with punction or html tag.
        boolean ispunctuationOrTags = false;
        //The file is read line by line, to the end.
        while ((line1 = br1.readLine()) != null) {
            //the words in the line read are taken and thrown into the arr array.
            String[] arr = line1.split(" ");
            //the arr array is navigated.
            for (String ss : arr) {
                ss = ss.toLowerCase();
                //check if the string sent to the isIgnore method exists in the ignoreList.txt file.
                if (!isIgnore(ss)) {
                    //if not, punctuation or html tag is checked. if it is punctuation or html tag the loop will break and ispunctuationOrTags will be true.
                    for (String punctuationOrTag : punctuationOrTags) {
                        if (ss.equals(punctuationOrTag)) {
                            ispunctuationOrTags = true;
                            break;
                        }
                    }
                }
                //if the string in the arr array does not match any string in both ignoreList.txt and puntionOrTags array.
                if (isIgnore(ss) == false && ispunctuationOrTags == false) {
                    //If the word_tree does not contain the same word, the string is added to word_tree in the insert method, but if the same string exists,
                    //the frequency of the string is increased in the search method.
                    if (!word_tree.search(ss)) {
                        word_tree.insert(ss);
                    }
                } //if the string in the arr array matches any string in the puntionOrTags array, ispunctuationOrTags is set to false for rechecking.
                else {
                    ispunctuationOrTags = false;
                }
            }
        }
        //file is closed
        br1.close();

        return word_tree;
    }

    //this method, which compares the parameter it takes with the words in the ignore List.txt file given in the assignment, returns true if it finds a match, and false if not.
    public static boolean isIgnore(String key) throws FileNotFoundException, IOException {
        //get file name to read file from user.
        FileReader fileReader_ignore = new FileReader("ignoreList.txt");
        //variable required to read the file line by line.
        String line2;
        //second file is read.
        BufferedReader br2 = new BufferedReader(fileReader_ignore);
        //the file is read line by line, to the end.
        while ((line2 = br2.readLine()) != null) {
            //Returns true if line2 and key match
            if (line2.equalsIgnoreCase(key)) {
                return true;
            }
        }
        //file is closed
        br2.close();
        //returns false if line2 and key not match
        return false;
    }

    //it sends the binary search trees in the array it takes as a parameter to the add Heap method.
    public static void IntoTheHeap(MinHeap heap, ArrayList<BinarySearchTree> bstArray, String[] query) {
        for (int i = 0; i < 10; i++) {
            addHeap(heap, bstArray.get(i), "Doc" + (i + 1), query);
        }
    }
//this method traverse through the binary search trees and storage the relevant query and the file name of the tree to the heap.

    public static void addHeap(MinHeap heap, BinarySearchTree word_tree, String docName, String[] query) {
        //holds the necessary information to transfer to heap.
        String str = docName + "(";
        //for controlling to write the relevance of words if more than one word query is entered.
        int ctrl = 0;
        //total relevance of a multi-word query.
        int relevanceNumber = 0;
        //variable required to retrieve the corresponding word in a tree
        int number = 0;
        //if the query contains more than one word.
        if (query.length > 1) {
            //look at the words in the query array.
            for (String word : query) {
                //increment ctrl for each word in array.
                ctrl++;
                //returns number of words in tree from wordFrequency method.
                number = word_tree.wordFrequency(word);
                str += number + "";
                relevanceNumber += number;
                //setting the format of the information to be transferred to the heap
                if (ctrl != query.length) {
                    str += "+";
                }
            }
            str += "=";
            //if the query contains one word.
        } else {
            number = word_tree.wordFrequency(query[0]);
            relevanceNumber = number;
        }
        //current state information.
        str += relevanceNumber + ")";
        //if the word's relevance exists in the tree, it is inserted to the heap.
        if (relevanceNumber != 0) {
            //a node is created with the information of how many the query is in which file.
            Node node = new Node(str);
            //the value of relevance is assign to the number of the node.
            node.number = relevanceNumber;
            //it is inserted to the node heap where the relevant information about the file is located.
            heap.insert(node);
        }
    }
}
