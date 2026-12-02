public class Plant extends Agent {
    private static final int INITIAL_ENERGY = 20;
    private static final int GROWTH = 5;
    private static final int REPRODUCTION_THRESHOLD = 29;
    private static final int MAX_ENERGY = 60;
    private static final int LOCAL_PLANT_LIMIT = 4;

    public Plant(int x, int y) {
        super(x, y, INITIAL_ENERGY);
    }

    @Override
    public void act(Environment environment) {
        energy = Math.min(MAX_ENERGY, energy + GROWTH);
        if (environment.countNear(this, Plant.class, 1) < LOCAL_PLANT_LIMIT) {
            reproduce(environment, REPRODUCTION_THRESHOLD);
        }
    }

    @Override
    protected Agent createChild(int x, int y) {
        return new Plant(x, y);
    }

    @Override
    public char getSymbol() {
        return 'Р';
    }
}
