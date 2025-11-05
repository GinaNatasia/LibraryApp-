package oba;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    public ArrayList<Book> getBooks() {
        return books;
    }

    public ArrayList<Member> getMembers() {
        return members;
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Boek toegevoegd: " + book.getTitle());
    }

    public void removeBook(Book book) {
        if (books.contains(book)) {
            books.remove(book);
            System.out.println("Boek verwijderd: " + book.getTitle());
        } else {
            System.out.println("Boek niet gevonden in de bibliotheek.");
        }
    }

    public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("Geen boeken in de bibliotheek.");
        } else {
            System.out.println("Boeken in de bibliotheek:");
            for (Book b : books) {
                System.out.println(b); // roept automatisch Book.toString() aan
            }
        }
    }

    public void addMember(Member member) {
        members.add(member);
        System.out.println("Member toegevoegd: " + member.getName());
    }

    public void listMembers() {
        System.out.println("Alle members: ");
        for (Member m: members) {
            System.out.println(m); // roept automatisch Member.toString() aan
        }
    }

    // helper methode
    private Member findMemberById(int memberId) {
        for (Member m : members) {
            if (m.getId() == memberId) {
                return m; // lid gevonden
            }
        }
        return null; // lid niet gevonden
    }


    public void returnBook(int memberId, String bookTitle) {
        // Lid zoeken
        Member member = findMemberById(memberId);
        if (member == null) {
            System.out.println("Geen lid gevonden met id: " + memberId);
            return;
        }

        // Controleren of lid een boek heeft
        for (Book book : member.getBorrowedBooks()) {
            if (book.getTitle().equalsIgnoreCase(bookTitle)) {
                // Terugbrengen uitvoeren
                member.returnBook(bookTitle);
                System.out.println("Boek '" + book.getTitle() + "' is teruggebracht door " + member.getName());
                return;
            }
        }
        System.out.println("Lid heeft geen boek om terug te brengen: " + member.getName());
    }

    // helper methode
    private Book findBookByTitle(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b; // Boek gevonden
            }
        }
        return null; // Boek niet gevonden
    }

    public void lendBook(int memberId, String bookTitle) {
        // Lid zoeken
        Member member = findMemberById(memberId);
        if (member == null) {
            System.out.println("Geen lid gevonden met id: " + memberId);
            return;
        }

        // Boek zoeken
        Book book = findBookByTitle(bookTitle);
        if (book == null) {
            System.out.println("Boek niet gevonden: " + bookTitle);
            return;
        }

        // Controleren beschikbaarheid en lid-status
        if (!book.getIsAvailable()) {
            System.out.println("Boek is al uitgeleend: " + bookTitle);
            return;
        }

        if (member.getBorrowedBooks().size() >= 2) {
            System.out.println("Lid heeft het maximale aantal boeken geleend: " + member.getName());
            return;
        }

        // Lenen uitvoeren
        member.borrowBook(book);
        System.out.println("Boek '" + bookTitle + "' wordt uitgeleend aan " + member.getName());
    }
}
