package  src;
 

import java.util.ArrayList;
import java.util.List;

public class Parser {

	private final List<Coordinates> AllCoordinates = new ArrayList<>();
	private final List<String[]> typeMap = new ArrayList<>();
	private final ErrorHandling errorHandler = new ErrorHandling();

	private void CreateAllAircraft() {

		for (int i = 0; i < AllCoordinates.size(); i++) {
			String type = typeMap.get(i)[0];
			String name = typeMap.get(i)[1];
			Main.tower.register(AircraftFactory.getInstance().newAircraft(type, name, AllCoordinates.get(i)));
		}
	}

	public void parsing(String data) {
		String parse[] = data.split("\n");
		String tmp[];
		try {
			Main.Iter = Integer.parseInt(parse[0]);
			if (Main.Iter <= 0) {
				throw new ErrorHandling("The number of iterations must be a positive integer");
			}
		} catch (NumberFormatException e) {
			throw new ErrorHandling("The number of iterations must be a positive integer and must be between 1 and 2147483647");
		}
		if (parse.length < 2)
			throw new ErrorHandling("There is no aircraft in the scenario file");
		for (int i = 1; i < parse.length; i++) {
			tmp = parse[i].split(" ");
			if (tmp.length != 5)
				throw new ErrorHandling("There was an format error on the scenario file");
			String type = tmp[0];
			String name = tmp[1];
			List<String> res = new ArrayList<>();
			for (int j = 2; j < tmp.length; j++) {
				res.add(tmp[j]);
			}
			if (!errorHandler.MyIsDigit(res))
				throw new ErrorHandling("The coordination must be an integer");
			try {
				int pt[] = { Integer.parseInt(tmp[2]), Integer.parseInt(tmp[3]), Integer.parseInt(tmp[4]) };
				if (pt[0] < 0 || pt[1] < 0 || pt[2] < 0)
					throw new ErrorHandling("The coordination must be a positive number");
				if (pt[2] > 100)
					throw new ErrorHandling("The height must be between 0-100");
				Coordinates coordinates = new Coordinates(pt[0], pt[1], pt[2]);
				if (errorHandler.checkDoubleName(type, name, typeMap))
					throw new ErrorHandling("The name must be unique per type.");
				typeMap.add(new String[] { type, name });
				AllCoordinates.add(coordinates);
			} catch (NumberFormatException e) {
				throw new ErrorHandling("The coordination must be an integer");
			}
		}
		CreateAllAircraft();
	}

}
