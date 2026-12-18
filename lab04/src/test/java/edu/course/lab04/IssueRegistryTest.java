package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class IssueRegistryTest {

    @Test
    void testEqualKeysFindSameValue() {
        IssueRegistry registry = new IssueRegistry();
        IssueId key1 = new IssueId("PROJ", 1);
        IssueId key2 = new IssueId("PROJ", 1);

        registry.addOrReplace(key1, new ProjectTask("Fix bug"));

        ProjectTask found = registry.get(key2);
        assertNotNull(found);
        assertEquals("Fix bug", found.getDescription());
    }

    @Test
    void testReplaceValueWithEqualKey() {
        IssueRegistry registry = new IssueRegistry();
        IssueId key1 = new IssueId("PROJ", 1);
        IssueId key2 = new IssueId("PROJ", 1);

        registry.addOrReplace(key1, new ProjectTask("Old Task"));
        registry.addOrReplace(key2, new ProjectTask("New Task"));

        assertEquals(1, registry.size());
        assertEquals("New Task", registry.get(key1).getDescription());
    }

    @Test
    void testCollisionWithDifferentKeys() {
        IssueRegistry registry = new IssueRegistry();
        IssueId key1 = new IssueId("A", 1);
        IssueId key2 = new IssueId("B", 1);

        registry.addOrReplace(key1, new ProjectTask("Task A"));
        registry.addOrReplace(key2, new ProjectTask("Task B"));

        assertEquals(2, registry.size());
        assertEquals("Task A", registry.get(key1).getDescription());
        assertEquals("Task B", registry.get(key2).getDescription());
    }

    @Test
    void testEqualsWithNullAndOtherTypes() {
        IssueId key = new IssueId("PROJ", 1);

        assertFalse(key.equals(null));
        assertFalse(key.equals("PROJ-1"));
        assertFalse(key.equals(new Object()));
        assertTrue(key.equals(new IssueId("PROJ", 1)));
    }

    @Test
    void testMutableKeyProblem() {
        class MutableKey {
            String id;
            MutableKey(String id) { this.id = id; }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (o == null || getClass() != o.getClass()) return false;
                MutableKey that = (MutableKey) o;
                return id.equals(that.id);
            }

            @Override
            public int hashCode() { return id.hashCode(); }
        }

        Map<MutableKey, String> map = new HashMap<>();
        MutableKey key = new MutableKey("data");
        map.put(key, "value");

        key.id = "changed";

        assertNull(map.get(key),
                "Значение не должно находиться, так как хеш изменился!");
    }
}

class BookTest {

    @Test
    void equalBooksCanBeUsedToFindValueInHashMap() {
        Book firstBook = new Book("978-0134685991", "Effective Java");
        Book secondBook = new Book("978-0134685991", "Another title");

        Map<Book, String> books = new HashMap<>();
        books.put(firstBook, "book value");

        assertEquals("book value", books.get(secondBook));
    }

    @Test
    void booksWithDifferentIsbnAreNotEqual() {
        Book firstBook = new Book("978-0134685991", "Effective Java");
        Book secondBook = new Book("978-0134685992", "Effective Java");

        assertNotEquals(firstBook, secondBook);
    }

    @Test
    void bookIsNotEqualToNullOrObjectOfAnotherType() {
        Book book = new Book("978-0134685991", "Effective Java");
        assertFalse(book.equals(null));
        assertFalse(book.equals("not a book"));
    }
}