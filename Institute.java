import java.util.ArrayList;
import java.util.List;

class Institute {
	private String name;
	private String address;
	private List<Researcher> researches = new ArrayList<>();

	public Institute(String name, String address) {
		this.name = name;
		this.address = address;
	}

	public void addResearcher(Researcher r) {
		researches.add(r);
	}

	public void removeResearcher(Researcher r) {
		researches.remove(r);
	}

	public String getName() {
		return name;
	}
}
