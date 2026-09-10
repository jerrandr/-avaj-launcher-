package  src;
 

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
	static List<Aircraft> aircraft = new ArrayList<>();
	static int Iter = 0;
	static WeatherTower tower = new WeatherTower();

	public static void Simulation() {
		int i = 0;
		while (i < Iter) {
			tower.conditionChanged();
			i++;
		}
	}

	public static void outputFile(String data) {
		try {
			Files.writeString(Paths.get("simulation.txt"), data + "\n", StandardOpenOption.APPEND);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Parser parser = new Parser();

		System.out.print("Enter the scenario file path: ");
		try {
			Path file = Path.of(input.nextLine());
			Files.createFile(Paths.get("simulation.txt"));
			input.close();
			String data = Files.readString(file);
			parser.parsing(data);
			Simulation();
		} catch (IOException e) {
			throw new ErrorHandling("The file does not exist or permission denied");
		} catch (ErrorHandling e) {
			e.printStackTrace();
		}
	}
}
