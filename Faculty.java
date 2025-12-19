import java.util.ArrayList;
import java.util.List;

class Faculty {
	private String name;
	private Dean dean;
	private List<Institute> institutes = new ArrayList<>();

	public Faculty(String name) {
		this.name = name;
	}

	public void addInstitute(Institute i) {
		institutes.add(i);
	}

	public void removeInstitute(Institute i) {
		institutes.remove(i);
	}

	public void assignDean(Dean d) {
		this.dean = d;
	}

	public String getName() {
		return name;
	}
}