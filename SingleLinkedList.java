public class SingleLinkedList {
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
tail = data;
}
size++;
}
void print() {
    Node temp = head;
    while (temp != null) {
        System.out.print(temp.data + " -> ");
        temp = temp.next;
    }
    System.out.println("null");
}
Node find(Object data) {
    Node temp = head;
    while (temp != null) {
        if (temp.data.equals(data)) {
            return temp;
        }
        temp = temp.next;
    }
    return null;
}
Node get(int index) {
    if (index < 0 || index >= size) return null;

    Node temp = head;
    for (int i = 0; i < index; i++) {
        temp = temp.next;
    }
    return temp;
}
void removeAt(int index) {
    if (index < 0 || index >= size) return;

    if (index == 0) {
        head = head.next;
    } else {
        Node prev = get(index - 1);
        prev.next = prev.next.next;

        if (index == size - 1) {
            tail = prev;
        }
    }
    size--;
}
void remove(Object data) {
    if (isEmpty()) return;

    if (head.data.equals(data)) {
        head = head.next;
        size--;
        return;
    }

    Node temp = head;
    while (temp.next != null) {
        if (temp.next.data.equals(data)) {
            temp.next = temp.next.next;
            size--;
            return;
        }
        temp = temp.next;
    }
}
void addAt(int index, Node data) {
    if (index < 0 || index > size) return;

    if (index == 0) {
        addFirst(data);
    } else if (index == size) {
        addLast(data);
    } else {
        Node prev = get(index - 1);
        data.next = prev.next;
        prev.next = data;
        size++;
    }
}
void addAfter(Object key, Node data) {
    Node temp = find(key);
    if (temp != null) {
        data.next = temp.next;
        temp.next = data;

        if (temp == tail) {
            tail = data;
        }
        size++;
    }
}
void addBefore(Object key, Node data) {
    if (head == null) return;

    if (head.data.equals(key)) {
        addFirst(data);
        return;
    }

    Node temp = head;
    while (temp.next != null) {
        if (temp.next.data.equals(key)) {
            data.next = temp.next;
            temp.next = data;
            size++;
            return;
        }
        temp = temp.next;
    }
}
public static void main (String[]args) {
    SingleLinkedList list = new SingleLinkedList();
    
    System.out.println("Head:   " + list.head);
    System.out.println("Tail:   " + list.tail);

    list.addFirst(new Node("A"));
    System.out.println("Head:   " + list.head.data);
    System.out.println("Tail:   " + list.tail.data);

    list.addFirst(new Node("B"));
    System.out.println("Head:   " + list.head.data);
    System.out.println("Tail:   " + list.tail.data);

    list.addLast(new Node("C"));
    System.out.println("Head:   " + list.head.data);
    System.out.println("Tail:   " + list.tail.data);

    System.out.println("Cari B: " + list.find("B").data);
    
    Node hasil = list.get(1);
    if (hasil != null) {
    System.out.println("Index 1: " + hasil.data);
}
list.removeAt(1);
list.print();

list.remove("B");
list.print();

list.addAt(1, new Node("X"));
list.print();

list.addAfter("C", new Node("Y"));
list.print();

list.addBefore("Y", new Node("Z"));
list.print();
}
}  