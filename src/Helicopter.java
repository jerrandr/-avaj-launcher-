package  src;
 

public class Helicopter extends Aircraft {
	private final long p_id;
	private final String p_name;
	Coordinates p_coordinate;

	public Helicopter(long p_id, String p_name, Coordinates p_coordinate) {
		super(p_id, p_name, p_coordinate);
		this.p_id = p_id;
		this.p_name = p_name;
		this.p_coordinate = p_coordinate;
		Main.outputFile("Tower says: Helicopter#" + p_name + "(" + p_id + ") registered to weather tower.");
		this.registerTower(new WeatherTower());
	}

	@Override
	public void updateConditions() {
		String weather = WeatherProvider.getWeatherProvider().getCurrentWeather(coordinates);
		if (p_coordinate.getHeight() <= 0) {
			Main.outputFile("Tower says: Helicopter#" + p_name + "(" + p_id + ") landing");
			Main.outputFile("Tower says: Helicopter#" + p_name + "(" + p_id + ") unregistered from weather tower.");
			Main.tower.unregister(this);
			weatherTower.unregister(this);
			return;
		}
		switch (weather) {
			case "SUN" -> {
				Main.outputFile("Helicopter#" + p_name + "(" + p_id + "): " + "This is hot");
				p_coordinate.setLongitude(p_coordinate.getLongitude() + 10);
				p_coordinate.setHeight(p_coordinate.getHeight() + 2);
				if (p_coordinate.getHeight() > 100) {
					p_coordinate.setHeight(100);
				}
			}
			case "RAIN" -> {
				Main.outputFile("Helicopter#" + p_name + "(" + p_id + "): " + "Damn you rain!");
				p_coordinate.setLongitude(p_coordinate.getLongitude() + 5);
			}
			case "FOG" -> {
				Main.outputFile("Helicopter#" + p_name + "(" + p_id + "): " + "I can't see");
				p_coordinate.setLongitude(p_coordinate.getLongitude() + 1);
			}
			case "SNOW" -> {
				Main.outputFile("Helicopter#" + p_name + "(" + p_id + "): " + "My rotor is going to freeze!");
				p_coordinate.setHeight(p_coordinate.getHeight() - 12);
			}
		}
		if (p_coordinate.getHeight() <= 0) {
			Main.outputFile("Tower says: Helicopter#" + p_name + "(" + p_id + ") landing");
			Main.outputFile("Tower says: Helicopter#" + p_name + "(" + p_id + ") unregistered from weather tower.");
			Main.tower.unregister(this);
			weatherTower.unregister(this);
		}
	}
}
