/*
* Author: Abdulaziz Mubarak
* Course: CSC 210 - Summer 2025
* File: Playlist.java
* Purpose: This class represents a playlist
* which holds a list of songs that would be
* held in library
*/


import java.util.List;
import java.util.ArrayList;

/*
 * Playlist has a list of songs that 
 * can be added, removed, and played
 * Usage: 
 * Playlist playlist1 = new Playlist("Jazz");
 * playlist1.add(lib.getSong("In the blues");
 * playlist1.add(lib.getSong("Get together");
 * playlist1.play();
 */
public class Playlist {
	
	private String name;
	private List<Song> contents;
	/*
	 * Constructs a Playlist with
	 * given name and a list
	 * to store songs
	 */
	public Playlist(String name) {
		this.name = name;
		this.contents = new ArrayList<Song>();
	}
	/*
	 * Constructs a Playlist with a given name
	 * and songs
	 */
	public Playlist(String name, List<Song> contents) {
		this.name = name; 
		this.contents = contents;
	}
	/*
	 * getName(): Returns the name of the 
	 * playlist
	 */
	public String getName() {
		return name;
	}
	/*
	 * addSong: takes the paramater,
	 * song, and adds a song to the
	 * end of the list of playlist
	 */
	public void addSong(Song song) { 
		contents.add(song);
	}
	/*
	 * removeSong: removes the song from
	 * this playlist
	 */
	public void removeSong(Song song) {
		contents.remove(song);
	}
	/*
	 * play: plays every song in 
	 * this playlist
	 */
	public void play() {
		for (Song s: contents) {
			System.out.println(s);
		}
	}
}
