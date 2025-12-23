/*
* Author: Abdulaziz Mubarak
* Course: CSC 210 - Summer 2025
* File: Song.java
* Purpose: This class represents a 
* a song that contains a title, 
* artist and a counter for how 
* many times it's been played
*/


/*
 * This class represents a song 
 * that encapsulates a artist 
 * title and the timesplayed of a 
 * song
 * 
 * Usage: 
 * Song s1 = new Song("SAD", "XXXTENTACION")
 * s1.play();
 */
public class Song {
	private String title;
	private String artist; 
	private int timesPlayed; 
	/*
	 * Constructs a new Song with the 
	 * specified title and artist as well
	 * as a times played count. 
	 */
	Song(String title, String artist) {
		this.title = title; 
		this.artist = artist;
		this.timesPlayed = 0;
	}
	/*
	 * getTitle: returns the title of 
	 * the song
	 */
	public String getTitle() {
		return title;
	}
	/* 
	 * getArtist: returns the artist 
	 * of this song
	 */
	public String getArtist() {
		return artist;
	}
	/*
	 * getTimesPlayed: Returns how 
	 * many times a song has been played
	 */
	public int getTimesPlayed() {
		return timesPlayed;
	}
	/*
	 * play: plays the song by 
	 * printing the title, artist 
	 * and times played s
	 */
	public void play() {
		System.out.println(getTitle() + " by " + 
	getArtist() + " , " + getTimesPlayed() + " "
			+ "play(s)");
		timesPlayed += 1;
	}
	/*
	 * toString: retunrs a string 
	 * representation of the song
	 */
	public String toString() {
		return getTitle() + " by " + getArtist() 
		+ " , " + getTimesPlayed() + " play(s)"; 
	}
}
