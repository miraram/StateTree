/**
 *	The object to store US state information.
 *
 *	@author	Mira Ram
 *	@since	10/20/25
 */
public class State implements Comparable<State>
{
	private String name;			// state name
	private String abbreviation;	// state abbreviation
	private int population;			// state population
	private int area;				// state area in sq miles
	private int reps;				// number of House Reps
	private String capital;			// state capital city
	private int month;				// month joined Union
	private int day;				// day joined Union
	private int year;				// year joined Union
	
	public State(String na, String ab, int po, int ar, int re, String ca, int mo, int da, int yr) {
		name = na;
		abbreviation = ab;
		population = po; 
		area = ar; 
		reps = re; 
		capital = ca; 
		month = mo; 
		day = da; 
		year = yr;
	}
	
	@Override
	/**
	 *	This method overrides object's compareTo method and applies the conditions to compare state objects
	 */
	public int compareTo(State other) {	
		return this.getName().compareToIgnoreCase(other.getName());
	}
	
	public String getName(){
		return name;
	}
	
	@Override
	/**
	 *	This method overrides object's toString method prints the current state object.
	 */
	public String toString() {	
		String result = "";
		result += String.format("%-20s %-5s %-10s %-7s %-4s %-20s %-3s %-3s %-4s",
								name.trim(), abbreviation.trim(), population, area, reps, capital.trim(), month, day, year);
		return result; 
	}
}
