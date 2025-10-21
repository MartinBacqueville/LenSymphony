package fr.univartois.butinfo.lensymphony.notes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/**
 * The Piece class represents a musical piece composed of multiple staffs and has a defined tempo.
 * 
 * @author Léo Morel
 * 
 * @version 0.1.0
 */
public class Piece implements Iterable<Staff> {
	/**
	 * The tempo of the piece in beats per minute (BPM).
	 */
	private  int tempo;
	
	/**
	 * The list of staffs in the piece.
	 */
	private List<Staff> staffs = new ArrayList<>();
	
	/**
	 * Creates a new Piece with the specified tempo.
	 * 
	 * @param tempo The tempo of the piece in beats per minute (BPM).
	 */
	public Piece(int tempo) {
		this.tempo=tempo;
	}
	
	/**
	 * Gets the tempo of the piece.
	 * 
	 * @return The tempo of the piece in beats per minute (BPM).
	 */
	public int getTempo() {
		return tempo;
	}
	
	/**
	 * Adds a staff to the piece.
	 * 
	 * @param staff The staff to add to the piece.
	 */
	public void addStaff(Staff staff) {
		staffs.add(staff);
	}
	
	/**
	 * Gets the list of staffs in the piece.
	 * 
	 * @return The list of staffs in the piece.
	 */
	@Override
	public Iterator<Staff> iterator() {
		return staffs.iterator();
	}
	
	
}
