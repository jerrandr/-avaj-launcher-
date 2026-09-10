package  src;
 
import java.util.concurrent.ThreadLocalRandom;

public class WeatherProvider {
	private final String[] weather = { "RAIN", "FOG", "SUN", "SNOW" };

	private WeatherProvider() {
	}

	private static final WeatherProvider weatherProvider = new WeatherProvider();

	public static WeatherProvider getWeatherProvider() {
		return (weatherProvider);
	}


	public String getCurrentWeather(Coordinates p_coordinates) {
    	int index = ThreadLocalRandom.current().nextInt(weather.length);
    	return weather[index];
	}
}