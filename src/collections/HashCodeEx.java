package collections;

import java.util.HashSet;
import java.util.Objects;

class Creature {
	private String name;
	private int id;

	public Creature(int id, String name) {
		this.name = name;
		this.id = id;
	}

	@Override
	public String toString() {
		return (this.id + " , " + this.name);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Creature other = (Creature) obj;
		return id == other.id;
	}

}

public class HashCodeEx {
	public static void main(String[] args) {
		HashSet<Creature> creatures = new HashSet<Creature>();
		creatures.add(new Creature(0, "mouse"));
		creatures.add(new Creature(1, "cat"));
		creatures.add(new Creature(2, "dog"));
		creatures.add(new Creature(0, "mice"));

		creatures.forEach(System.out::println);
	}
}
