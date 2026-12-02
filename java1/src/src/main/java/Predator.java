public class Predator extends Animal {
    private static final int INITIAL_ENERGY = 120;
    private static final int TURN_COST = 1;
    private static final int MEAL_ENERGY = 32;
    private static final int REPRODUCTION_THRESHOLD = 205;
    private static final int FEEDING_LIMIT = 174;

    public Predator(int x, int y) {
        super(x, y, INITIAL_ENERGY);
    }

    @Override
    public void act(Environment environment) {
        energy -= TURN_COST;
        if (isDead()) {
            return;
        }
        boolean hunts = energy <= FEEDING_LIMIT
                && environment.countNear(this, Herbivore.class, VISION_RADIUS) >= 2;
        Herbivore food = hunts ? see(environment, Herbivore.class) : null;
        lookForFood(environment, food, MEAL_ENERGY);
        reproduce(environment, REPRODUCTION_THRESHOLD);
    }

    @Override
    protected Agent createChild(int x, int y) {
        return new Predator(x, y);
    }

    @Override
    public char getSymbol() {
        return 'Х';
    }
}
