package stage1_2;

import java.util.HashMap;
import java.util.Objects;

class LRUcache<K, V> {
    
    // node of doubly linked list
    //static nested class can acess only static members of outer class;
    //it does not need an instance of outer class to be instantiated
    //Test be the outer class and xyz be the inner static class
    //Test.xyz obj = new Test.xyz();
    static class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;
        Node<K, V> prev;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }

    }

    private final int capcity;
    private final HashMap<K, Node<K, V>> map;
    private final Node<K, V> head;
    private final Node<K, V> tail;

    public LRUcache(int capcity) {
        if (capcity <= 0) {
            throw new IllegalArgumentException(
                    "capcity must be greater than zero");
        }

        this.capcity = capcity;
        map = new HashMap<>();

        // head and tail are dummy node
        head = new Node<>(null, null);
        tail = new Node<>(null, null);

        head.next = tail;
        tail.prev = head;

    }

    // remove node from linked list
    private void removeNode(Node<K, V> node) {

        Node<K, V> previous = node.prev;
        Node<K, V> next1 = node.next;

        previous.next = next1;
        next1.prev = previous;
    }

    // insert immediately after head
    private void addAfterHead(Node<K, V> node) {
        Node<K, V> first = head.next;
        node.next = first;
        node.prev = head;

        head.next = node;
        first.prev = node;

    }

    // Move an existing node to the front
    private void moveToHead(Node<K, V> node) {

        removeNode(node);
        addAfterHead(node);
    }

    // get value
    public V get(K key) {
        Node<K, V> node = map.get(key);
        if (node == null) {
            return null;
        }
        moveToHead(node);
        return node.value;
    }

    // insert or update value
    public void put(K key, V value) {
        Node<K, V> exisNode = map.get(key);

        // key already exist
        if (exisNode != null) {
            exisNode.value = value;
            moveToHead(exisNode);

            return;
        }

        // Create new node
        Node<K, V> newNode = new Node<>(key, value);

        map.put(key, newNode);

        addAfterHead(newNode);

        // Remove least recently used node
        if (map.size() > capcity) {
            Node<K, V> lruNode = tail.prev;
            removeNode(lruNode);
            map.remove(lruNode.key);
        }

    }

    // Display cache from most to least recently used
    public void display() {
        Node<K, V> current = head.next;
        while (current != tail) {
            System.out.print(
                    "[" + current.key + " : " + current.value + "] ");

            current = current.next;
        }
        System.out.println();

    }

}
// Object is the parent class of almost all Java classes.
// @Override is an annotation that tells the compiler:
// "I intend to override a method from the parent class.
// Please check whether I'm doing it correctly."

// What does instanceof mean?
// It checks whether an object belongs to a particular class.

// - private: Only this class can directly access the variable.
// - final: Once initialized, its value cannot be changed.
class UserKey {
    private final int id;

    UserKey(int id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof UserKey)) {
            return false;
        }

        UserKey other = (UserKey) obj;

        // This is called type casting.
        // We already checked that obj is a UserKey.
        // Now we convert its reference from the general Object type to UserKey type.

        return this.id == other.id;
    }

    // Remember, HashMap uses hashCode() to decide which bucket to search.
    // Here, we deliberately return 42 for every object.
    @Override
    public int hashCode() {
        return 42;
    }

    @Override
    public String toString() {
        return "UserKey(" + id + ")";
    }

}
// 1. HashMap calls hashCode() to find the bucket.
// 2. HashMap uses equals() to identify the matching key.

public class Main {

    public static void main(String[] args) {

        LRUcache<UserKey, String> cache = new LRUcache<>(2);

        UserKey key1 = new UserKey(1);
        UserKey key2 = new UserKey(2);
        UserKey key3 = new UserKey(3);

        // Insert two entries
        cache.put(key1, "Jayesh");
        cache.put(key2, "Rahul");

        System.out.println("Initial Cache:");
        cache.display();

        // Access key1, making it most recently used
        // Here, you create a different object, but it has the same ID.
        System.out.println("\nGet key1: " +
                cache.get(new UserKey(1)));

        System.out.println("After accessing key1:");
        cache.display();

        // Insert third entry, evicting least recently used
        cache.put(key3, "Amit");

        System.out.println("\nAfter inserting key3:");
        cache.display();

        // Check collision handling
        System.out.println("\nGet key2: " + cache.get(key2));
        System.out.println("Get key1: " + cache.get(key1));
        System.out.println("Get key3: " + cache.get(key3));

        System.out.println("\nFinal Cache:");
        cache.display();
    }
}

/*
 * 1.Generics in Java
 * Generics allow us to write classes that work with different data types.
 * 
 * Example:
 * class Box<T> {
 * 
 * T value;
 * 
 * Box(T value) {
 * this.value = value;
 * }
 * }
 * Here, T is a placeholder for a data type.
 * 
 * Creating objects:
 * Box<Integer> b1 = new Box<>(100);
 * 
 * Box<String> b2 = new Box<>("Hello");
 * 
 * 2. HashMap
 * HashMap stores data in key-value pairs.
 * HashMap<Integer, String> map = new HashMap<>();
 * 
 * map.put(1, "Java");
 * map.put(2, "Spring Boot");
 * 
 * System.out.println(map.get(1));
 * 
 * 
 * Output:
 * Java
 * 
 * 
 * Important operations:
 * Operation Meaning
 * put(key, value) Insert/update
 * get(key) Retrieve value
 * remove(key) Remove entry
 * containsKey(key) Check key
 * 
 * 
 * 
 */

/*
 * map.put(key, node);
 * When this executes, HashMap internally:
 * 1. Calls key.hashCode().
 * 2. Our hashCode() returns 42.
 * 3. HashMap uses 42 to calculate the bucket where the entry should be stored.
 * 4. It stores the key-value entry:
 * 
 * Now call get() with a NEW UserKey
 * UserKey key2 = new UserKey(101);
 * cache.get(key2);
 * Notice: key2 is a new object. It is not the same object as key1.
 * What happens inside:
 * Node<K, V> node = map.get(key);
 * HashMap performs these steps:
 * Step 1: Calls hashCode()
 * key2.hashCode(); // returns 42
 * HashMap calculates the bucket using this hash code.
 * Step 2: Finds the bucket
 * It finds the bucket where key1 was previously stored.
 * Step 3: Calls equals()
 * HashMap compares the new key with the stored key:
 * key1.equals(key2);
 * Inside equals:
 * return this.id == other.id;
 * Both IDs are 101, so it returns true.
 * Step 4: Returns the stored value
 * HashMap returns the Node associated with key1.
 * 
 * Both 101 and 102 have the same hash code 42,
 * so HashMap places them in the same bucket. This is called a hash collision.
 * 
 * 2. Now access ID 102
 * map.get(new UserKey(102));
 * HashMap performs:
 * 1. Calls hashCode() → gets 42.
 * 2. Goes to bucket 42.
 * 3. Checks the keys in that bucket using equals().
 * Comparison Result
 * Stored UserKey(101) vs new UserKey(102) false
 * Stored UserKey(102) vs new UserKey(102) true
 * 4. Finds the matching entry.
 * 5. Returns node2.
 * 
 * Conceptually:
 * HashMap — Bucket 42
 * UserKey(101) → node1
 * 
 * UserKey(102) → node2
 */