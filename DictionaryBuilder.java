/**
 * Name: Joel Mbah
 * Class: CMSC 204
 * Professor Huseyin Aygun
 * 10/26/2025
 * Project 4 Implementation
 */

import java.io.File;
import java.util.ArrayList;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;


public class DictionaryBuilder {
	private LinkedList[] table;
	private int tableSize; // to hold the size of the table
	private int totalWords; // to hold the total number of words including dupliicates
	private int uniqueWords; // holds unique entries
	public static final double LOAD_FACTOR = 0.6;
	
	public DictionaryBuilder (int estimatedEntries)
	{
		int roughTableSize = (int)(estimatedEntries / LOAD_FACTOR);
		this.tableSize = nextPrime(roughTableSize);
		this.table = new LinkedList[tableSize];
	}
	//Second constructor
	public DictionaryBuilder(String filename) throws FileNotFoundException
	{
		File file = new File(filename);
		double fileSize= file.length();
		int estimated = (int)(fileSize / 100.0);
		int roughTableSize = (int) (estimated / LOAD_FACTOR);
		this.tableSize = nextPrime(roughTableSize);
		this.table = new LinkedList[tableSize];
		updateFile(filename);
	}
	
	public int getTotalWords()
	{
		return totalWords;
	}
	public int getUniqueWords()
	{
		return uniqueWords;
	}
	
	public int getTableSize()
	{
		return tableSize;
	}
	public String removePunctuations(String word)
	{
		String updated = word.toLowerCase().replaceAll("[^a-z]", "");
		return updated;
	}
	
	public void updateFile (String filename) throws FileNotFoundException
	{
		Scanner name = new Scanner (new File(filename));
		while (name.hasNext())
		{
			String word = removePunctuations(name.next());
			if(!word.isEmpty())
			{
				addWord(word);
			}
		}
		name.close();
	}
	
	public void addWord (String word)
	{
		word = removePunctuations(word);
		if (word.isEmpty()) return;
		
		totalWords++; //increment the total number of words if the method is called
		int i = Math.abs(word.hashCode()) % tableSize;
		if (table[i] == null) table[i] = new LinkedList();
		
		if(table[i].increment(word))
		{
			uniqueWords++;
		}
	}
	
//	public void removeWord(String word)
//	{
//		int i = Math.abs(word.hashCode()) % tableSize;
//		if (table[i] != null)
//		{
//			if(table[i].remove(word))
//			{
//				actualTotalWords--;
//			}
//		}
//	}
	
	public void removeWord(String word) throws DictionaryEntryNotFoundException
	{
		word = removePunctuations(word);
	    if ( word.isEmpty()) {
	        throw new DictionaryEntryNotFoundException("Word cannot be null or empty");
	    }

	    //word = removePunctuations(word);
	    int index = Math.abs(word.hashCode()) % tableSize;
	    LinkedList bucket = table[index];

	    if (bucket == null || !bucket.remove(word)) {
	        throw new DictionaryEntryNotFoundException("Word not found: " + word);
	    }

	    uniqueWords--;
	}

	public int getFrequency(String word)
	{
		word = removePunctuations(word);
		int i = Math.abs(word.hashCode()) % tableSize;
		if (table[i] == null)
		{
			return 0;
		}
		else
		{
			return table[i].getFrequency(word); //recursively call this method to get the frequency of word
		}
	}
	
	public ArrayList<String> getAllWords() // had to look this class implementation up
	{
		ArrayList<String> words = new ArrayList<>();
		for (LinkedList allWords : table)
		{
			if (allWords != null) allWords.collectedWords(words);
		}
		words.sort(String ::compareTo);
		return words;
	}
	
	public boolean isPrime(int num) // checks if a number is a prime number
	{
		if (num <= 1 ) return false;
		if (num % 2 == 0 || num % 3 == 0) return false;
		if (num == 2 || num == 3) return true;
		for (int i = 5; i * i <= num; i += 6)
		{
			if (num % i == 0 || num % (i + 2) == 0)
				return false;
		}
		return true;
	}
	public int nextPrime(int min) 
	{
        int num = Math.max(3, min);
        while (true) {
            if (isPrime(num) && num % 4 == 3)
                return num;
            num++;
        }
    }
	
	public class LinkedList
	{
		public Node head;
		
		public class Node
		{
			Node next;
			String word;
			int count;
			
			Node (String another)
			{
				word = another;
				count = 1;
			}
		}
	
	public boolean increment(String word)
	{
		Node current = head;
		while (current != null)
		{
			if (current.word.equals(word))
			{
				current.count++;
				return false;
			}
			current = current.next;
		}
		Node newNode = new Node (word);
		newNode.next = head;
		head = newNode;
		return true;
	}
	
	
	
	public void collectedWords(ArrayList<String> list) {
        Node current = head;
        while (current != null) {
            list.add(current.word);
            current = current.next;
        }
    }
	public boolean remove(String word)
	{
		Node current = head;
		Node previous = null;
		while(current != null)
		{
			if (current.word.equals(word))
			{
				if(previous != null)
				{
					previous.next = current.next;
				}
				else if (previous == null)
					head = current.next;
				return true;
			}
			previous = current;
			current = current.next;
		}
		return false;
	}
	
	public int getFrequency(String word) {
        Node current = head;
        while (current != null) {
            if (current.word.equals(word)) return current.count;
            current = current.next;
        }
        return 0;
    }
	}
	
}
