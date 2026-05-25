// LibraryTest.java
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {

    @Test
    void testBookCreation() {

        Book book =
                new Book(
                        1,
                        "Java Basics",
                        "Jamal",
                        false
                );

        assertEquals(
                "Java Basics",
                book.getTitle()
        );
    }

    @Test
    void testBorrowBook() {

        Book book =
                new Book(
                        2,
                        "OOP Mastery",
                        "John",
                        false
                );

        book.borrowItem();

        assertTrue(book.isBorrowed());
    }

    @Test
    void testBorrowAlreadyBorrowedBook() {

        Book book =
                new Book(
                        3,
                        "Spring Boot",
                        "Mike",
                        true
                );

        assertThrows(
                ItemAlreadyBorrowedException.class,
                book::borrowItem
        );
    }
}