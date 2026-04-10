package File_handling;

import java.io.Serializable;

public class student implements Serializable{
	private int ID;
	private String name;
	private Double marks;
	public student(int ID,String name,Double marks) {
		this.ID=ID;
		this.name=name;
		this.marks=marks;
	}
	public String toString()
	{
		return String.format("%-10d %-20s %-10.2f", ID, name, marks); 
	}
	public int getID() {
		return ID;
	}
	public void setID(int iD) {
		ID = iD;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getMarks() {
		return marks;
	}
	public void setMarks(Double marks) {
		this.marks = marks;
	}
}
