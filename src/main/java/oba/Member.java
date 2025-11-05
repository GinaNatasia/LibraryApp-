package oba;

import java.util.ArrayList;

public class Member {
    private String name;
    private int id;
    private ArrayList<Book> borrowedBooks = new ArrayList<>();

    public Member(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook(Book book){
        for (Book borrowedbook : borrowedBooks) {
            if (borrowedbook.getTitle().equalsIgnoreCase(book.getTitle())) {
                System.out.println("Lid heeft dit boek al geleend: " + book.getTitle());
                return;
            }
        }
        if (borrowedBooks.size() < 2) {
            borrowedBooks.add(book);
            book.setIsAvailable(false);
            System.out.println("Boek geleend: " + book.getTitle());
        } else {
            System.out.println("Lid heeft al 2 boeken geleend");
        }
    }

    public void returnBook(String bookTitle) {
        boolean found = false;  // variabele om te checken of het boek gevonden is
        for (int i = 0; i < borrowedBooks.size(); i++) {
            Book book = borrowedBooks.get(i);
            if (book.getTitle().equalsIgnoreCase(bookTitle)) {
                book.setIsAvailable(true);
                borrowedBooks.remove(i);
                System.out.println("Boek teruggebracht: " + bookTitle);
                found = true;
                break; // stopt de loop zodra het boek is verwijderd
            }
        }
        if (!found) {
            System.out.println("Lid heeft dit boek niet geleend: " + bookTitle);
        }
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Member{name='").append(name)
                .append("', id=").append(id)
                .append(", borrowedBooks=");

        if (borrowedBooks.isEmpty()) {
            sb.append("geen boek uitgeleend");
        } else {
            for (int i = 0; i < borrowedBooks.size(); i++) {
                sb.append(borrowedBooks.get(i).getTitle());
                if (i < borrowedBooks.size() - 1) sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

}
