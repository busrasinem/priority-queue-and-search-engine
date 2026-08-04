# priority-queue-and-search-engine

## Project Overview
🔍 This project is an advanced Java-based search engine and text processing system that indexes multiple text documents using **Binary Search Trees (BST)** and ranks search query results using a custom **Min-Heap (Priority Queue)** data structure[cite: 61]. It parses HTML/text files, filters out punctuation and stop-words (`ignoreList.txt`), calculates query word frequencies across documents, and ranks them by relevance[cite: 61].

---

## Key Features
* **Binary Search Tree (BST) Document Indexing:** Builds independent word-frequency search trees for multiple source documents (`cse22501.html` through `cse22510.html`)[cite: 61].
* **Min-Heap Ranking System:** Collects multi-word query relevance scores and organizes them using a min-heap implementation (`MinHeap`), sorting the documents from highest to lowest relevance[cite: 59, 61].
* **Stop-Word & Noise Filtering:** Cleans document tokens by converting them to lowercase, stripping punctuation and HTML tags, and filtering out common terms using an exclusion list (`ignoreList.txt`)[cite: 61].
* **Multi-Word Query Evaluation:** Supports single or multi-word queries, computing combined relevance metrics across multiple files[cite: 61].

---

## Project Structure
* `Search_Engine.java`: The primary execution entry point that handles user queries, manages the array of document BSTs, and coordinates heap ranking[cite: 61].
* `BinarySearchTree.java`: Implements BST creation, node insertion, matching word searches, and frequency lookups (`wordFrequency`)[cite: 58].
* `MinHeap.java`: Implements priority queue operations (`insert`, `heapify`, `deleteMin`, `heapSort`) to rank search outputs[cite: 59].
* `Node.java`: Represents individual data elements containing terms and frequency counters[cite: 60].

---

## Which Class Starts the Program?
The application execution begins at the search engine interface:
* **`Search_Engine.java`** (Run this class to initialize document trees and start processing user queries)[cite: 61].

---

## Requirements
* Java Development Kit (JDK)
* Document dataset (`cse22501.html` to `cse22510.html`) and `ignoreList.txt` in the working directory[cite: 61].
