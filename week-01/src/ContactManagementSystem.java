import java.util.*;
import java.util.regex.Pattern;


class Contact {
    // Private fields for encapsulation
    private String name;
    private String phone;
    private String email;
    
    
    public Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }
    
    
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    
    
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
    

    @Override
    public String toString() {
        return String.format("%-15s | %-15s | %-25s", name, phone, email);
    }
    
 
    public boolean containsKeyword(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return name.toLowerCase().contains(lowerKeyword) ||
               phone.toLowerCase().contains(lowerKeyword) ||
               email.toLowerCase().contains(lowerKeyword);
    }
    

    public boolean isDuplicateOf(Contact other) {
        return this.name.equalsIgnoreCase(other.name) ||
               this.phone.equals(other.phone) ||
               this.email.equalsIgnoreCase(other.email);
    }
}


public class ContactManagementSystem {
    
    private static ArrayList<Contact> contacts = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    
   
    private static final Pattern PHONE_PATTERN = 
        Pattern.compile("^[+]?[0-9]{10,15}$");
    
    public static void main(String[] args) {
        System.out.println("=== Simple Contact Management System (CRUD) ===");
        
        
        
        initializeSampleData();
        
        while (true) {
            try {
                displayMainMenu();
                int choice = scanner.nextInt();
                scanner.nextLine(); 
                
                switch (choice) {
                    case 1: createContact(); break;        
                    case 2: readAllContacts(); break;     
                    case 3: readContactById(); break;     
                    case 4: updateContact(); break;       
                    case 5: deleteContact(); break;     
                    case 6: searchContacts(); break;
                    case 7: findDuplicates(); break;       
                    case 8: sortContacts(); break;  
                    case 9: displayStatistics(); break;    
                    case 0: 
                        System.out.println("Thank you for using Contact Management System!");
                        return;
                    default:
                        System.out.println("Invalid choice! Please select 0-9.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine(); // Clear invalid input
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }
    
    // ==================== MENU DISPLAY ====================
    private static void displayMainMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                CONTACT MANAGEMENT MENU");
        System.out.println("=".repeat(60));
        System.out.println("1.  Create New Contact");
        System.out.println("2.  View All Contacts");
        System.out.println("3.  View Contact by ID");
        System.out.println("4.  Update Contact");
        System.out.println("5.  Delete Contact");
        System.out.println("6.  Search Contacts");
        System.out.println("7.  Find Duplicate Contacts");
        System.out.println("8.  Sort Contacts");
        System.out.println("9.  Display Statistics");
        System.out.println("0.  Exit");
        System.out.println("=".repeat(60));
        System.out.print("Enter your choice (0-9): ");
    }
    
    // ==================== CRUD OPERATIONS ====================
    
    private static void createContact() {
        System.out.println("\n--- CREATE NEW CONTACT ---");
        
        try {
            System.out.print("Enter Name: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Error: Name cannot be empty!");
                return;
            }
            
            System.out.print("Enter Phone: ");
            String phone = scanner.nextLine().trim();
            if (!isValidPhone(phone)) {
                System.out.println("Error: Invalid phone number format!");
                return;
            }
            
            System.out.print("Enter Email: ");
            String email = scanner.nextLine().trim();
            if (!isValidEmail(email)) {
                System.out.println("Error: Invalid email format!");
                return;
            }
            
            Contact newContact = new Contact(name, phone, email);
            
    
            if (hasDuplicate(newContact)) {
                System.out.println("Warning: Duplicate contact detected!");
                System.out.print("Do you want to add anyway? (y/n): ");
                String response = scanner.nextLine().trim().toLowerCase();
                if (!response.equals("y") && !response.equals("yes")) {
                    System.out.println("Contact creation cancelled.");
                    return;
                }
            }
            
            contacts.add(newContact);
            System.out.println("✓ Contact created successfully!");
            System.out.println("Contact ID: " + (contacts.size() - 1));
            
        } catch (Exception e) {
            System.out.println("Error creating contact: " + e.getMessage());
        }
    }
    
    
    private static void readAllContacts() {
        System.out.println("\n--- ALL CONTACTS ---");
        
        if (contacts.isEmpty()) {
            System.out.println("No contacts found. Database is empty.");
            return;
        }
        
        System.out.println("Total Contacts: " + contacts.size());
        System.out.println("-".repeat(60));
        System.out.printf("%-3s | %-15s | %-15s | %-25s%n", "ID", "Name", "Phone", "Email");
        System.out.println("-".repeat(60));
        
        for (int i = 0; i < contacts.size(); i++) {
            System.out.printf("%-3d | %s%n", i, contacts.get(i).toString());
        }
    }
    
    
    private static void readContactById() {
        System.out.println("\n--- VIEW CONTACT BY ID ---");
        
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }
        
        try {
            System.out.print("Enter Contact ID (0-" + (contacts.size() - 1) + "): ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            if (id < 0 || id >= contacts.size()) {
                System.out.println("Error: Invalid contact ID!");
                return;
            }
            
            Contact contact = contacts.get(id);
            System.out.println("\nContact Details:");
            System.out.println("-".repeat(40));
            System.out.println("ID:    " + id);
            System.out.println("Name:  " + contact.getName());
            System.out.println("Phone: " + contact.getPhone());
            System.out.println("Email: " + contact.getEmail());
            
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid number!");
            scanner.nextLine();
        }
    }
    
    
    private static void updateContact() {
        System.out.println("\n--- UPDATE CONTACT ---");
        
        if (contacts.isEmpty()) {
            System.out.println("No contacts to update.");
            return;
        }
        
        try {
            System.out.print("Enter Contact ID to update (0-" + (contacts.size() - 1) + "): ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            if (id < 0 || id >= contacts.size()) {
                System.out.println("Error: Invalid contact ID!");
                return;
            }
            
            Contact contact = contacts.get(id);
            System.out.println("Current Contact: " + contact.toString());
            System.out.println("\nEnter new details (press Enter to keep current value):");
            
            System.out.print("Name [" + contact.getName() + "]: ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) contact.setName(name);
            
            System.out.print("Phone [" + contact.getPhone() + "]: ");
            String phone = scanner.nextLine().trim();
            if (!phone.isEmpty()) {
                if (isValidPhone(phone)) {
                    contact.setPhone(phone);
                } else {
                    System.out.println("Invalid phone format. Keeping original value.");
                }
            }
            
            System.out.print("Email [" + contact.getEmail() + "]: ");
            String email = scanner.nextLine().trim();
            if (!email.isEmpty()) {
                if (isValidEmail(email)) {
                    contact.setEmail(email);
                } else {
                    System.out.println("Invalid email format. Keeping original value.");
                }
            }
            
            System.out.println("✓ Contact updated successfully!");
            System.out.println("Updated Contact: " + contact.toString());
            
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid number!");
            scanner.nextLine();
        }
    }
    
   
    private static void deleteContact() {
        System.out.println("\n--- DELETE CONTACT ---");
        
        if (contacts.isEmpty()) {
            System.out.println("No contacts to delete.");
            return;
        }
        
        try {
            System.out.print("Enter Contact ID to delete (0-" + (contacts.size() - 1) + "): ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            if (id < 0 || id >= contacts.size()) {
                System.out.println("Error: Invalid contact ID!");
                return;
            }
            
            Contact contact = contacts.get(id);
            System.out.println("Contact to delete: " + contact.toString());
            System.out.print("Are you sure? This cannot be undone! (y/n): ");
            String confirmation = scanner.nextLine().trim().toLowerCase();
            
            if (confirmation.equals("y") || confirmation.equals("yes")) {
                contacts.remove(id);
                System.out.println("✓ Contact deleted successfully!");
            } else {
                System.out.println("Delete operation cancelled.");
            }
            
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid number!");
            scanner.nextLine();
        }
    }
    
    // ==================== ENHANCED FEATURES ====================
    
   
    private static void searchContacts() {
        System.out.println("\n--- SEARCH CONTACTS ---");
        
        if (contacts.isEmpty()) {
            System.out.println("No contacts to search.");
            return;
        }
        
        System.out.print("Enter search keyword (name/phone/email): ");
        String keyword = scanner.nextLine().trim();
        
        if (keyword.isEmpty()) {
            System.out.println("Error: Search keyword cannot be empty!");
            return;
        }
        
        ArrayList<Contact> results = new ArrayList<>();
        ArrayList<Integer> resultIds = new ArrayList<>();
        
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).containsKeyword(keyword)) {
                results.add(contacts.get(i));
                resultIds.add(i);
            }
        }
        
