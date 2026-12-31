package Package1;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import tools.jackson.databind.ObjectMapper;

class ExampleJson2KtPOJO {

	/*{
    "proj_name": "Orange",
    "projectstatus": "created",
    "teamsize": 10,
      "teammember":["john","devid","Stev"],
     "projectmanager":{
                    "name":"sagar",  
                    "empId":"tp01"
                     }
}*/

	public ExampleJson2KtPOJO(String projName, String projectstatus, int teamsize, List<String> teammember,
			Projectmanager projectmanager) {
		super();
		this.projName = projName;
		this.projectstatus = projectstatus;
		this.teamsize = teamsize;
		this.teammember = teammember;
		this.projectmanager = projectmanager;
	}

	String projName;
	String projectstatus;
	int teamsize;
	List<String> teammember;
	Projectmanager projectmanager;

	public void setProjName(String projName) {
		this.projName = projName;
	}

	public String getProjName() {
		return projName;
	}

	public void setProjectstatus(String projectstatus) {
		this.projectstatus = projectstatus;
	}

	public String getProjectstatus() {
		return projectstatus;
	}

	public void setTeamsize(int teamsize) {
		this.teamsize = teamsize;
	}

	public int getTeamsize() {
		return teamsize;
	}

	public void setTeammember(List<String> teammember) {
		this.teammember = teammember;
	}

	public List<String> getTeammember() {
		return teammember;
	}

	public void setProjectmanager(Projectmanager projectmanager) {
		this.projectmanager = projectmanager;
	}

	public Projectmanager getProjectmanager() {
		return projectmanager;
	}
}

class Projectmanager {

	public Projectmanager(String name, String empId) {
		super();
		this.name = name;
		this.empId = empId;
	}

	String name;
	String empId;

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getEmpId() {
		return empId;
	}
}

public class jsonToPOJOClass {
	public static void main(String[] args) {
		List<String> lst= new ArrayList<String>();
		lst.add("john");
		lst.add("devid");
		lst.add("stev");
		Projectmanager pObj= new Projectmanager("sagar","tp01");
		ExampleJson2KtPOJO pojoObj= new ExampleJson2KtPOJO("Orange","Created",10,lst,pObj);
		
		ObjectMapper obj= new  ObjectMapper();
		obj.writeValue(new File("./pojoJson.json"), pojoObj);
		
	}
	

}
