package atividade02;

public class Data {
	private int day;
	private int month;
	private int year;
	
	public Data(int day, int month, int year){
		this.day = day;
		this.month = month;
		this.year = year;
	}
	
	public void setDia(int day) { this.day = day;}
	public void setMes(int month) {this.month = month;}
	public void setAno(int year) {this.year = year;}
	
	public int getDia() {return day;}
	public int getMes() {return month;}
	public int getAno() {return year;}
	
}
