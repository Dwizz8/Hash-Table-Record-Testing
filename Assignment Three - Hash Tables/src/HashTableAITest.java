import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * AI-generated test suite for RecordHashTable.
 * Generated using Claude (Anthropic) to improve coverage of RecordHashTable.java.
 */
class HashTableAITest {

    private RecordHashTable table;

    @BeforeEach
    void setUp() {
        table = new RecordHashTable();
    }

    // ===================== isEmpty() =====================

    // A freshly created table should always be empty.
    // This is the most fundamental state to verify before any other operations.
    @Test
    @DisplayName("isEmpty() returns true on a new table")
    void testIsEmptyOnNewTable() {
        // Arrange - fresh table from setUp()

        // Act + Assert
        assertTrue(table.isEmpty(), "A newly created table should be empty");
    }

    // After inserting a record, the table should no longer be empty.
    // Verifies isEmpty() correctly reflects state after insertion.
    @Test
    @DisplayName("isEmpty() returns false after inserting a record")
    void testIsEmptyAfterPut() {
        // Arrange
        Record r = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");

        // Act
        table.put(r);

        // Assert
        assertFalse(table.isEmpty(), "Table should not be empty after inserting a record");
    }

    // After inserting and then removing a record, the table should be empty again.
    // Verifies isEmpty() correctly reflects state after removal.
    @Test
    @DisplayName("isEmpty() returns true after inserting and removing the only record")
    void testIsEmptyAfterRemove() {
        // Arrange
        Record r = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        table.put(r);

        // Act
        table.remove(r);

        // Assert
        assertTrue(table.isEmpty(), "Table should be empty after removing the only record");
    }

    // ===================== size() =====================

    // A fresh table should have size 0.
    // Boundary test - tests the lower boundary of size.
    @Test
    @DisplayName("size() returns 0 on a new table")
    void testSizeOnNewTable() {
        // Arrange - fresh table from setUp()

        // Act + Assert
        assertEquals(0, table.size(), "A newly created table should have size 0");
    }

    // Size should correctly reflect the number of records inserted.
    // Expected case - size increments correctly with multiple insertions.
    @Test
    @DisplayName("size() returns correct count after multiple inserts")
    void testSizeAfterMultiplePuts() {
        // Arrange
        Record r1 = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        Record r2 = new Record("Pop", 1982, "Michael Jackson", "Thriller");
        Record r3 = new Record("Reggae", 1985, "Black Uhuru", "Anthem");

        // Act
        table.put(r1);
        table.put(r2);
        table.put(r3);

        // Assert
        assertEquals(3, table.size(), "Size should be 3 after inserting 3 records");
    }

    // Size should decrement correctly after a removal.
    // Verifies size() stays accurate through both insertions and removals.
    @Test
    @DisplayName("size() decrements correctly after remove")
    void testSizeAfterRemove() {
        // Arrange
        Record r1 = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        Record r2 = new Record("Pop", 1982, "Michael Jackson", "Thriller");
        table.put(r1);
        table.put(r2);

        // Act
        table.remove(r1);

        // Assert
        assertEquals(1, table.size(), "Size should be 1 after removing one of two records");
    }

    // ===================== put() =====================

    // A record should be retrievable after being inserted.
    // Most fundamental expected case for put().
    @Test
    @DisplayName("put() inserts a record that can then be retrieved")
    void testPutAndGet() {
        // Arrange
        Record r = new Record("Jazz", 1959, "Miles Davis", "Kind of Blue");

        // Act
        table.put(r);

        // Assert
        assertNotNull(table.get("Kind of Blue"), "Record should be retrievable after being inserted");
    }

