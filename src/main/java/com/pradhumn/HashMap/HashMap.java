package com.pradhumn.HashMap;

import java.util.ArrayList;
import java.util.LinkedList;

public class HashMap<K, V> {
    int n; // Bucket size
    int N; // No. of elements
    private static final double LOAD_FACTOR = 0.75;  // (N/n)

    LinkedList<Node> arr[];
    
    private class Node {
        K k;
        V v;
        public Node(K k, V v) {
            this.k = k;
            this.v = v;
        } 
        public K getKey() {
            return this.k;
        }
        public V getValue() {
            return this.v;
        }
        public void setValue(V v) {
            this.v = v;
        }
    }
    
    @SuppressWarnings("unchecked")
    public HashMap() {
        this.N = 0;
        this.n = 4;
        arr = new LinkedList[n];
        // Initialize linkedlist
        for(int i = 0;i < n; i++) {
            arr[i] = new LinkedList<>();
        }
    }
    
    @SuppressWarnings("unchecked")
    private void reHashing() {
        // create a new array
        LinkedList<Node> oldArr[] = arr;
        arr = new LinkedList[2*n];
        n = 2*n;
        N = 0;
        for(int i = 0;i < n; i++) {
            arr[i] = new LinkedList<>();
        }
        for(int i = 0;i < oldArr.length; i++) {
            LinkedList<Node> currList = oldArr[i];
            for(int j = 0;j < currList.size(); j++) {
                Node currNode = currList.get(j);
                put(currNode.k, currNode.v);
            }
        }
    }

    private int getHashIdx(K key) {
        int idx = (Math.abs(key.hashCode())) % n;
        return idx;
    }

    private Node searchNode(K key) {
        int hashIdx = getHashIdx(key);
        LinkedList<Node> currList = arr[hashIdx];
        for(int i = 0;i < currList.size(); i++) {
            Node currNode = currList.get(i);
            if(currNode.getKey().equals(key)) return currNode;
        }
        return null;
    }

    // Put Method
    public void put(K key, V value) {
        int hashIdx = getHashIdx(key);
        // Check if node exists
        Node currNode = searchNode(key); 
        if(currNode == null) {
            currNode = new Node(key, value);
            arr[hashIdx].add(currNode);
            N++;
        } else {
            currNode.setValue(value);
        }
        double currLoadFactor = (double) N/n;

        if(currLoadFactor > LOAD_FACTOR) {
            reHashing();
        }
    }

    // Get Method
    public V get(K key) {
        
        // Check if node exists
        Node currNode = searchNode(key); 
        if(currNode == null) return null;
        return currNode.getValue();
    }

    // Contains Key
    public boolean containsKey(K key) {
        return searchNode(key) != null;
    }

    // Delete Key
    public V deleteKey(K key) {
        Node currNode = searchNode(key); 
        int hashIdx = getHashIdx(key);
        if(currNode != null) {
            arr[hashIdx].remove(currNode);
            N--;
            return currNode.getValue();
        }
        return null;
    }

    // Get Keyset
    public ArrayList<K> getKeySet() {
        ArrayList<K> list = new ArrayList<>();
        for(int i = 0;i < n; i++) {
            LinkedList<Node> currList = arr[i];
            for(int j = 0;j < currList.size(); j++) {
                Node currNode = currList.get(j);
                list.add(currNode.getKey());
            }
        }
        return list;
    }
}

