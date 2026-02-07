package Demos;
/////Problem Statement:
///You are developing a small Java program that allows users to enter 
/// item details and search for items by their ID. However, the program currently 
/// crashes whenever the user enters invalid data—such as negative values, empty strings, 
/// or non‑numeric IDs—or when the user tries to search for an item that does not exist. 
/// To make the program more reliable, you must create two custom exceptions: 
/// InvalidInputException for handling incorrect or invalid user input, and 
/// DataNotFoundException for handling cases where the requested item cannot be found. 
/// The program should catch these exceptions and display simple, user‑friendly error messages
///  so that the application continues running smoothly.
	import java.util.*;

	
	class InvalidInputException extends Exception {
	    public InvalidInputException(String message) {
	        super(message);
	    }
	}

	class DataNotFoundException extends Exception {
	    public DataNotFoundException(String message) {
	        super(message);
	    }
	}

	public class CustomeException {
		

	    static Map<Integer, String> items = new HashMap<>();

	    public static void addItem(int id, String name) throws InvalidInputException {
	        if (id <= 0) {
	            throw new InvalidInputException("item ID mustpositive number.");
	        }
	        if (name == null || name.trim().isEmpty()) {
	            throw new InvalidInputException("item name cannot empty.");
	        }
	        items.put(id, name);
	    }

	    public static String searchItem(int id) throws DataNotFoundException {
	        if (!items.containsKey(id)) {
	            throw new DataNotFoundException("item with ID " + id + "not found");
	        }
	        return items.get(id);
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        try {
	            addItem(1, "Laptop");
	            addItem(2, "Mobile");

	            System.out.print("Enter item ID to search: ");
	            int searchId = sc.nextInt();

	            String item = searchItem(searchId);
	            System.out.println("Item Found: " + item);

	        } catch (InvalidInputException e) {
	            System.out.println("Input Error: " + e.getMessage());

	        } catch (DataNotFoundException e) {
	            System.out.println("Search Error: " + e.getMessage());

	        } catch (Exception e) {
	            System.out.println("Invalid data type entered.");

	        } finally {
	            System.out.println("Program continues running safely.");
	            sc.close();
	        }
	    }
	}



