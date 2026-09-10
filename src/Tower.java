package  src;


import java.util.ArrayList;
import java.util.List;

public class Tower {
	private final List<Flyable> observers = new ArrayList<>();

	public void register(Flyable p_flyable) {
		observers.add(p_flyable);
	}

	public void unregister(Flyable p_flyable) {
		observers.remove(p_flyable);
	}

	public List<Flyable> getList() {
		return (this.observers);
	}

	protected void conditionChanged() {
		for (Flyable f : new ArrayList<>(observers)) {
			f.updateConditions();
		}
	}
}