        if (results.isEmpty()) {
            System.out.println("No contacts found matching '" + keyword + "'");
        } else {
            System.out.println("Found " + results.size() + " contact(s) matching '" + keyword + "':");
            System.out.println("-".repeat(60));
            System.out.printf("%-3s | %-15s | %-15s | %-25s%n", "ID", "Name", "Phone", "Email");
            System.out.println("-".repeat(60));
            
            for (int i = 0; i < results.size(); i++) {
                System.out.printf("%-3d | %s%n", resultIds.get(i), results.get(i).toString());
            }
        }
    }
    
    
    private static void findDuplicates() {
        System.out.println("\n--- FIND DUPLICATE CONTACTS ---");
        
        if (contacts.size() < 2) {
            System.out.println("Need at least 2 contacts to check for duplicates.");
            return;
        }
        
        boolean duplicatesFound = false;
        ArrayList<ArrayList<Integer>> duplicateGroups = new ArrayList<>();
        boolean[] processed = new boolean[contacts.size()];
        
        
        for (int i = 0; i < contacts.size(); i++) {
            if (processed[i]) continue;
            
            ArrayList<Integer> group = new ArrayList<>();
            group.add(i);
            processed[i] = true;
            
            for (int j = i + 1; j < contacts.size(); j++) {
                if (!processed[j] && contacts.get(i).isDuplicateOf(contacts.get(j))) {
                    group.add(j);
                    processed[j] = true;
                }
            }
            
            if (group.size() > 1) {
                duplicateGroups.add(group);
                duplicatesFound = true;
            }
        }
        
        if (!duplicatesFound) {
            System.out.println("✓ No duplicate contacts found!");
        } else {
            System.out.println("⚠ Found " + duplicateGroups.size() + " group(s) of duplicates:");
            
            for (int groupIndex = 0; groupIndex < duplicateGroups.size(); groupIndex++) {
                System.out.println("\nDuplicate Group " + (groupIndex + 1) + ":");
                System.out.println("-".repeat(60));
                
                for (Integer id : duplicateGroups.get(groupIndex)) {
                    System.out.printf("ID %d: %s%n", id, contacts.get(id).toString());
                }
            }
        }
    }
  
    private static void sortContacts() {
        System.out.println("\n--- SORT CONTACTS ---");
        
        if (contacts.isEmpty()) {
            System.out.println("No contacts to sort.");
            return;
        }
        
        System.out.println("Sort by:");
        System.out.println("1. Name (A-Z)");
        System.out.println("2. Name (Z-A)");
        System.out.println("3. Phone Number");
        System.out.println("4. Email");
        
        try {
            System.out.print("Choose sorting option (1-4): ");
            int sortChoice = scanner.nextInt();
            scanner.nextLine();
            
            switch (sortChoice) {
                case 1:
                    Collections.sort(contacts, (c1, c2) -> c1.getName().compareToIgnoreCase(c2.getName()));
                    System.out.println("✓ Contacts sorted by name (A-Z)");
                    break;
                case 2:
                    Collections.sort(contacts, (c1, c2) -> c2.getName().compareToIgnoreCase(c1.getName()));
                    System.out.println("✓ Contacts sorted by name (Z-A)");
                    break;
                case 3:
                    Collections.sort(contacts, (c1, c2) -> c1.getPhone().compareTo(c2.getPhone()));
                    System.out.println("✓ Contacts sorted by phone number");
                    break;
                case 4:
                    Collections.sort(contacts, (c1, c2) -> c1.getEmail().compareToIgnoreCase(c2.getEmail()));
                    System.out.println("✓ Contacts sorted by email");
                    break;
                default:
                    System.out.println("Invalid sorting option!");
                    return;
            }
            
            readAllContacts();
            
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid number!");
            scanner.nextLine();
        }
    }
    
    
    private static void displayStatistics() {
        System.out.println("\n--- CONTACT DATABASE STATISTICS ---");
        
        if (contacts.isEmpty()) {
            System.out.println("Database is empty. No statistics available.");
            return;
        }
        
        System.out.println("Total Contacts: " + contacts.size());
        
      
        Map<String, Integer> domains = new HashMap<>();
        for (Contact contact : contacts) {
            String email = contact.getEmail();
            if (email.contains("@")) {
                String domain = email.substring(email.indexOf("@") + 1);
                domains.put(domain, domains.getOrDefault(domain, 0) + 1);
            }
        }
        
        System.out.println("Email Domains:");
        for (Map.Entry<String, Integer> entry : domains.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue() + " contacts");
        }
        
    
        double avgNameLength = 0;
        for (Contact contact : contacts) {
            avgNameLength += contact.getName().length();
        }
        avgNameLength = avgNameLength / contacts.size();
        
        System.out.printf("Average Name Length: %.1f characters%n", avgNameLength);
    }
    
    // ==================== UTILITY METHODS ====================
    
   
    private static void initializeSampleData() {
        contacts.add(new Contact("John Doe", "+1234567890", "john.doe@email.com"));
        contacts.add(new Contact("Jane Smith", "+1987654321", "jane.smith@email.com"));
        contacts.add(new Contact("Bob Johnson", "+1122334455", "bob.johnson@company.com"));
        System.out.println("Sample data initialized. 3 contacts loaded.");
    }
    
   
    private static boolean isValidEmail(String email) {
        return EMAIL_PATTERN.matcher(email).matches();
    }
    
 
    private static boolean isValidPhone(String phone) {
        return PHONE_PATTERN.matcher(phone).matches();
    }
    
  
    private static boolean hasDuplicate(Contact newContact) {
        for (Contact existing : contacts) {
            if (existing.isDuplicateOf(newContact)) {
                return true;
            }
        }
        return false;
    }
}