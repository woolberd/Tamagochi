import java.util.Scanner;

public class Game {
    Scanner scanner = new Scanner(System.in);

    public void start() {
        System.out.print("Введите имя питомца: ");
        String name = scanner.nextLine();
        Pet pet = new Pet(name);

        System.out.println("\nПитомец создан! Заботьтесь о нём.");

        while (pet.isAlive()) {

            pet.printStatus();

            System.out.println("\nВыберите действие:");
            System.out.println("1 — Покормить");
            System.out.println("2 — Поиграть");
            System.out.println("3 — Уложить спать");
            System.out.println("4 — Ничего не делать");
            System.out.println("5 — Выход");
            System.out.print("> ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> pet.feed();
                case "2" -> pet.play();
                case "3" -> pet.sleep();
                case "4" -> pet.doNothing();
                case "5" -> {
                    System.out.println("Вы вышли из игры.");
                    return;
                }
                default -> System.out.println("Неверный ввод.");
            }

            pet.tick();
        }

        System.out.println("\n💀 Ваш питомец погиб...");
        if (pet.hunger >= 100) System.out.println("— Он умер от голода");
        if (pet.energy <= 0) System.out.println("— Он упал без сил");
        if (pet.mood <= 0) System.out.println("— Он потерял волю жить");
    }
}
