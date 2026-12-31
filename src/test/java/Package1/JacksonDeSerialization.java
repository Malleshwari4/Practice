package Package1;

import java.io.File;

import tools.jackson.databind.ObjectMapper;

public class JacksonDeSerialization {
	
	public static void main(String[] args) {
		
		ObjectMapper obj= new ObjectMapper();
		 project pObj= obj.readValue(new File("./project.json"),project.class);
		 System.out.println(pObj.getCreatedBy());
	}

}
