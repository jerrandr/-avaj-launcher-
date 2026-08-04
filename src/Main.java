package src;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static List<Aircraft> aircraft = new ArrayList<>();
    static int Iter = 0;
    static Tower tower = new Tower();
    public static void parsing(String data)
    {
        String parse[] = data.split("\n");
        String tmp[];
        Iter = Integer.parseInt(parse[0]);
        AircraftFactory aircraftFactory = new AircraftFactory();
        for (int i = 1; i < parse.length; i++)
        {
            tmp = parse[i].split(" ");
            String type = tmp[0];
            String name = tmp[1];
            int pt[] = {Integer.parseInt(tmp[2]), Integer.parseInt(tmp[3]), Integer.parseInt(tmp[4])};
            Coordinates coordinates = new Coordinates(pt[0], pt[1], pt[2]);
            // aircraft.add((Aircraft)aircraftFactory.newAircraft(type, name, coordinates));
            tower.register(aircraftFactory.newAircraft(type, name, coordinates));
        }
    }
    public static void Simulation()
    {
        int i = 0;
        while (i < Iter)
        {
            for (int j = 0; j < tower.getList().size(); j++)
            {
                tower.getList().get(j).updateConditions();
                j++;
            }
            i++;
        }
    }
    public static void outputFile(String data)
    {
        try 
        {
            Files.writeString(Paths.get("simulation.txt"), data + "\n", StandardOpenOption.APPEND);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Entrer le chemin du fichier Scenario: ");
        try {
            Path file = Path.of(input.nextLine());
            Files.createFile(Paths.get("simulation.txt"));
            input.close();
            String data = Files.readString(file);
            parsing(data);
            Simulation();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
