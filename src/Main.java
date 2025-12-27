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

        //Основний цикл гри
        while (!enemies.isEmpty()){
            System.out.println("Вибери ворога: ");
            for (int i=0; i< enemies.size(); i++) {
                System.out.println(i + " - Сила ворога: " + enemies.get(i).power);
            }
            System.out.println("Введіть номер ворога: ");
            int chose = Integer.parseInt(reader.readLine());


            }
        }


    }

