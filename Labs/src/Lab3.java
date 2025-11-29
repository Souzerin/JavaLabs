
class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}



class SinglyLinkedList {
    private Node head;
    private int size;

    public SinglyLinkedList() {
        head = null;
        size = 0;
    }

    
    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        size++;
    }

    
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    
    public void removeFirst() {
        if (head == null) return;
        head = head.next;
        size--;
    }

    
    public void removeLast() {
        if (head == null) return;
        if (head.next == null) {
            head = null;
        } else {
            Node current = head;
            while (current.next.next != null) {
                current = current.next;
            }
            current.next = null;
        }
        size--;
    }

    
    public void remove(int data) {
        if (head == null) return;

        if (head.data == data) {
            head = head.next;
            size--;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.data != data) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
            size--;
        }
    }

    
    public boolean contains(int data) {
        Node current = head;
        while (current != null) {
            if (current.data == data) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    
    public int size() {
        return size;
    }

    
    public boolean isEmpty() {
        return head == null;
    }

    
    public void display() {
        Node current = head;
        System.out.print("Список: ");
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    
    public void clear() {
        head = null;
        size = 0;
    }
}



class DoublyNode {
    int data;
    DoublyNode prev;
    DoublyNode next;

    public DoublyNode(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

class DoublyLinkedList {
    private DoublyNode head;
    private DoublyNode tail;
    private int size;

    public DoublyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    
    public void addFirst(int data) {
        DoublyNode newNode = new DoublyNode(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    public void addLast(int data) {
        DoublyNode newNode = new DoublyNode(data);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    public void removeFirst() {
        if (head == null) return;
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        size--;
    }

    public void removeLast() {
        if (tail == null) return;
        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
    }

    public void remove(int data) {
        DoublyNode current = head;
        while (current != null) {
            if (current.data == data) {
                if (current == head) {
                    removeFirst();
                } else if (current == tail) {
                    removeLast();
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                    size--;
                }
                return;
            }
            current = current.next;
        }
    }

    public boolean contains(int data) {
        DoublyNode current = head;
        while (current != null) {
            if (current.data == data) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void display() {
        DoublyNode current = head;
        System.out.print("Двусвязный список: ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void clear() {
        head = tail = null;
        size = 0;
    }

    

    
    public void add(int index, int data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }

        if (index == 0) {
            addFirst(data);
        } else if (index == size) {
            addLast(data);
        } else {
            DoublyNode newNode = new DoublyNode(data);
            DoublyNode current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }

            newNode.prev = current.prev;
            newNode.next = current;
            current.prev.next = newNode;
            current.prev = newNode;
            size++;
        }
    }

    
    public void removeind(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }

        if (index == 0) {
            removeFirst();
        } else if (index == size - 1) {
            removeLast();
        } else {
            DoublyNode current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }

            current.prev.next = current.next;
            current.next.prev = current.prev;
            size--;
        }
    }

    
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }

        DoublyNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    
    public void displayReverse() {
        DoublyNode current = tail;
        System.out.print("Обратный список: ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.prev;
        }
        System.out.println("null");
    }

    
    public int getFirst() {
        if (head == null) {
            throw new IllegalStateException("Список пуст");
        }
        return head.data;
    }

    
    public int getLast() {
        if (tail == null) {
            throw new IllegalStateException("Список пуст");
        }
        return tail.data;
    }
}



class CircularLinkedList {
    private Node last; 
    private int size;

    public CircularLinkedList() {
        last = null;
        size = 0;
    }

    
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (last == null) {
            last = newNode;
            last.next = last; 
        } else {
            newNode.next = last.next;
            last.next = newNode;
        }
        size++;
    }

    public void addLast(int data) {
        addFirst(data);
        last = last.next; 
    }

    public void removeFirst() {
        if (last == null) return;

        if (last.next == last) { 
            last = null;
        } else {
            last.next = last.next.next;
        }
        size--;
    }

    public void removeLast() {
        if (last == null) return;

        if (last.next == last) { 
            last = null;
        } else {
            Node current = last.next;
            while (current.next != last) {
                current = current.next;
            }
            current.next = last.next;
            last = current;
        }
        size--;
    }

    public void remove(int data) {
        if (last == null) return;

        Node current = last.next;
        Node prev = last;

        do {
            if (current.data == data) {
                if (current == last.next && current == last) { 
                    last = null;
                } else {
                    prev.next = current.next;
                    if (current == last) { 
                        last = prev;
                    }
                }
                size--;
                return;
            }
            prev = current;
            current = current.next;
        } while (current != last.next);
    }

    public boolean contains(int data) {
        return find(data) != null;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return last == null;
    }

    public void display() {
        if (last == null) {
            System.out.println("Циклический список: пуст");
            return;
        }

        Node current = last.next;
        System.out.print("Циклический список: ");
        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != last.next);
        System.out.println("(начало)");
    }

    public void clear() {
        last = null;
        size = 0;
    }

    

    
    public void rotate() {
        if (last != null) {
            last = last.next;
        }
    }

    
    public boolean findCycle() {
        return last != null; 
    }

    
    private Node find(int data) {
        if (last == null) return null;

        Node current = last.next;
        do {
            if (current.data == data) {
                return current;
            }
            current = current.next;
        } while (current != last.next);

        return null;
    }

    
    public CircularLinkedList[] splitIntoTwo() {
        CircularLinkedList[] result = new CircularLinkedList[2];
        result[0] = new CircularLinkedList();
        result[1] = new CircularLinkedList();

        if (last == null) return result;

        Node slow = last.next;
        Node fast = last.next;

        
        while (fast.next != last.next && fast.next.next != last.next) {
            slow = slow.next;
            fast = fast.next.next;
        }

        
        Node firstHead = last.next;
        Node firstLast = slow;

        
        Node secondHead = slow.next;
        Node secondLast = last;

        
        firstLast.next = firstHead;
        result[0].last = firstLast;
        result[0].size = (size + 1) / 2;

        
        secondLast.next = secondHead;
        result[1].last = secondLast;
        result[1].size = size / 2;

        return result;
    }
}

