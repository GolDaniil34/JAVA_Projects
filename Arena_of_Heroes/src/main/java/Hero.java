public abstract class Hero {
    public static final int MIN_STAT_VALUE = 1;
    protected final String name;
    protected final int maxHealth;
    protected final int baseAttack;
    protected int health;

    public Hero(String name, int maxHealth, int baseAttack) {
        if (name == null) {
            throw new NullPointerException("Имя героя не задано");
        }
        if (maxHealth < MIN_STAT_VALUE || baseAttack  < MIN_STAT_VALUE) {
            throw new IllegalArgumentException("Неверные значения характеристик");
        }

        this.name = name;
        this.maxHealth = maxHealth;
        this.baseAttack = baseAttack;
        this.health = maxHealth;
    }

    public String getName() {
        return name;
    }
    public int getMaxHealth() {
        return maxHealth;
    }
    public int getBaseAttack() {
        return baseAttack;
    }
    public int getHealth() {
        return health;
    }

    abstract void attack(Hero target);
    abstract ActionType makeTurn(Hero target);
    abstract void status();

    public void takeDamage(int damage) {
        health = Math.max(health - damage, 0);
    }
    void heal(int amount) {
        health = Math.min(health + amount, maxHealth);
    }
    public boolean isAlive() {
        return health > 0;
    }
}
