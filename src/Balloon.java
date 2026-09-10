package  src;
public class Balloon extends Aircraft {
	private final long p_id;
	private final String p_name;
	Coordinates p_coordinate;

	public Balloon(long p_id, String p_name, Coordinates p_coordinate) {
		super(p_id, p_name, p_coordinate);
		this.p_id = p_id;
		this.p_name = p_name;
		this.p_coordinate = p_coordinate;
		Main.outputFile("Tower says: Balloon#" + p_name + "(" + p_id + ") registered to weather tower.");
		this.registerTower(new WeatherTower());
	}
	
	@Override
	public void updateConditions() {
		String weather = WeatherProvider.getWeatherProvider().getCurrentWeather(coordinates);
		if (p_coordinate.getHeight() <= 0) {
			Main.outputFile("Tower says: Balloon#" + p_name + "(" + p_id + ") landing");
			Main.outputFile("Tower says: Balloon#" + p_name + "(" + p_id + ") unregistered from weather tower.");
			Main.tower.unregister(this);
			weatherTower.unregister(this);
			return;
		}
		switch (weather) {
			case "SUN" -> {
				Main.outputFile(
						"Balloon#" + p_name + "(" + p_id + "): " + "Let's enjoy the good weather and take some pics.");
				p_coordinate.setLongitude(p_coordinate.getLongitude() + 2);
				p_coordinate.setHeight(p_coordinate.getHeight() + 4);
				if (p_coordinate.getHeight() > 100) {
					p_coordinate.setHeight(100);
				}
			}
			case "RAIN" -> {
				Main.outputFile("Balloon#" + p_name + "(" + p_id + "): " + "Damn you rain! You messed up my balloon");
				p_coordinate.setHeight(p_coordinate.getHeight() - 5);
			}
			case "FOG" -> {
				Main.outputFile("Balloon#" + p_name + "(" + p_id + "): "
						+ "This fog makes it look like the opening scene of a horror movie.");
				p_coordinate.setHeight(p_coordinate.getHeight() - 3);
			}
			case "SNOW" -> {
				Main.outputFile("Balloon#" + p_name + "(" + p_id + "): " + "It's snowing. We're gonna crash.");
				p_coordinate.setHeight(p_coordinate.getHeight() - 15);
			}
		}
		if (p_coordinate.getHeight() <= 0) {
			Main.outputFile("Tower says: Balloon#" + p_name + "(" + p_id + ") landing");
			Main.outputFile("Tower says: Balloon#" + p_name + "(" + p_id + ") unregistered from weather tower.");
			Main.tower.unregister(this);
			weatherTower.unregister(this);
		}
	}
}
