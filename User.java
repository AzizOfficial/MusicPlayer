/*
* Author: Abdulaziz Mubarak
* Course: CSC 210 - Summer 2025
* File: User.java
* Purpose: This class represents a user in
* MusicPlayer. The user has a name, a password and 
* a playlist. Manages playlist operations. 
*/

import java.util.List;
import java.util.ArrayList;


/* This class represents a User 
 * with an encapsulated username,
 * name, password, and playlist(s).
 * Usage: 
 * User user = new User("user1", "ilovecats");
 * user.addPlaylist(new Playlist("Hip-hop"));
 * user.selectPlaylist("Hip-hop");
 */
public class User {

	private String name; 
	private String password; 
	private List<Playlist> playlists;
	/*
	* User(String name, String password --
	* Constructs a new User with a name 
	* and password and initializes a 
	* empty ArrayList to store playlist
	*/
	public User(String name, String password) {
		this.name = name; 
		this.password = password; 
		this.playlists = new ArrayList<>();
	}
	/*
	 * getName: Returns the name of the user
	 */
	public String getName() { 
		return name; 
	}
	/*
	 * attemptLogin: Returns true if the 
	 * provided password matches 
	 * the user's password and false 
	 * otherwise
	 */
	public boolean attemptLogin(String password) {
		if (this.password.equals(password)) {
			return true;
		}
		else {
			return false;
		}
	}
	/*
	 * addPlaylist: Adds a new playlist 
	 * to the user's collection
	 */
	public void addPlaylist(Playlist newPlaylist) { 
		playlists.add(newPlaylist);
	}
	/*
	 * getPlaylist: Returns all the playlist that
	 * are in the user's collection
	 */
	public List<Playlist> getPlaylists() {
		return playlists; 
	}
	/*
	 * selectPlaylist: Selects and plays a 
	 * specified playlist by using 
	 * the name parameter
	 */
	public void selectPlaylist(String name) {
		for (Playlist p: playlists) {
			if (p.getName().equals(name)) {
				p.play();
				break;
			}
		}
	}
	/*
	 * toString: Returns a string representation 
	 * in a specific format (user, num of 
	 * playlists)
	 */
	public String toString() {
		return name + ", " + playlists.size() + 
				" playlists";
	}
}
