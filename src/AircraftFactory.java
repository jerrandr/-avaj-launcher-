package src;
public class AircraftFactory
{
    private static long id = 0;
    public Flyable newAircraft(String p_type, String p_name, Coordinates p_coordinates)
    {
        Aircraft tmp = null;
        switch (p_type) {
                case "Balloon" -> tmp =  new Balloon(id, p_name, p_coordinates);
                case "JetPlane" -> tmp =  new JetPlane(id, p_name, p_coordinates);
                case "Helicopter" -> tmp =  new Helicopter(id, p_name, p_coordinates);
                default -> throw new ErrorHandling("unknown aircraft");
            }
        id++;
        return (tmp);
    }
}