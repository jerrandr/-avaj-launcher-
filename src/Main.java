package src;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static List<Aircraft> aircraft = new ArrayList<>();
    static int Iter = 0;
    public static List<Aircraft> parsing(String data)
    {
        String parse[] = data.split("\n");
        String tmp[];
        Iter = Integer.parseInt(parse[0]);
        AircraftFactory aircraftFactory = new AircraftFactory();
        String test = WeatherProvider.getWeatherProvider().getCurrentWeather();
        for (int i = 1; i < parse.length; i++)
        {
            tmp = parse[i].split(" ");
            String type = tmp[0];
            String name = tmp[1];
            int pt[] = {Integer.parseInt(tmp[2]), Integer.parseInt(tmp[3]), Integer.parseInt(tmp[4])};
            Coordinates coordinates = new Coordinates(pt[0], pt[1], pt[2]);
            aircraft.add((Aircraft)aircraftFactory.newAircraft(type, name, coordinates));
        }
        return (aircraft);
    }
    public static int operation()
    {
        for (int i = 0; i < aircraft.size(); i++)
        {
            aircraft.get(i).coordinates
            i++;
        }
    }
    public static int Simulation()
    {
        int i = 0;
        while (i < Iter)
        {
            
        }
        return (1);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Entrer le chemin du fichier Scenario: ");
        try {
            Path file = Path.of(input.nextLine());
            input.close();
            String data = Files.readString(file);
            parsing(data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
