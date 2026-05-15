import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/**
 * A class that acts as the entry point into the program and takes in user input so they can look at the data loaded in the program.
 *
 */
public class RecordLookup {
    /**
     * Entry point of the program allowing the user to interact with the bst.
     * @param args Cmd inputs on program execution.
     */
    public static void main(String[] args) {
        boolean running = true;
        String link = "records.csv";
        RecordHashTable hash = readFile(link);
        Scanner scanner = new Scanner(System.in);
        while(running){ 
            try {
                System.out.println("What would you like to do?");
                int choice = getInt(scanner);
                scanner.nextLine();
                switch (choice){
                    case 1 -> {
                        System.out.println(hash.size());
                    }
                    case 2 -> {
                        hash.dump();
                    }
                    case 3 -> {
                        System.out.println("What record would you like to search for?");
                        System.out.print("Title: ");

                        String title = scanner.nextLine();
                        hash.get(title).toString();
                    }
                    case 4 -> {
                        System.out.println("What is the record you want to add?");
                        
                        //Asks the user to input the info about the record
                        System.out.print("Genre: ");
                        String genre = scanner.nextLine();
                        System.out.print("Year: ");
                        int year = scanner.nextInt();
                        System.out.print("Artist: ");
                        String artist = scanner.nextLine();
                        System.out.print("Title: ");
                        String title = scanner.nextLine();

                        hash.put(new Record(genre, year, artist, title));
                        System.out.println("Record successfully added!");
                    }
                    case 5 -> {
                        System.out.println("What is the record you want to remove?");
                        System.out.print("Title: ");

                        String title = scanner.nextLine();
                        Record r = hash.get(title);

                        if(r != null) {
                            hash.remove(r);
                            System.out.println("Record successfully removed!");
                        }
                        else {
                            System.out.println("This record is not in the system!");
                        }
                    }
                    case 6 -> {
                    }
                    case 7 -> {
                    }
                    case 8 -> {
                        running = false;
                    }
                    default -> System.out.println("Input given was out of range.");
                }
                System.out.println();
            }
            catch (Exception e) {
                System.out.println("Invalid input was found, please give a valid integer input.");
            }
        }
    }

    private static int getInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next(); // Clear invalid input
        }
        return scanner.nextInt();
    }

    /**
     * This method reads a csv file and gets the Record data out of it and adds it to the bst.
     * @param filepath the filepath for the file that needs to be read.
     * @return the filled bst based on the info given in the file.
     */
    public static RecordHashTable readFile(String filepath) {
        RecordHashTable hashTable = new RecordHashTable();
        try {
            try (BufferedReader br = new BufferedReader(new FileReader(filepath))) {
                String line;
                String[] split;
                //We skip the first line of the file as it is the header for each column.
                br.readLine();
                while((line = br.readLine()) != null) {
                    //Genre, Year, Artist, Title (order of the info in file)
                    split = line.split(",");
                    hashTable.put(new Record(split[0], Integer.parseInt(split[1]), split[2], split[3]));
                }
            }
        } catch(IOException | NumberFormatException ex) {
            System.out.println("File not found! \nPlease place Record.csv in the same directory as the program. \nOtherwise the bst will be empty!\n");
        }
        return hashTable;
    }
}
