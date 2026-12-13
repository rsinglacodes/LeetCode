class LRUCache {

    public class Node{
        Node prev;
        Node next;
        int key;
        int value;

        Node(int k,int v){
            this.key=k;
            this.value = v;
        }
    }

    HashMap<Integer,Node> map ;
    Node head ,tail;
    int capacity;

    public LRUCache(int capacity) {
        this.capacity=capacity;
        map = new HashMap<>();

        head = new Node(-1,-1);
        tail = new Node(-1,-1);

        head.next = tail;
        tail.prev= head;
    }
    public void remove(Node n){
        n.prev.next=n.next;
        n.next.prev = n.prev;
    }
    
    public void insert(Node n){
        Node old = head.next;

        head.next = n;
        old.prev = n;

        n.prev= head;
        n.next = old;
        

    }

    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }

        Node temp = map.get(key);
        remove(temp);
        insert(temp);
        return temp.value;
    }
    
    public void put(int key, int value) {

        if(map.containsKey(key)){
            Node old = map.get(key);
            remove(old);
        }

        Node temp = new Node(key,value);
        map.put(key,temp);
        insert(temp);

        if(map.size()>capacity){
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
        }   
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */