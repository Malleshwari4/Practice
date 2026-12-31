package Package1;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;

class NFSGame implements Serializable {
	String name;
	int level;
	long score;
	int life;

	public NFSGame(String name, int level, long score, int life) {
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}

}

public class Serialization {
	public static void main(String[] args) throws IOException {
		NFSGame user1= new NFSGame("Mounika",12,30000,1);
		FileOutputStream fis= new FileOutputStream("./f.txt");
		
		ObjectOutputStream objOut= new ObjectOutputStream(fis);
		objOut.writeObject(user1);
		System.out.println("end");
		
	}

}
