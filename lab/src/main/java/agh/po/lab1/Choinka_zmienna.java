package agh.po.lab1;

public class Choinka_zmienna {
	public static void main(String[] args){
	String s = "*";
	int wysokosc = Integer.parseInt(args[0]);
	for(int i = 1; i<=wysokosc; i++){
		System.out.println(s);
		s = s + "*";
	
	
	}
	}
}
 