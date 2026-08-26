package src;

abstract class Flyable extends Tower {
	protected WeatherTower weatherTower;

	abstract void updateConditions();

	abstract void registerTower(WeatherTower p_tower);
}