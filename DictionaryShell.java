/**
 * Name: Joel Mbah
 * Class: CMSC 204
 * Professor Huseyin Aygun
 * 10/26/2025
 * Project 4 Implementation
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class DictionaryShell {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DictionaryBuilder db;
		Scanner input = new Scanner(System.in);
		
		System.out.println("Welcome to the Dictionary Builder CLI.");
		System.out.println("Available commands: add <word>, delete <word>, search <word>, list, stats, exit");
		
		try {
		    String filename;
		    if (args.length > 0) {
		        filename = args[0];  // use the argument (e.g. sample_input.txt)
		    } else {
		        filename = "sample.txt";  // fallback if none provided
		        System.out.println("No command-line argument provided. Using default file: " + filename);
		    }

		    File file = new File(filename);
		    db = new DictionaryBuilder(filename);
		    System.out.println("Loaded dictionary from " + filename);

		} catch (FileNotFoundException e) {
		    System.out.println("Error: Could not find file.");
		    db = new DictionaryBuilder(100);  // fallback to empty
		}
		
		//
		
		while (true) // I choose to use an if else if statement here instead of a switch to loop through various options
		{
			System.out.print("> ");
			if (!input.hasNextLine()) 
				break;
			String line = input.nextLine().trim();
			if(line.isEmpty())
				continue;
			String [] half = line.split("\\s+", 2);
			String commands = half[0].toLowerCase();
			String arg = (half.length > 1) ? half[1].trim() : "" ;
			
			if(commands.equals("add"))
			{
				if(!arg.isEmpty())
				{
				db.addWord(arg);
				System.out.println("\"" + arg + "\" added.");
				}
				else
				{
					System.out.println("Usage: add <word>");
				}
			}
			else if(commands.equals("list"))
			{
				ArrayList<String> words = db.getAllWords();
				for(String w: words)
				{
					System.out.println(w);
				}
			}
			
			else if(commands.equals("delete"))
			{
				if(!arg.isEmpty())
				{
					try
					{
						db.removeWord(arg);
						System.out.println("\"" + arg + "\" deleted.");
					}
					catch(DictionaryEntryNotFoundException e)
					{
						System.out.println("\""  + arg + "\" not found." );
					}
				}
				else
				{
					System.out.println("Usage: delete <word>");
				}
			}
			
			else if(commands.equals("search"))
			{
				if(!arg.isEmpty())
				{
					int frequency = db.getFrequency(arg);
					if(frequency > 0)
					{
						System.out.println(frequency +" instances of \"" + arg + "\" found.");
					}
					else
					{
						System.out.println("\"" + arg + "\" not found.");
					}
				}
				else
				{
					System.out.println("Usage: search <word>");
				}
			}
			else if(commands.equals("exit"))
			{
				System.out.println("Quitting...");
				break;
			}
			
			else if(commands.equals("stats"))
			{
				double loadFactor = (double) db.getUniqueWords() / db.getTableSize();
				System.out.println("Total words: " + db.getTotalWords());
				System.out.println("Total unique words: " + db.getUniqueWords());
				System.out.printf("Estimated load factor: %.2f%n", loadFactor);
			}
			
			else
			{
				System.out.println("Enter a valid command.");
			}
		}
		
		input.close();

	}

}
