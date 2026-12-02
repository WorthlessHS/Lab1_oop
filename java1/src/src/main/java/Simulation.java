import java.util.ArrayList;
import java.util.List;

public final class Simulation {
    public static final int WIDTH = 40;
    public static final int HEIGHT = 25;
    public static final long DEFAULT_SEED = 42;

    private static final int INITIAL_PLANTS = 300;
    private static final int INITIAL_HERBIVORES = 60;
    private static final int INITIAL_PREDATORS = 10;

    private Simulation() {
    }

    public static Environment create(long seed) {
        Environment environment = new Environment(WIDTH, HEIGHT, seed);
        List<Environment.Cell> cells = new ArrayList<>(WIDTH * HEIGHT);
        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {
                cells.add(new Environment.Cell(x, y));
            }
        }

        environment.shuffle(cells);
        int herbivoreStart = INITIAL_PLANTS;
        int predatorStart = herbivoreStart + INITIAL_HERBIVORES;
        for (int i = 0; i < predatorStart + INITIAL_PREDATORS; i++) {
            Environment.Cell cell = cells.get(i);
            Agent agent;
            if (i < herbivoreStart) {
                agent = new Plant(cell.x(), cell.y());
            } else if (i < predatorStart) {
                agent = new Herbivore(cell.x(), cell.y());
            } else {
                agent = new Predator(cell.x(), cell.y());
            }
            environment.addAgent(agent);
        }
        return environment;
    }
}
