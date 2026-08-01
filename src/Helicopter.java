package src;
public class Helicopter extends Aircraft {
    private long p_id;
    private String p_name;
    Coordinates p_coordinate;
    public Helicopter(long p_id, String p_name, Coordinates p_coordinate)
    {
        super(p_id, p_name, p_coordinate);
        this.p_id = p_id;
        this.p_name = p_name;
        this.p_coordinate = p_coordinate;
        System.out.println("Tower says: Helicopter#" + p_name + "(" + p_id + ") registered to weather tower.");
        this.registerTower(new WeatherTower());
    }
    public void updateConditions(){}
}
