/*
* Author: Abdulaziz Mubarak
* Course: CSC 210 - Summer 2025
* File: UserCollection.java
* Purpose: A collection of Users, adds
 * users, checks if a user 
 * exists and authenticates 
 * user login attempts
*/

import java.util.Map; 
import java.util.TreeMap; 

/*
 * 
 * Usage:
 * User james = new User("james", "james214"); 
 * User kandice = new User("kandice", "kandy"); 
 * boolean existJames = user.userexists("james");
 * System.out.println(users);
 */
public class UserCollection {
	
	private Map<String, User> users;
	/*
	 * Constructs a empty UserCollection
	 * by TreeMap to keep alphabetical 
	 * order
	 */
	public UserCollection() { 
		users = new TreeMap<String, User>();
	}
	/*
	 * userExists: checks if a username
	 * exists in this collection
	 */
	public boolean userExists(String username) {
		for (String u: users.keySet()) {
			if (u.equals(username)) {
				return true;
			}
		}
		return false;
	}
	/*
	 * login: check if a username and 
	 * password exists 
	 */
	public User login(String username, String password) {
		User u = users.get(username); 
		if (u != null  && u.attemptLogin(password)) {
			return u;
		}
		return null;
	}
	/*
	 * addUser: adds a new User 
	 * object. 
	 */
	public void addUser(User add) {
		users.put(add.getName(), add);
	}
	/*
	 * toString: a string representation 
	 * of the users in alphabetical order
	 * with a specified format.
	 */
	public String toString() {
		String output = "{";
		for (User n : users.values()) {
			output += " " + n.getName() + ": " + n.getPlaylists().size() 
					+ " playlists,";
		}
		output += "}";
		return output;
	}
}
