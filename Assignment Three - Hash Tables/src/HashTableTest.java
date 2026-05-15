import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.beans.Transient;

class HashTableTest {

    RecordHashTable table = new RecordHashTable();

    /*Is empty case testing */

    //Expected case test for when a hash table is completely empty
    @Test
    @DisplayName("IsEmpty returns true when table is empty")
    void testIsEmptyTrue() {
        assertTrue(table.isEmpty());
    }

    //Expected case test for when a hash table is not empty
    @Test
    @DisplayName("isEmpty returns false when table isn't empty")
    void testIsEmptyFalse() {
        Record r = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        table.put(r);
        assertFalse(table.isEmpty());
    }

    /*Size case testing */

    //expected case test for a table with three element 
    @Test
    @DisplayName("Size increases when records are added")
    void testSizeAfterPut() {
        Record r = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        Record s = new Record("Pop", 1982, "Michael Jackson", "Thriller");
        Record t = new Record("Reggae", 1985, "Black Uhuru", "Anthem");

        table.put(r);
        table.put(s);
        table.put(t);

        assertEquals(3, table.size());
    }

    //expected case test for a table with 0 elements
    @Test
    @DisplayName("Size returns 0 when there are no records")
    void testSizeWhenEmpty() {
        assertEquals(0, table.size());
    }


    /*Remove case testing */

    //Another expected case test, this time for remove
    @Test
    @DisplayName("Size decreases when records are deleted, dependant on size")
    void testSizeAfterDelete() {
        Record r = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        Record s = new Record("Ska", 1992, "Sublime", "40oz to Freedom");

        table.put(r); table.put(s);
        table.remove(s);

        assertEquals(1, table.size());
    }

    //Checks to make sure the hash table returns false after an item has been removed
    @Test
    @DisplayName("Table no longer contains record after removal, dependant on contains")
    void testContainsAfterDelete() {
        Record r = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        Record s = new Record("Ska", 1992, "Sublime", "40oz to Freedom");

        table.put(r); table.put(s);
        table.remove(s);

        assertFalse(table.contains(s));
    }

    /*Contains case testing */
    /*Put case testing */

    //Duplicate testing for put
    @Test
    @DisplayName("Ensures the table handles adding duplicates correctly, dependant on size")
    void testDuplicatePut() {
        Record r = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        Record s = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");

        table.put(r); table.put(s);

        assertEquals(1, table.size());
    }

    //An expected case test for contains, and put, depending on which method your leaning on
    @Test
    @DisplayName("True when table contains record, dependant on either put or contains")
    void testContainsAfterPut() {
        Record r = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");

        table.put(r);

        assertTrue(table.contains(r));
    }

    //An unexpected case test for contains
    @Test
    @DisplayName("False when table does not contain record")
    void testContainsWithoutPut() {
        Record r = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        Record s = new Record("Ska", 1992, "Sublime", "40oz to Freedom");

        table.put(r);

        assertFalse(table.contains(s));
    }

    /*Rehash case testing */

    //Testing to see if records are still accessible after a rehash
    @Test
    @DisplayName("Records still available after rehash, dependant on contains")
    void testRehashContains() { 
        Record r1 = new Record("Pop", 1982, "Michael Jackson", "Thriller");
        Record r2 = new Record("Reggae", 1985, "Black Uhuru", "Anthem");
        Record r3 = new Record("Rock", 1991, "Pearl Jam", "Ten");
        Record r4 = new Record("Reggae", 1974, "Bob Marley and the Wailers", "Burnin");
        Record r5 = new Record("Soul", 1972, "Curtis Mayfield", "Super Fly");
        Record r6 = new Record("Jazz", 2015, "Kamakshi Khanna", "Home");
        Record r7 = new Record("R&B", 2001, "Alicia Keys", "Songs in A Minor");
        Record r8 = new Record("Blues", 2001, "Buddy Guy", "Sweet Tea");
        Record r9 = new Record("Blues", 1965, "BB King", "Live at the Regal");

        //inserting 9 records triggers rehash at 80% of 11
        table.put(r1); table.put(r2); table.put(r3);
        table.put(r4); table.put(r5); table.put(r6);
        table.put(r7); table.put(r8); table.put(r9);

        assertTrue(table.contains(r9));
    }

    //Testing to see if records are still accessible after a rehash
    @Test
    @DisplayName("Records still available after rehash, dependant on size")
    void testRehashSize() {
        Record r1 = new Record("Pop", 1982, "Michael Jackson", "Thriller");
        Record r2 = new Record("Reggae", 1985, "Black Uhuru", "Anthem");
        Record r3 = new Record("Rock", 1991, "Pearl Jam", "Ten");
        Record r4 = new Record("Reggae", 1974, "Bob Marley and the Wailers", "Burnin");
        Record r5 = new Record("Soul", 1972, "Curtis Mayfield", "Super Fly");
        Record r6 = new Record("Jazz", 2015, "Kamakshi Khanna", "Home");
        Record r7 = new Record("R&B", 2001, "Alicia Keys", "Songs in A Minor");
        Record r8 = new Record("Blues", 2001, "Buddy Guy", "Sweet Tea");
        Record r9 = new Record("Blues", 1965, "BB King", "Live at the Regal");

        //Act, inserting 9 records triggers rehash at 80% of 11
        table.put(r1); table.put(r2); table.put(r3);
        table.put(r4); table.put(r5); table.put(r6);
        table.put(r7); table.put(r8); table.put(r9);

        assertEquals(9, table.size());
    }


    /*Get case testing */

    //Testing to see if it gets the correct record
    @Test
    @DisplayName("Gets the correct record")
    void testGet() {
        Record r = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");

        table.put(r);
        Record result = table.get("Rumours");

        assertEquals("Rumours", result.getTitle());
    }

    @Test
    @DisplayName("Returns null on a non-exsiting record")
    void testGetNull() {   
        assertNull(table.get("Rumours"));
    }    

    /*Hash Function case testing */

    //Same index same title
    @Test
    @DisplayName("Check to see if same title returns same index")
    void testHashFunction() {
        Record r1 = new Record("Rock", 1977, "Fleetwood Mac", "Rumours");
        Record r2 = new Record("Pop", 1982, "Michael Jackson", "Rumours");

        int s1 = table.hashFunction(r1.getTitle());
        int s2 = table.hashFunction(r2.getTitle());

        assertEquals(s1, s2);
    }

    //Index is always within range of table
    @Test
    @DisplayName("Check to see if index is within range of table no matter what")
    void testHashFunctionIndexSize() {
        Record r1 = new Record("Rock", 1977, "Fleetwood Mac", "Supercalifragilisticexpialidocious");

        int index = table.hashFunction(r1.getTitle());

        assertTrue(index >= 0 && index < 11);

    }
}