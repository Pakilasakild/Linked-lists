public class BookNode {
    private Book item;
    private BookNode next;

    public BookNode() {
    }

    public BookNode(Book newItem) {
        item = newItem;
        next = null;
    }

    public BookNode head = null;
    public BookNode tail = null;

    public void addNode(Book data) {
        // Create a new node
        BookNode newNode = new BookNode(data);

        // Checks if the list is empty
        if (head == null) {
            // If list is empty the new node becomes the head and the tail
            head = newNode;
            tail = newNode;
        } else {
            // newNode will be added after the tail
            tail.next = newNode;
        }
    }
    public void removeNode(Book data){
        BookNode delNode = new BookNode(data);
        BookNode node = head;
        while (node.next != delNode){
            node = node.next;
        }
        node.next = delNode.next;
    }

    public int countNodes(BookNode node, int n) {
        if (node == null) {
            return n;
        }
        n++;
        return countNodes(node.getNext(), n);
    }

    public void printBooks(BookNode node, int n) {
        if (n >= countNodes(node, 0)){
            return;
        }
        System.out.println(node);
        n++;
        printBooks(node.getNext(), n);
    }

    public BookNode getNext() {
        return next;
    }

    @Override
    public String toString() {
        return item.toString();
    }
}
