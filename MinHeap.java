/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project_3;

/**
 *
 * @author busrasinem
 */
//heap object is created from this class.
public class MinHeap {

    //array implementation of the heap. heap array holds node objects.
    Node heap[];
    //it depends on the number of elements inserted to the array.
    private int size;

    public MinHeap(int N) {
        //an N size heap array is created.
        heap = new Node[N];
        size = 0;
    }

    //required method for sorting heap in array.
    int parent(int index) {
        return (index - 1) / 2;
    }

    //required method for sorting heap in array.
    void swap(int i, int j) {
        Node temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    //insert element to heap.
    void insert(Node data) {
        //if size is less than array's length.
        if (heap.length > size) {
            //data is added to the end of the elements in the array.
            heap[size] = data;
            //if the data of the newly added element is greater than its parent, it is replaced.
            int current = size;
            int parent = parent(current);
            while ((heap[current].number) < (heap[parent].number)) {
                swap(current, parent);
                current = parent;
                parent = parent(current);
            }
            //size is increased.
            size++;
            //if size is greater than array's length.
        } else {
            System.out.println("full");
        }
    }

    //heapify is the process of creating a heap data structure from a binary tree.
    void heapify() {
        int lastindex = size - 1;
        int parent = parent(lastindex);
        for (int i = parent; i >= 0; i--) {
            minheap(i);
        }
    }

    //this method iteratively tries to minimize the value of the root node.
    void minheap(int i) {
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        int min = i;
        if (left < size && heap[left].number < (heap[min].number)) {
            min = left;
        }
        if (right < size && heap[right].number < (heap[min]).number) {
            min = right;
        }
        if (min != i) {
            swap(min, i);
            minheap(min);
        }
    }

    //this method deletes and returns the smallest element in the heap.
    Node deleteMin() {
        Node deleted = heap[0];
        heap[0] = heap[size - 1];
        size--;
        heapify();
        return deleted;
    }

    //this method sorts min heap from max to min.
    void heapSort() {
        heapify();
        int counter = size;
        for (int i = size - 1; i >= 0; i--) {
            Node delete = deleteMin();
            heap[i] = delete;
        }
        size = counter;
    }

    //this method prints the elements in the heap//
    void print() {
        //to get data of node in heap.
        String str = "";
        //if there is element in heap
        if (size != 0) {
            //to traverse the heap.
            for (int i = 0; i < size; i++) {
                str = heap[i].data;
                //to print in a format.
                if (i != size - 1) {
                    str += ", ";
                }
                //to print the output stream.
                System.out.print(str);
            }
            System.out.println("");
            //if there is no element in heap
        } else {
            System.out.println("The word that you are looking for is not found in trees.");
        }
    }
}
