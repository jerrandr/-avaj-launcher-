package src;
public class WeatherProvider
{
    private String[] weather = {"RAIN", "FOG", "SUN", "SNOW"};
    private WeatherProvider(){}
    private static final WeatherProvider weatherProvider = new WeatherProvider();
    public static WeatherProvider getWeatherProvider()
    {
        return (weatherProvider);
    }
    public String getCurrentWeather(Coordinates p_coordinates)
    {
        int sum =  p_coordinates.getHeight() + p_coordinates.getLatitude() + p_coordinates.getLongitude();
        return (weather[ Math.abs(sum % 4)]);
    }
}