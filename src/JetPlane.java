package  src;
 

public class JetPlane extends Aircraft {
	private final long p_id;
	private final String p_name;
	Coordinates p_coordinate;

	public JetPlane(long p_id, String p_name, Coordinates p_coordinate) {
		super(p_id, p_name, p_coordinate);
		this.p_id = p_id;
		this.p_name = p_name;
		this.p_coordinate = p_coordinate;
		Main.outputFile("Tower says: JetPlane#" + p_name + "(" + p_id + ") registered to weather tower.");
		this.registerTower(new WeatherTower());
	}

	@Override
	public void updateConditions() {
		String weather = WeatherProvider.getWeatherProvider().getCurrentWeather(coordinates);
		if (p_coordinate.getHeight() <= 0) {
			Main.outputFile("Tower says: JetPlane#" + p_name + "(" + p_id + ") landing");
			Main.outputFile("Tower says: JetPlane#" + p_name + "(" + p_id + ") unregistered from weather tower.");
			Main.tower.unregister(this);
			weatherTower.unregister(this);
			return;
		}
		switch (weather) {
			case "SUN" -> {
				Main.outputFile("JetPlane#" + p_name + "(" + p_id + "): " + "A Good day");
				p_coordinate.setLatitude(p_coordinate.getLatitude() + 10);
				p_coordinate.setHeight(p_coordinate.getHeight() + 2);
				if (p_coordinate.getHeight() > 100) {
					p_coordinate.setHeight(100);
				}
			}
			case "RAIN" -> {
				Main.outputFile("JetPlane#" + p_name + "(" + p_id + "): " + "I'm safe");
				p_coordinate.setLatitude(p_coordinate.getLatitude() + 5);
			}
			case "FOG" -> {
				Main.outputFile("JetPlane#" + p_name + "(" + p_id + "): " + "I can't see");
				p_coordinate.setLatitude(p_coordinate.getLatitude() + 1);
			}
			case "SNOW" -> {
				Main.outputFile("JetPlane#" + p_name + "(" + p_id + "): " + "OMG! Winter is coming!");
				p_coordinate.setHeight(p_coordinate.getHeight() - 7);
			}
		}
		if (p_coordinate.getHeight() <= 0) {
			Main.outputFile("Tower says: JetPlane#" + p_name + "(" + p_id + ") landing");
			Main.outputFile("Tower says: JetPlane#" + p_name + "(" + p_id + ") unregistered from weather tower.");
			Main.tower.unregister(this);
			weatherTower.unregister(this);
		}
	}
}
