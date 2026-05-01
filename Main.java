import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<GameCharacter> party = new ArrayList<>();

        party.add(new Warrior("Aldric", 120, 18, 25));
        party.add(new Mage("Elara", 70, 30, 100));
        party.add(new Archer("Kael", 85, 22, 30));
        party.add(new Healer("Lyra", 75, 15, 90));

        System.out.println("=== PARTY ROSTER ===");

        for (GameCharacter c : party) {
            System.out.println(c.describeClass());
            c.attack();
            c.rest();
            System.out.println();
        }

        System.out.println("=== CASTERS ===");

        for (GameCharacter c : party) {
            if (c instanceof CasterAbility) {
                CasterAbility caster = (CasterAbility) c;
                caster.castSpell("Fireball");
                System.out.println("Mana Left: " + caster.getMana());
                System.out.println();
            }
        }

        System.out.println("=== DEFENDERS ===");

        for (GameCharacter c : party) {
            if (c instanceof Defendable) {
                Defendable d = (Defendable) c;
                d.block();
                System.out.println("Defense Rating: " + d.getDefenseRating());
                System.out.println();
            }
        }

        int totalHP = 0;
        int casters = 0;
        int melee = 0;

        for (GameCharacter c : party) {
            totalHP += c.getHp();

            if (c instanceof CasterAbility) {
                casters++;
            } else {
                melee++;
            }
        }

        System.out.println("=== PARTY SUMMARY ===");
        System.out.println("Total Members: " + party.size());
        System.out.println("Total HP: " + totalHP);
        System.out.println("Casters: " + casters);
        System.out.println("Melee/Ranged: " + melee);
        System.out.println("Party Ready for Battle!");
    }
}