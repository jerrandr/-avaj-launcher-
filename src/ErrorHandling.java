package src;

import java.util.List;

public class ErrorHandling extends RuntimeException {
	public ErrorHandling() {
		super();
	}

	public boolean MyIsDigit(List<String> str) {
		for (int i = 0; i < str.size(); i++) {
			if (str.get(i) == null) {
				return false;
			}
			try {
				Integer.parseInt(str.get(i));
				return true;
			} catch (NumberFormatException e) {
				return false;
			}
		}
		return true;
	}

	public boolean checkDoubleName(String type, String name, List<String[]> typeMap) {
		for (String[] entry : typeMap) {
			if (entry[0].equals(type) && entry[1].equals(name)) {
				return true;
			}
		}
		return false;
	}

	public ErrorHandling(String msg) {
		super(msg);
	}
}