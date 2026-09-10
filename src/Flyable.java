package  src;

public abstract class Flyable {
	protected WeatherTower weatherTower;

	abstract void updateConditions();
	abstract void registerTower(WeatherTower p_tower);
}