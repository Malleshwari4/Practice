package Package1;

import java.io.File;

import com.fasterxml.jackson.annotation.JacksonInject.Value;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import tools.jackson.databind.ObjectMapper;

@JsonPropertyOrder(value = { "CreatedBy", "projName", "status", "teamsize" })
@JsonIgnoreProperties(value = { "teamsize" }, allowSetters = true)

//POJO (plain old java object)

class project {
	private String projName;
	@JsonProperty("Created By")
	private String CreatedBy;
	private int teamsize;
	private String status;

	private project() {
	}

	public String getProjName() {
		return projName;
	}

	public String getCreatedBy() {
		return CreatedBy;
	}

	public int getTeamsize() {
		return teamsize;
	}

	public String getStatus() {
		return status;
	}

	public project(String projName, String CreatedBy, String status, int teamSize) {
		super();
		this.projName = projName;
		this.CreatedBy = CreatedBy;
		this.status = status;
		this.teamsize = teamSize;
	}
}

public class jacksonSerilaization {
	public static void main(String[] args) {

		project pObj = new project("TekPyramid", "mounika", "Created", 10);
		ObjectMapper obj = new ObjectMapper();
		obj.writeValue(new File("./project.json"), pObj);

	}

}
