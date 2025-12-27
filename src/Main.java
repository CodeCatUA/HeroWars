import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Hero hero = new Hero(10);
        System.out.println("Сила вашого героя " + hero.power);

        //Створюємо список ворогів
        ArrayList<Enemies> enemies = new ArrayList<>();
        enemies.add(new SmallEnemies(2));
        enemies.add(new SmallEnemies(4));
        enemies.add(new BigEnemies(9));
        enemies.add(new BigEnemies(15));



    }
}
