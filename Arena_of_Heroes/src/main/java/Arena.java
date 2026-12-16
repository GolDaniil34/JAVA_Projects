public class Arena {
    private final Hero fighter1;
    private final Hero fighter2;
    private int roundCounter = 0;

    public Arena(Hero fighter1, Hero fighter2) {
        if (fighter1 == null || fighter2 == null) {
            throw new NullPointerException("Первый или второй герой не был инициализирован");
        }
        this.fighter1 = fighter1;
        this.fighter2 = fighter2;
    }

    public void startTournament() {
        while(fighter1.isAlive() &&  fighter2.isAlive()) {
            roundCounter++;
            System.out.println("[ Раунд: " + roundCounter + " ]");
            Hero attacker, defender;
            if (Math.random() < 0.5) {
                attacker = fighter1;
                defender = fighter2;
            } else {
                attacker = fighter2;
                defender = fighter1;
            }
            ActionType action = attacker.makeTurn(defender);
            System.out.println("Игрок " + attacker.getName() + " совершил действие: " + action.getDescription());
            if (!defender.isAlive()) {
                attacker.status();
                defender.status();
                break;
            }
            action = defender.makeTurn(attacker);
            System.out.println("Игрок " + defender.getName() + " совершил действие: " + action.getDescription());
            if (!attacker.isAlive()) {
                attacker.status();
                defender.status();
                break;
            }
            attacker.status();
            defender.status();
        }
        if (fighter1.isAlive()) {
            System.out.println("[ Победил " + fighter1.getName() + " ]");
        } else {
            System.out.println("[ Победил " + fighter2.getName() + " ]");
        }
    }
}
