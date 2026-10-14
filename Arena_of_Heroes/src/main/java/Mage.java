public class Mage extends Hero implements Castable, Restable {
    private final int maxMana;
    private int mana;

    public Mage(String name, int maxHealth, int baseAttack, int maxMana) {
        super(name, maxHealth, baseAttack);
        this.maxMana = maxMana;
        if (maxMana <= 0) {
            throw new IllegalArgumentException("Значение максимального запаса маны не может быть меньше 1");
        }
        this.mana = maxMana;
    }

    @Override
    void attack(Hero target) {
        if (mana >= 10) {
            target.takeDamage(getBaseAttack() * 2);
            mana -= 10;
            System.out.println(name + " совершает магический выстрел в " + target.getName());
        } else {
            target.takeDamage(getBaseAttack() / 2);
            mana = Math.min(mana + 5, maxMana);
            System.out.println(name + " бьёт посохом " +  target.getName() + " и восстанавливает себе немного маны");
        }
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
        if (mana >= 25) {
            return true;
        } else {
            return false;
        }
    }
    public void castSpecialSkill(Hero target) {
        if (canCast()) {
            System.out.println(name + " ---> " +  target.getName());
            target.takeDamage(getBaseAttack() * 3);
            mana = Math.max(mana - 25, 0);
        } else {
            System.out.println(name + " попытался применить заклинание \"Огненная глыба\", но ему не хватило маны!");
        }
    }
    public boolean needsRest() {
        if (mana == 0 || health <= (int) (0.3 * (float) maxHealth)) {
            return true;
        } else {
            return false;
        }
    }
    public void rest() {
        mana = maxMana;
        heal(getBaseAttack());
        System.out.println(name + " восстановил себе ману и немного здоровья");
    }
    public void status() {
        if (health == 0) {
            System.out.println("Герой " + name +  " пал в бою!");
            System.out.println("[ Герой: маг | имя: " + name + " | здоровье: " + health + "/" + maxHealth + " | мана: " + mana + "/" + maxMana + " ]");
        } else {
            System.out.println("[ Герой: маг | имя: " + name + " | здоровье: " + health + "/" + maxHealth + " | мана: " + mana + "/" + maxMana + " ]");
        }
    }
}
