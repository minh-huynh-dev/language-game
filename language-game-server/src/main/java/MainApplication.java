import games.impl.Game1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MainApplication {

    static Game1 game1 = new Game1();

    public static void main(String[] args) {

        game1.start();

    }

}
