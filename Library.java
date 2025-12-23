/*
* Author: Abdulaziz Mubarak
* Course: CSC 210 - Summer 2025
* File: Library.java
* Purpose: This class represents a 
* library that manages Song objects
* such as adding songs and removing
* them. 
*/


import java.util.Map; 
import java.util.TreeMap;

/* This class represents a 
 * Library that stores and 
 * manages Song objects
 * 
 * Usage: 
 * Library lib1 = new Library(); 
 * lib1.addSong(new Song("In Bloom", "Nirvana"));
 * Song s1 = lib1.getSong("In Bloom");
 * s1.play(); 
 */
public class Library {
	
	private TreeMap<String, Song> songs;
	/*
	 * Constructs an empty library as 
	 * a treemap
	 */
	public Library() {
		songs = new TreeMap<>();
	}
	/*
	 * getSong: Gets the song with
	 * inputted title 
	 */
	public Song getSong(String title) {
		return songs.get(title.trim());
	}
	/*
	 * addSong: adds a song to the 
	 * library
	 */
	public void addSong(Song song) {
		songs.put(song.getTitle(), song); 
	}
	/*
	 * removeSong: Removes the inputted
	 * song from the library
	 */
	public void removeSong(Song song) {
		songs.remove(song.getTitle()); 
	}
	/*
	 * toString: returns the library 
	 * in string representation that 
	 * prints in a specified format
	 */
	public String toString() { 
		String output = ""; 
		int count = 0;
		for (Song s: songs.values()) {
			output += s;
			if (count < songs.values().size() - 1) {
				output += "\n";
			}
			count += 1;
		}
		return output;
	}
}
