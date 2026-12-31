package Package1;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class deserialization {
	
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		FileInputStream fis= new FileInputStream("./f.txt");
		ObjectInputStream objIn= new ObjectInputStream(fis);
		NFSGame user1=(NFSGame) objIn.readObject();
		System.out.println(user1.name);
		System.out.println(user1.level);
		
	}

}
