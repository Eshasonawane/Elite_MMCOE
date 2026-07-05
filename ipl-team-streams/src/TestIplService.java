

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.mmcoe.dao.IplDao;
import com.mmcoe.dao.IplDaoImpl;
import com.mmcoe.pojo.Player;
import com.mmcoe.service.IplService;
import com.mmcoe.service.IplServiceImpl;

public class TestIplService {

    public static void main(String[] args) {

        IplDao dao = new IplDaoImpl();
        IplService service = new IplServiceImpl(dao);

        List<Player> players = null;

        try (Stream<String> lines =
                Files.lines(Paths.get("src/players.txt"))) {

            players = lines.map(line -> {

                String[] record = line.split(",");

                return new Player(
                        Integer.parseInt(record[0]),
                        record[1],
                        Double.parseDouble(record[2]),
                        record[3]
                );

            }).collect(Collectors.toList());

        } catch (IOException e) {
            e.printStackTrace();
        }

        Player dhoni = players.get(0);
        Player virat = players.get(1);
        Player rohit = players.get(2);

        try {

            service.bidPlayer(1, dhoni, 13000);
            service.bidPlayer(2, virat, 18000);
            service.bidPlayer(3, rohit, 15000);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        service.findAllTeams().forEach(team -> {

            System.out.println("\nTeam: " + team.getName());

            team.getPlayers()
                    .forEach(System.out::println);
        });
        
       
    }
}