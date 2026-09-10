package  src;

public class WeatherTower extends Tower {
	private final WeatherProvider weatherProvider = WeatherProvider.getWeatherProvider();

	public String getWeather(Coordinates p_coordinates) {
		return weatherProvider.getCurrentWeather(p_coordinates);
	}

	public void changeWeather() {
		conditionChanged();
	}

	@Override
	public void register(Flyable p_flyable) {
		super.register(p_flyable);
	}

	@Override
	public void unregister(Flyable p_flyable) {
		super.unregister(p_flyable);
	}
}