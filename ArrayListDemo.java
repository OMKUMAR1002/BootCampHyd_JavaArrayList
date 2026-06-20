package list;
import java.util.ArrayList;

public class ArrayListDemo {
	public static void main(String args[]) {
		ArrayList<String> obj= new ArrayList<String>();
		obj.add("Sellinum is used");
		obj.add("It is easy to learn");
		obj.add("Software Application");
		obj.add("Easy bug founding");
		
		String output=obj.get(2);
		System.out.println("Specific output is: " +output);
		System.out.println("---------");
		System.out.println("All the output is: " +obj);
		
		
	}
}