    // Inserting a duplicate title should not increase the size.
    // Edge case - duplicate keys should be silently ignored.
    @Test
    @DisplayName("put() ignores duplicate titles")
    void testPutDuplicateDoesNotIncreaseSize() {
        // Arrange
        Record r1 = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        Record r2 = new Record("Pop", 1999, "Someone Else", "Rumours");

        // Act
        table.put(r1);
        table.put(r2);

        // Assert
        assertEquals(1, table.size(), "Inserting a duplicate title should not increase size");
    }

    // Inserting many records should trigger a rehash without losing data.
    // Tests put() under high load, where rehash() is triggered automatically.
    @Test
    @DisplayName("put() handles many records across rehash boundary")
    void testPutTriggersRehash() {
        // Arrange - insert 9 records to push past 80% of initial capacity 11
        Record r1 = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        Record r2 = new Record("Pop", 1982, "Michael Jackson", "Thriller");
        Record r3 = new Record("Reggae", 1985, "Black Uhuru", "Anthem");
        Record r4 = new Record("Rock", 1991, "Pearl Jam", "Ten");
        Record r5 = new Record("Pop", 1999, "Santana", "Supernatural");
        Record r6 = new Record("Jazz", 1959, "Miles Davis", "Kind of Blue");
        Record r7 = new Record("Rock", 1969, "Led Zeppelin", "Led Zeppelin I");
        Record r8 = new Record("Pop", 1985, "Madonna", "Like a Virgin");
        Record r9 = new Record("Rock", 1971, "Led Zeppelin", "Led Zeppelin IV");

        // Act
        table.put(r1); table.put(r2); table.put(r3);
        table.put(r4); table.put(r5); table.put(r6);
        table.put(r7); table.put(r8); table.put(r9);

        // Assert
        assertEquals(9, table.size(), "All 9 records should be present after rehash");
    }

    // ===================== remove() =====================

    // A record should not be found after it has been removed.
    // Most fundamental expected case for remove().
    @Test
    @DisplayName("remove() makes record no longer findable")
    void testRemoveMakesRecordUnfindable() {
        // Arrange
        Record r = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        table.put(r);

        // Act
        table.remove(r);

        // Assert
        assertFalse(table.contains(r), "Record should not be found after removal");
    }

    // Removing a record that doesn't exist should not crash or affect size.
    // Edge case - remove() should handle missing records gracefully.
    @Test
    @DisplayName("remove() on non-existent record does not affect size")
    void testRemoveNonExistentRecord() {
        // Arrange
        Record r = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        table.put(r);
        Record ghost = new Record("Pop", 1999, "Nobody", "Nowhere");

        // Act
        table.remove(ghost);

        // Assert
        assertEquals(1, table.size(), "Size should be unchanged after removing a non-existent record");
    }

    // ===================== contains() =====================

    // contains() should return true for a record that exists in the table.
    // Most fundamental expected case for contains().
    @Test
    @DisplayName("contains() returns true for an existing record")
    void testContainsExistingRecord() {
        // Arrange
        Record r = new Record("Jazz", 1959, "Miles Davis", "Kind of Blue");
        table.put(r);

        // Act + Assert
        assertTrue(table.contains(r), "contains() should return true for a record that was inserted");
    }

    // contains() should return false for a record that was never inserted.
    // Edge case - tests the false path through contains().
    @Test
    @DisplayName("contains() returns false for a non-existent record")
    void testContainsNonExistentRecord() {
        // Arrange
        Record r = new Record("Jazz", 1959, "Miles Davis", "Kind of Blue");

        // Act + Assert
        assertFalse(table.contains(r), "contains() should return false for a record never inserted");
    }

    // contains() should return false for a record that was removed.
    // Edge case - verifies contains() stays accurate after removal.
    @Test
    @DisplayName("contains() returns false after record is removed")
    void testContainsAfterRemove() {
        // Arrange
        Record r = new Record("Jazz", 1959, "Miles Davis", "Kind of Blue");
        table.put(r);
        table.remove(r);

        // Act + Assert
        assertFalse(table.contains(r), "contains() should return false after the record is removed");
    }

