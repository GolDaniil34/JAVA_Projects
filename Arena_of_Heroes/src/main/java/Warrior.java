public class Warrior extends Hero implements Castable, Restable {
    private final int armor;

    public Warrior(String name, int maxHealth, int baseAttack, int armor) {
        super(name, maxHealth, baseAttack);
        if (armor <= 0) {
            throw new IllegalArgumentException("Значение брони не может быть меньше 1");
        }
        this.armor = armor;
    }

    @Override
    public void takeDamage(int damage) {
        int finalDamage = Math.max(damage - armor, 1);
        super.takeDamage(finalDamage);
    }
    @Override
    void attack(Hero target) {
        target.takeDamage(getBaseAttack());
        System.out.println(this.name + " ---> " + target.getName());
    }
    @Override
    public ActionType makeTurn(Hero target) {
        if (canCast()) {
            castSpecialSkill(target);
            return ActionType.SPECIAL_SKILL;
        } else if (needsRest()) {
            rest();
            return ActionType.REST;
        } else {
            attack(target);
            return ActionType.BASE_ATTACK;
        }
    }
    public boolean canCast() {
        if (health <= maxHealth / 2) {
            return true;
        } else {
            return false;
        }
    }
    public void castSpecialSkill(Hero target) {
        if (canCast()) {
            System.out.println(name + " ---> " +  target.getName());
            target.takeDamage(getBaseAttack() + (armor * 2));
        } else {
            System.out.println(name + " попытался ударить щитом " + target.getName() + ", но потерял равновесие!");
        }
    }
    public boolean needsRest() {
        if (health <= (int) (0.15 * (float) maxHealth)) {
            return true;
        } else {
            return false;
        }
    }
    public void rest() {
        heal(armor * 2);
        System.out.println(name + " восстановил себе немного здоровья");
    }
    public void status() {
        if (health == 0) {
            System.out.println("Герой " + name +  " пал в бою!");
            System.out.println("[ Герой: воин | имя: " + name + " | здоровье: " + health + "/" + maxHealth + " ]");
        } else {
            System.out.println("[ Герой: воин | имя: " + name + " | здоровье: " + health + "/" + maxHealth + " ]");
        }
    }
}
