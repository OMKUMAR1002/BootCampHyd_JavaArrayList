package list;

import java.util.ArrayList;

public class ArrayListEnhancedForLoop {

	public static void main(String[] args) {
		ArrayList<String> obj= new ArrayList<String>();
		obj.add("Sellinum is used");
		obj.add("It is easy to learn");
		obj.add("Software Application");
		obj.add("Easy bug founding");
	
		for(String name: obj ) {
		System.out.println("Element: " +name);
		
	}

}
}