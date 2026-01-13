public class Main {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList();
        Book book1 = new Book("Harry Potter", "J. K. Rowling", 2000, "Magic");
        BookNode list = new BookNode(book1);
        Book book2 = new Book("The Hobbit", "J. R. R. Tolkien", 1937, "Fantasy");
        Book book3 = new Book("To Kill a Mockingbird", "Harper Lee", 1960, "Fiction");
        Book book4 = new Book("1984", "George Orwell", 1949, "Dystopian");
        Book book5 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925, "Classic");
        list.addNode(book2);
        list.addNode(book3);
        list.addNode(book4);
        list.addNode(book5);
        System.out.println(list.countNodes(list, 0));
        list.printBooks(list, 0);
    }
}