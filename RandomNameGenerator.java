import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

/*
 *Bryce Beeskow
 *CSC 420 Data Structures & Algorithms
 *Session 1 Random Name Generator
 *1/19/2026
 */
public class RandomNameGenerator {
    public static void main(String[] args){
        //Displaying name and email as the first output
        System.out.println("Submitted by Bryce Beeskow - beeskowb@csp.edu");
        System.out.println("I certify that this is my work\n");
    
        //Array Lists
        ArrayList<String> firstNames = new ArrayList<>();
        ArrayList<String> lastNames = new ArrayList<>();

        
        try{
        /*Load list of first names and last names from a file 
        and load them into a collection object*/
            
            //Load first name
            Scanner firstNameFile = new Scanner(new File("firstNames.txt"));
            while (firstNameFile.hasNextLine()){
                firstNames.add(firstNameFile.nextLine().trim());
            }
            firstNameFile.close();
            
            //Load last name
            Scanner lastNameFile = new Scanner(new File("lastNames.txt"));
            while (lastNameFile.hasNextLine()){
                lastNames.add(lastNameFile.nextLine().trim());
            }
            lastNameFile.close();
            
        
        /*Generate 20 new unigue names by randomly selecting a First Name 
        and Last Name*/
            //Create Random and set
            Random rand = new Random();
            Set<String> generatedNames = new HashSet<>();
            
            //Generate Names (Infinite Loop)
            int attempts = 0;
            while(generatedNames.size() < 20 && attempts < 1000){
                String first = firstNames.get(rand.nextInt(firstNames.size()));
                String last = lastNames.get(rand.nextInt(lastNames.size()));
                generatedNames.add(first + " " + last);
                attempts++;
            }
        
            //Display Generated Names
            System.out.println("Generated Names:");
            int count = 1;
            for (String name : generatedNames){
                System.out.println(count + ". " + name);
                count++;
            }
            System.out.println();
            
            //Sort the list of names by first name and display
            ArrayList<String> sortedFirst = new ArrayList<>(generatedNames);
            Collections.sort(sortedFirst, (a, b) -> {
                String firstA = a.split(" ")[0];
                String firstB = b.split(" ")[0];
                int cmp = firstA.compareTo(firstB);
                if (cmp != 0) return cmp;
                return a.split(" ")[1].compareTo(b.split(" ")[1]);
            });
            System.out.println("Sorted by First Name:");
            for(String name : sortedFirst) {
                System.out.println(name);
            }

            System.out.println();
            
            //sort the list of names by last name and display
            ArrayList<String> sortedLast = new ArrayList<>(generatedNames);
            Collections.sort(sortedLast, (a,b)-> {
                String lastA = a.split(" ")[1];
                String lastB = b.split(" ")[1];
                int cmp = lastA.compareTo(lastB);
                if(cmp != 0) return cmp;
                return a.split(" ")[0].compareTo(b.split(" ")[0]);
            });
            System.out.println("Sorted by Last Name:");
            for(String name : sortedLast){
                System.out.println(name);
            }
            System.out.println();
            
            //Find all instances of the new names that share a common first name
            Map<String, List<String>> common = new HashMap<>();
            for (String fullName : generatedNames){
                String[] parts = fullName.split(" ");
                String first = parts[0];
                String last = parts[1];
                common.putIfAbsent(first, new ArrayList<>());
                common.get(first).add(last);
            }
            
            System.out.println("Combine all names by First Name");
            for (String first : common.keySet()) {
                System.out.println(first);
                for (String last : common.get(first)) {
                    System.out.println("  " + last);
                }
            }
            
        } catch (FileNotFoundException e) {
        System.out.println("One or more input files not found.");

        }
    }
}
