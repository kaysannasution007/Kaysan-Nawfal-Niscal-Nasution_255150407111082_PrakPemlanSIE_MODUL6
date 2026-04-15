public class DoubleLinkedList {
Node head, tail;
int size = 0;
void init() { head = null; }
boolean isEmpty() { return size == 0; }
int size() { return size; }
void addFirst(Node data) {
if (isEmpty()) {
head = data;
tail = data;
} else {
data.next = head;
head.prev = data;
head = data;
}
size++;
}
void addLast(Node data) {
if (isEmpty()) {
head = data;
tail = data;
} else {
tail.next = data;
data.prev = tail;
tail = data;
}
size++;
}
void print() {
Node current = head;
while (current != null) {
System.out.println(current.data);
current = current.next;
}
}
void printReverse() {
    Node current = tail;
    while (current != null) {
        System.out.println(current.data);
        current = current.prev;
    }
}
Node find(Object data) {
    Node current = head;
    while (current != null) {
        if (current.data.equals(data)) {
            return current;
        }
        current = current.next;
    }
    return null;
}
Node get(int index) {
    Node current = head;
    int i = 0;
    while (current != null) {
        if (i == index) return current;
        current = current.next;
        i++;
    }
    return null;
}
void removeAt(int index) {
    Node current = get(index);
    if (current == null) return;

    if (current.prev != null)
        current.prev.next = current.next;
    else
        head = current.next;

    if (current.next != null)
        current.next.prev = current.prev;
    else
        tail = current.prev;

    size--;
}
void remove(Object data) {
    Node current = find(data);
    if (current == null) return;

    if (current.prev != null)
        current.prev.next = current.next;
    else
        head = current.next;

    if (current.next != null)
        current.next.prev = current.prev;
    else
        tail = current.prev;

    size--;
}
void addAt(int index, Node data) {
    if (index == 0) {
        addFirst(data);
        return;
    }

    Node current = get(index);
    if (current == null) return;

    Node prevNode = current.prev;

    prevNode.next = data;
    data.prev = prevNode;

    data.next = current;
    current.prev = data;

    size++;
}
void addAfter(Object key, Node data) {
    Node current = find(key);
    if (current == null) return;

    data.next = current.next;
    data.prev = current;

    if (current.next != null)
        current.next.prev = data;
    else
        tail = data;

    current.next = data;

    size++;
}
void addBefore(Object key, Node data) {
    Node current = find(key);
    if (current == null) return;

    data.next = current;
    data.prev = current.prev;

    if (current.prev != null)
        current.prev.next = data;
    else
        head = data;

    current.prev = data;

    size++;
}
public static void main (String[]args) {
    DoubleLinkedList list = new DoubleLinkedList();
    
    Node nodeA = new Node("A");
    Node nodeB = new Node("B");
    Node nodeC = new Node("C");


    list.addLast(nodeA);
    System.out.println("Head:   " + list.head.data);
    System.out.println("Tail:   " + list.tail.data);

    list.addLast(nodeB);
    System.out.println("Head:   " + list.head.data);
    System.out.println("Tail:   " + list.tail.data);

    list.addLast(nodeC);
    System.out.println("Head:   " + list.head.data);
    System.out.println("Tail:   " + list.tail.data);

    list.print();

    System.out.println("Next of B: " + nodeB.next.data);
    System.out.println("Prev of B: " + nodeB.prev.data);

    System.out.println("Reverse:");
    list.printReverse();

    System.out.println("Cari B: " + list.find("B").data);

    System.out.println("Index 1: " + list.get(1).data);

    list.removeAt(1);
    list.print();

    list.remove("B");
    list.print();

    list.addAt(1, new Node("X"));
    list.print();

    list.addAfter("A", new Node("Y"));
    list.print();

    list.addBefore("C", new Node("Z"));
    list.print();
}
}