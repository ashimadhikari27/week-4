class GameCharacter {
    String name;

    GameCharacter(String name) {
        this.name = name;
    }

    void attack() {
        System.out.println(name + " performs a basic attack.");
    }
}

class Warrior extends GameCharacter {
    int meleeDamage;

    Warrior(String name, int meleeDamage) {
        super(name);
        this.meleeDamage = meleeDamage;
    }

    @Override
    void attack() {
        System.out.println(name + "  swings sword for " + meleeDamage + " melee damage");
    }
}

class Archer extends GameCharacter {
    int arrowCount;

    Archer(String name, int arrowCount) {
        super(name);
        this.arrowCount = arrowCount;
    }

    @Override
    void attack() {
        if (arrowCount > 0) {
            arrowCount--;
            System.out.println(name + " Repulsor Ray: " + arrowCount);
        } else {
            System.out.println(name + " has no Energy left!");
        }
    }
}

class Mage extends GameCharacter {
    int mana;

    Mage(String name, int mana) {
        super(name);
        this.mana = mana;
    }

    @Override
    void attack() {
        if (mana >= 20) {
            mana -= 20;
            System.out.println(name + " Wed Shout: " + mana);
        } else {
            System.out.println(name + " [Mage] not enough spider to cast spell!");
        }
    }
}

public class GameCharacters {
    public static void main(String[] args) {
        GameCharacter[] characters = {
            new Warrior("Thor", 85),
            new Archer("Iron man", 100),
            new Mage("Spider Man", 50)
        };

        for (GameCharacter c : characters) {
            c.attack();
            c.attack();
            System.out.println();
        }
    }
}
