import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Hero hero1, hero2;
        byte heroType1, heroType2;
        String heroName1, heroName2;
        int heroMaxHealth1, heroMaxHealth2;
        int heroBaseAttack1, heroBaseAttack2;
        int uniqueParameter1, uniqueParameter2;
        while(true) {
            System.out.println("Выберете тип первого героя:");
            System.out.println("1 - Воин");
            System.out.println("2 - Маг");
            if (scan.hasNextByte()) {
                heroType1 = scan.nextByte();
                scan.nextLine();
                if (heroType1 != 1 && heroType1 != 2) {
                    System.out.println("Ошибка: введите цифру 1 или 2");
                    continue;
                } else {
                    break;
                }
            } else {
                System.out.println("Ошибка: введите цифру 1 или 2");
                scan.nextLine();
            }
        }
        while(true) {
            System.out.println("Введите имя первого героя:");
            if (scan.hasNext()) {
                heroName1 = scan.next();
                scan.nextLine();
                break;
            } else {
                System.out.println("Ошибка: введите имя");
                scan.nextLine();
            }
        }
        while(true) {
            System.out.println("Введите значение максимального здоровья первого героя:");
            if (scan.hasNextInt()) {
                heroMaxHealth1 = scan.nextInt();
                scan.nextLine();
                if (heroMaxHealth1 <= 0) {
                    System.out.println("Ошибка: число должно быть больше 0");
                    continue;
                } else if (heroMaxHealth1 > 700_000_000) {
                    System.out.println("Ошибка: введите число от 1 до 700_000_000");
                    continue;
                } else {
                    break;
                }
            } else {
                System.out.println("Ошибка: введите число от 1 до 700_000_000");
                scan.nextLine();
            }
        }
        while(true) {
            System.out.println("Введите значение базовой атаки первого героя:");
            if (scan.hasNextInt()) {
                heroBaseAttack1 = scan.nextInt();
                scan.nextLine();
                if (heroBaseAttack1 <= 0) {
                    System.out.println("Ошибка: число должно быть больше 0");
                    continue;
                } else if (heroBaseAttack1 > 700_000_000) {
                    System.out.println("Ошибка: введите число от 1 до 700_000_000");
                    continue;
                } else {
                    break;
                }
            } else {
                System.out.println("Ошибка: введите число от 1 до 700_000_000");
                scan.nextLine();
            }
        }
        if (heroType1 == 1) {
            while(true) {
                System.out.println("Введите показатель брони первого героя:");
                if (scan.hasNextInt()) {
                    uniqueParameter1 = scan.nextInt();
                    scan.nextLine();
                    if (uniqueParameter1 <= 0) {
                        System.out.println("Ошибка: число должно быть больше 0");
                        continue;
                    } else if (uniqueParameter1 > 700_000_000) {
                        System.out.println("Ошибка: введите число от 1 до 700_000_000");
                        continue;
                    } else {
                        break;
                    }
                } else {
                    System.out.println("Ошибка: введите число от 1 до 700_000_000");
                    scan.nextLine();
                }
            }
        } else {
            while(true) {
                System.out.println("Введите значение максимального запаса маны первого героя:");
                if (scan.hasNextInt()) {
                    uniqueParameter1 = scan.nextInt();
                    scan.nextLine();
                    if (uniqueParameter1 <= 0) {
                        System.out.println("Ошибка: число должно быть больше 0");
                        continue;
                    } else if (uniqueParameter1 > 700_000_000) {
                        System.out.println("Ошибка: введите число от 1 до 700_000_000");
                        continue;
                    } else {
                        break;
                    }
                } else {
                    System.out.println("Ошибка: введите число от 1 до 700_000_000");
                    scan.nextLine();
                }
            }
        }

        while(true) {System.out.println("[ Герой: маг | имя: " + name + " | здоровье: " + health + "/" + maxHealth + " | мана: " + mana + "/" + maxMana + " ]");
            System.out.println("Выберете тип второго героя:");
            System.out.println("1 - Воин");
            System.out.println("2 - Маг");
            if (scan.hasNextByte()) {
                heroType2 = scan.nextByte();
                scan.nextLine();
                if (heroType2 != 1 && heroType2 != 2) {
                    System.out.println("Ошибка: введите цифру 1 или 2");
                    continue;
                } else {
                    break;
                }
            } else {
                System.out.println("Ошибка: введите цифру 1 или 2");
                scan.nextLine();
            }
        }
        while(true) {
            System.out.println("Введите имя второго героя:");
            if (scan.hasNext()) {
                heroName2 = scan.next();
                scan.nextLine();
                break;
            } else {
                System.out.println("Ошибка: введите имя");
                scan.nextLine();
            }
        }
        while(true) {
            System.out.println("Введите значение максимального здоровья второго героя:");
            if (scan.hasNextInt()) {
                heroMaxHealth2 = scan.nextInt();
                scan.nextLine();
                if (heroMaxHealth2 <= 0) {
                    System.out.println("Ошибка: число должно быть больше 0");
                    continue;
                } else if (heroMaxHealth2 > 700_000_000) {
                    System.out.println("Ошибка: введите число от 1 до 700_000_000");
                    continue;
                } else {
                    break;
                }
            } else {
                System.out.println("Ошибка: введите число от 1 до 700_000_000");
                scan.nextLine();
            }
        }
        while(true) {
            System.out.println("Введите значение базовой атаки второго героя:");
            if (scan.hasNextInt()) {
                heroBaseAttack2 = scan.nextInt();
                scan.nextLine();
                if (heroBaseAttack2 <= 0) {
                    System.out.println("Ошибка: число должно быть больше 0");
                    continue;
                } else if (heroBaseAttack2 > 700_000_000) {
                    System.out.println("Ошибка: введите число от 1 до 700_000_000");
                    continue;
                } else {
                    break;
                }
            } else {
                System.out.println("Ошибка: введите число от 1 до 700_000_000");
                scan.nextLine();
            }
        }
        if (heroType2 == 1) {
            while(true) {
                System.out.println("Введите показатель брони второго героя:");
                if (scan.hasNextInt()) {
                    uniqueParameter2 = scan.nextInt();
                    scan.nextLine();
                    if (uniqueParameter2 <= 0) {
                        System.out.println("Ошибка: число должно быть больше 0");
                        continue;
                    } else if (uniqueParameter2 > 700_000_000) {
                        System.out.println("Ошибка: введите число от 1 до 700_000_000");
                        continue;
                    } else {
                        break;
                    }
                } else {
                    System.out.println("Ошибка: введите число от 1 до 700_000_000");
                    scan.nextLine();
                }
            }
        } else {
            while(true) {
                System.out.println("Введите значение максимального запаса маны второго героя:");
                if (scan.hasNextInt()) {
                    uniqueParameter2 = scan.nextInt();
                    scan.nextLine();
                    if (uniqueParameter2 <= 0) {
                        System.out.println("Ошибка: число должно быть больше 0");
                        continue;
                    } else if (uniqueParameter2 > 700_000_000) {
                        System.out.println("Ошибка: введите число от 1 до 700_000_000");
                        continue;
                    }
                    break;
                } else {
                    System.out.println("Ошибка: введите число от 1 до 700_000_000");
                    scan.nextLine();
                }
            }
        }

        if (heroType1 == 1) {
            hero1 = new Warrior(heroName1, heroMaxHealth1, heroBaseAttack1, uniqueParameter1);
        } else {
            hero1 = new Mage(heroName1, heroMaxHealth1, heroBaseAttack1, uniqueParameter1);
        }
        if (heroType2 == 1) {
            hero2 = new Warrior(heroName2, heroMaxHealth2, heroBaseAttack2, uniqueParameter2);
        } else {
            hero2 = new Mage(heroName2, heroMaxHealth2, heroBaseAttack2, uniqueParameter2);
        }

        Arena arena = new Arena(hero1, hero2);

        arena.startTournament();
    }
}
