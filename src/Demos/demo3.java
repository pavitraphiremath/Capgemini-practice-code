package Demos;
import java.util.*;

public class demo3 {
	    public static void main(String[] args) {
	    	/////remove duplicate elements////
//	        List<Integer> list = new ArrayList<>();
//	        list.add(10);
//	        list.add(20);
//	        list.add(30);
//	        list.add(20);
//	        list.add(10);
//	        list.add(30);
//	        Set<Integer> set = new LinkedHashSet<>(list); 
//	        List<Integer> result = new ArrayList<>(set);
//	        System.out.println(result);
	        ///////frequency of array elements///////////
//	        List<Integer> l1=Arrays.asList(10,20,30,40,20,10,20,10);
//	        Map<Integer,Integer> map=new HashMap<>();
//	        for(Integer num: l1) {
//	            map.put(num, map.getOrDefault(num, 0) + 1);
//	        }
//	        System.out.println(map);
	    	
	    	
	    	///////////////////////scenario//////////////////////
	    	/// Problem Statement:
            ///You are asked to write a simple Java program that manages student marks using collections. 
	    	///The program will first take a list of student names and their scores in the 
	    	///form of an ArrayList of strings, where each entry looks like "John,85" or "Asha,92".
	    	///Your task is to parse this list and store the data in a HashMap<String, Integer> 
	    	///where the key is the student’s name and the value is the score.
	    	///If a student appears more than once in the list, you must update the score to 
	    	///keep only the highest marks for that student. After building the map, the program 
	    	///should display: (1) the list of all students sorted alphabetically using the keys of
	    	///the map, (2) the highest and lowest scorer based on the stored values, and (3) all 
	    	///students who scored above 90 using a new ArrayList<String> created from the map. 
	    	///Assume the input list may contain extra spaces or inconsistent casing, 
	    	///so you must clean and normalize names (trim spaces and convert to proper case).
	    	///Ignore invalid entries that don't follow the "name,score" format. 
	    	///The goal is to practice basic data cleaning, map insertion rules, list iteration,
	    	///and simple sorting using Java Collections
//	    	ArrayList<String>li=new ArrayList<>();
//	    	li.add("pavi,85");
//	        li.add(" Asha ,92 ");
//	        li.add("aksh,90");
//	        li.add("ammu,78");
//	        li.add("sidd");
//	        li.add("A   ,88");
//	        Map<String,Integer>map=new HashMap<>();
//	        for(String entry:li) {
//	        	String[]parts=entry.split(",");
//	        	if(parts.length!=2) {
//	        		System.out.println("Invalid entry");
//	        	}
//	        	try {
//	        		String name=parts[0].trim().toLowerCase();
//	        		name=name.substring(0,1).toUpperCase()+name.substring(1);
//	        		int score =Integer.parseInt(parts[1].trim());
//	        		if(map.containsKey(name)) {
//	        			map.put(name, Math.max(map.get(name), score));
//	        		}else {
//	        			map.put(name, score);
//	        		}
//
//	        	}catch(Exception e) {
//	        		continue;
//	        	}
//	        }
//	        List<String>stud=new ArrayList<>(map.keySet());
//	        Collections.sort(stud);
//	        System.out.println("Students sort alpha:");
//	        for(String s:stud) {
//	        	System.out.println(s+" "+map.get(s));
//	        	int max=Integer.MIN_VALUE;
//	        	int min=Integer.MAX_VALUE;
//	        	String topper="";
//	        	String lowest="";
//	        	for(Map.Entry<String,Integer> entry:map.entrySet()) {
//	        		int score=entry.getValue();
//	        		if(score>max) {
//	        			max=score;
//	        			topper=entry.getKey();	
//	        		}
//	        		if(score<min) {
//	        			min=score;
//	        			lowest=entry.getKey();
//	        		}
//	        	}
//	        	System.out.println("highest score:"+topper+ " "+max);
//	        	System.out.println("Lowest score:"+lowest+ " "+min);
//	        	List<String>above90=new ArrayList<>();
//	        	for(Map.Entry<String,Integer>entry:map.entrySet()) {
//	        		if(entry.getValue()>90) {
//	        			above90.add(entry.getKey());
//	        		}
//	        	}
//System.out.println("Students scoring above 90:");
//for(String name:above90) {
//	System.out.println(name);
//}
//	        }
	    	
	        
	        ////////////////////Scenario/////////////////////
	        /// You are developing a small library helper tool that organizes books using Java Collections.
	        /// The program receives an ArrayList<String> where each element represents a book record in the 
	        /// format "Category:BookName", such as "Fiction:Harry Potter" or "Science:A Brief History of Time".
	        /// Your task is to process this list and build a HashMap<String, ArrayList<String>> 
	        /// where each key is a book category and each value is an Alphabetically sorted list of book names
	        /// belonging to that category. If the same book appears more than once under the same category, only keep one copy. 
	        /// If a book appears under multiple categories due to data errors, it should be placed only in the first category 
	        /// where it appears, ignoring later duplicates. The program must also generate a separate ArrayList<String> 
	        /// listing all unique categories sorted alphabetically, and count how many total books were processed and
	        /// how many were discarded due to duplication. Assume input may contain invalid entries missing the “:” separator—such records 
	        /// should be skipped. The goal is to practice parsing strings, using maps with lists, removing duplicates, and performing sorting 
	        /// operations using basic Java Collections.
	         ArrayList<String>li=new ArrayList<>();
	         li.add("Fiction:harry potter");
	         li.add("Science:A Brief histopry of time");
	         li.add("History:sapiens");
	         li.add("Fiction:harry potter");
	         li.add("Science:Sapiens");
	         li.add("fictory");
	         li.add("Fiction:The Rabit");
	         li.add("Fiction:harry potter");
	         HashMap<String,ArrayList<String>>library=new HashMap<>();
	         Set<String>addedBooks=new HashSet<>();
	         int totalBooks=0;
	         int discardedBooks=0;
	         for(String record:li) {
	        	 if(!record.contains(":")) {
	        		 continue;
	        		 
	        	 }
	        	 String[]parts=record.split(":");
	        	 if(parts.length!=2) {
	        		 continue;
	        	 }
	        	 String category=parts[0].trim();
	        	 String book=parts[1].trim();
	        	 totalBooks++;
	        	 if(addedBooks.contains(book)) {
	        		 discardedBooks++;
	        		 continue;
	        	 }
	        		 library.putIfAbsent(category,new ArrayList<>());	
	        		 if(!library.get(category).contains(book)) {
	        			 library.get(category).add(book);
	        			 addedBooks.add(book);
	        		 }else {
	        			 discardedBooks++;
	        		 }
	         }
for(ArrayList<String>books: library.values()) {
	Collections.sort(books);
}
ArrayList<String>categories=new ArrayList<>(library.keySet());
Collections.sort(categories);
System.out.println("library organization");
for(String category:categories) {
	System.out.println(category+"->"+library.get(category));
	
}
System.out.println("Sort categories:");
System.out.println(categories);
System.out.println("total books:"+totalBooks);
System.out.println("Books Discarded due to duplicate"+discardedBooks);





	         
	    }
	}