    // ===================== get() =====================

    // get() should return the correct record when given a valid title.
    // Most fundamental expected case for get().
    @Test
    @DisplayName("get() returns correct record for valid title")
    void testGetReturnsCorrectRecord() {
        // Arrange
        Record r = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        table.put(r);

        // Act
        Record result = table.get("Rumours");

        // Assert
        assertEquals("Rumours", result.getTitle(), "get() should return the record with the matching title");
    }

    // get() should return null when the title doesn't exist in the table.
    // Edge case - get() must handle missing records without crashing.
    @Test
    @DisplayName("get() returns null for non-existent title")
    void testGetReturnsNullForMissingTitle() {
        // Arrange - empty table

        // Act
        Record result = table.get("Nonexistent Album");

        // Assert
        assertNull(result, "get() should return null when the title is not in the table");
    }

    // ===================== hashFunction() =====================

    // The same title should always produce the same hash index.
    // Verifies hashFunction() is deterministic, which is required for correctness.
    @Test
    @DisplayName("hashFunction() is deterministic for the same title")
    void testHashFunctionIsDeterministic() {
        // Arrange
        String title = "Kind of Blue";

        // Act
        int index1 = table.hashFunction(title);
        int index2 = table.hashFunction(title);

        // Assert
        assertEquals(index1, index2, "hashFunction() should always return the same index for the same title");
    }

    // hashFunction() should always return an index within the table bounds.
    // Boundary test - index must never be negative or >= table capacity.
    @Test
    @DisplayName("hashFunction() returns index within table bounds")
    void testHashFunctionWithinBounds() {
        // Arrange
        String title = "Rumours";

        // Act
        int index = table.hashFunction(title);

        // Assert
        assertTrue(index >= 0 && index < 11, 
            "hashFunction() returned " + index + " which is out of bounds for capacity 11");
    }

    // ===================== rehash() =====================

    // All records should still be accessible after rehash is triggered.
    // Expected case - rehash should transparently resize without losing data.
    @Test
    @DisplayName("rehash() preserves all records")
    void testRehashPreservesRecords() {
        // Arrange - insert 9 records to trigger rehash at 80% of 11
        Record r1 = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        Record r2 = new Record("Pop", 1982, "Michael Jackson", "Thriller");
        Record r3 = new Record("Reggae", 1985, "Black Uhuru", "Anthem");
        Record r4 = new Record("Rock", 1991, "Pearl Jam", "Ten");
        Record r5 = new Record("Pop", 1999, "Santana", "Supernatural");
        Record r6 = new Record("Jazz", 1959, "Miles Davis", "Kind of Blue");
        Record r7 = new Record("Rock", 1969, "Led Zeppelin", "Led Zeppelin I");
        Record r8 = new Record("Pop", 1985, "Madonna", "Like a Virgin");
        Record r9 = new Record("Rock", 1971, "Led Zeppelin", "Led Zeppelin IV");

        // Act
        table.put(r1); table.put(r2); table.put(r3);
        table.put(r4); table.put(r5); table.put(r6);
        table.put(r7); table.put(r8); table.put(r9);

        // Assert - spot check first and last records
        assertTrue(table.contains(r1), "First record should still exist after rehash");
        assertTrue(table.contains(r9), "Last record should still exist after rehash");
    }

    // Size should remain accurate after rehash is triggered.
    // Verifies rehash() doesn't accidentally duplicate or drop records.
    @Test
    @DisplayName("rehash() maintains correct size")
    void testRehashMaintainsSize() {
        // Arrange
        for(int i = 0; i < 9; i++) {
            table.put(new Record("Rock", 2000 + i, "Artist" + i, "Album Title " + i));
        }

        // Act - size should be accurate after rehash has triggered
        int actualSize = table.size();

        // Assert
        assertEquals(9, actualSize, "Size should be 9 after inserting 9 unique records through a rehash");
    }
}