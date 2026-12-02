import java.util.Scanner;

public class ConsoleMain {
    public static void main(String[] args) {
        try {
            if (args.length == 0) {
                runInteractive();
            } else if (args.length == 3 && args[0].equals("--batch")) {
                runBatch(Long.parseLong(args[1]), parseTurns(args[2]));
            } else {
                System.err.println("Запуск: ConsoleMain или ConsoleMain --batch seed ходы");
            }
        } catch (IllegalArgumentException ex) {
            System.err.println("Ошибка ввода. Укажите целочисленный seed и положительное число ходов.");
        }
    }

    private static void runInteractive() {
        try (Scanner scanner = new Scanner(System.in)) {
            Environment environment = Simulation.create(Simulation.DEFAULT_SEED);
            System.out.println("Искусственная жизнь");
            System.out.println("Р — растение, Т — травоядное, Х — хищник, . — пустая клетка");
            printField(environment);
            System.out.print("Количество ходов: ");
            if (!scanner.hasNextLine()) {
                return;
            }

            int turns = parseTurns(scanner.nextLine());
            while (environment.getTurn() < turns && !environment.population().isEmpty()) {
                System.out.print("Enter — следующий ход, q — выход: ");
                if (!scanner.hasNextLine() || scanner.nextLine().strip().equalsIgnoreCase("q")) {
                    break;
                }
                environment.nextTurn();
                printField(environment);
            }
        }
    }

    private static void runBatch(long seed, int turns) {
        Environment environment = Simulation.create(seed);
        int firstExtinction = 0;
        while (environment.getTurn() < turns && !environment.population().isEmpty()) {
            environment.nextTurn();
            if (firstExtinction == 0 && !environment.population().allPresent()) {
                firstExtinction = environment.getTurn();
            }
        }
        printStats(environment);
        if (firstExtinction == 0) {
            System.out.println("Все три вида присутствовали на каждом ходу.");
        } else {
            System.out.println("Первое исчезновение вида на ходу " + firstExtinction + ".");
        }
    }

    private static int parseTurns(String text) {
        int turns = Integer.parseInt(text.strip());
        if (turns <= 0) {
            throw new IllegalArgumentException();
        }
        return turns;
    }

    private static void printField(Environment environment) {
        System.out.println();
        for (int y = 0; y < environment.getHeight(); y++) {
            StringBuilder row = new StringBuilder(environment.getWidth());
            for (int x = 0; x < environment.getWidth(); x++) {
                Agent agent = environment.getAgent(x, y);
                row.append(agent == null ? '.' : agent.getSymbol());
            }
            System.out.println(row);
        }
        printStats(environment);
    }

    private static void printStats(Environment environment) {
        System.out.printf("Seed %d · Ход %d · %s%n",
                environment.getSeed(), environment.getTurn(), environment.population());
    }
}
