class Library {
    class Member {
        String name; int id;
        Member(String name, int id) { this.name = name; this.id = id; }
        void display() { System.out.println("Member: " + name + ", ID: " + id); }
    }
}

public class LibraryDemo {
    public static void main(String[] args) {
        Library lib = new Library();
        Library.Member m1 = lib.new Member("Amit", 101);
        m1.display();
    }
}
