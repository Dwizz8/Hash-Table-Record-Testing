public class RecordHashTable {
    
    private int hashTableSize;
    private Record[] table;
    private final int capacity = 11;
    
    /*Constructor, declares the initial size of the Hash Table */
    public RecordHashTable() {
        table = new Record[capacity];
        hashTableSize = 0;
    }

    /*Hash function for the hash table */
    /*Notice that i used a string as a paramater, I COULD have overloaded this 
    and made another exact replica of this method but with a string instead, but this does
    the exact same thing, plus the string usage would just be for the get(String t) implimentation,
    which isn't worth it. Thus why i changed the whole function to take a string paramter rather than a
    Record. */
    public int hashFunction(String r) {

        //splits the record title into individual characters to be ASCII converted
        char[] cr = r.toCharArray();
        int titleLength = r.length();

        //Keeps track of the number to return
        int sum = 0;

        //Adds all the numbers together of the ascii characters
        for(int i = 0; i < titleLength - 1; i += 2) {
            sum += (cr[i] << 8) + cr[i + 1];
        }

        if(titleLength % 2 != 0) {
            sum += cr[titleLength - 1];
        }

        //returns it as a modulo of the hashlength
        return Math.abs(sum) % table.length;
    }

    /*Inserts a record into the hash table */
    public void put(Record r) {
        //if the hash table is more than or equal to 80% full, it will rehash it.
        if((double) hashTableSize / table.length >= 0.8) {
            rehash();
        }

        int index = hashFunction(r.getTitle());

        //Avoids collisions using linear probing
        while(table[index] != null) {
            //ensures that if a duplicate is found, the record isn't added
            if(r.getTitle().equals(table[index].getTitle()))
                return;

            index = (index + 1) % table.length; // wraps around
        }

        //inserts the record at the index point given by the hash function
        table[index] = r;

        hashTableSize++;
    }

    /*Rehashes the table (array) */
    public void rehash() {
        //Doubles the size, creates a new Array
        Record[] oldTable = table;
        table = new Record[oldTable.length * 2];

        //Resets the amount of things inside the hash table
        hashTableSize = 0;

        //Puts all the old stuff into the new array
        for (Record oldTable1 : oldTable) {
            if (oldTable1 != null) {
                put(oldTable1);
            }
        }
    }

    /*Removes a key value pair from the table */
    public void remove(Record r) {
        int index = hashFunction(r.getTitle());
        int startIndex = index;

        while(table[index] != null) {
            if(r.getTitle().equals(table[index].getTitle())) {
                table[index] = null;  // found it, remove it
                hashTableSize--;
                return;
            }

            index = (index + 1) % table.length;

            //Make sure the code doesn't run forever.
            if(index == startIndex) {
                return;
            }
        }
    }

    /*Checks to see if the hash table contains the record searching for */
    public Boolean contains(Record r) {
        int index = hashFunction(r.getTitle());
        int startIndex = index;

        while(table[index] != null) {
            if(r.getTitle().equals(table[index].getTitle())) {
                return true;
            }

            index = (index + 1) % table.length;

            //Make sure the code doesn't run forever.
            if(index == startIndex) {
                return false;
            }
        }

        return false;
    }

    public Record get(String t) {
        int index = hashFunction(t);
        int startIndex = index;

        while(table[index] != null) {
            if(t.equals(table[index].getTitle())) {
                return table[index];
            }

            index = (index + 1) % table.length;

            //Make sure the code doesn't run forever.
            if(index == startIndex) {
                return null;
            }
        }

        //If it doesn't find the record, returns null
        return null;
    }

    /*Checks if the table is empty */
    public Boolean isEmpty() {
        return hashTableSize == 0;
    }

    /*Returns how many items are in  the hash table */
    public int size() {
        return hashTableSize;
    }

    /*Prints all the current items in the hash table to the terminal */
    public void dump() {
        for(int i = 0; i < table.length; i++) {
            if(table[i] != null) {
                System.out.println(i + ":   " + table[i].getTitle() + "  |  " + table[i].toString());
            }
            else {
                System.out.println(i + ":   Null");
            }
        } 
    }
}

