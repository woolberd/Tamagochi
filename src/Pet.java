import java.util.Random;

class Pet {
    String name;
    int hunger;
    int energy;
    int mood;
    int turn = 0;
    Random random = new Random();

    String[] faces = {
            "(=^ ◡ ^=)",
            "(=^‥^=)",
            "(=｀ェ´=)",
            "(=^･ω･^=)",
            "(=^-ω-^=)"
    };

    public Pet(String name) {
        this.name = name;
        this.hunger = 20;
        this.energy = 80;
        this.mood = 70;
    }

    public void feed() {
        hunger -= 20;
        mood += 5;
        clamp();
    }

    public void play() {
        mood += 20;
        hunger += 10;
        energy -= 15;
        clamp();
    }

    public void sleep() {
        energy += 25;
        hunger += 10;
        clamp();
    }

    public void doNothing() {
        hunger += 5;
        mood -= 5;
        clamp();
    }

    public void tick() {
        hunger += 3;
        mood -= 2;
        energy -= 1;

        if (random.nextInt(100) < 5) {
            System.out.println("\n❗ Ваш питомец заболел! Энергия -20");
            energy -= 20;
        }

        clamp();
        turn++;
    }

    public boolean isAlive() {
        return hunger < 100 && energy > 0 && mood > 0;
    }

    private void clamp() {
        hunger = Math.max(0, Math.min(100, hunger));
        energy = Math.max(0, Math.min(100, energy));
        mood = Math.max(0, Math.min(100, mood));
    }

    private String getFace() {
        return faces[turn % faces.length];
    }

    public void printStatus() {
        System.out.println("\n=== Состояние питомца ===");
        System.out.println(" " + getFace());
        System.out.println("Имя: " + name);
        System.out.println("Голод: " + hunger);
        System.out.println("Энергия: " + energy);
        System.out.println("Настроение: " + mood);
    }
}