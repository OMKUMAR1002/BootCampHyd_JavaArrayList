package list;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListIterator {

	public static void main(String[] args) {
		ArrayList<String> obj= new ArrayList<String>();
		obj.add("Sellinum is used");
		obj.add("It is easy to learn");
		obj.add("Software Application");
		obj.add("Easy bug founding");
		
		Iterator<String> itr= obj.iterator();
		while(itr.hasNext()) {
			String val=itr.next();
			System.out.println("Element is "+val);
		}
	
		for(String name: obj ) {
		System.out.println("Element: " +name);
		
	}

}
}