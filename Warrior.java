public class Warrior extends GameCharacter implements Defendable {
    private int armorRating;

    public Warrior(String name, int hp, int attackPower, int armorRating) {
        super(name, hp, attackPower);
        this.armorRating = armorRating;
    }

    public int getArmorRating() {
        return armorRating;
    }

    @Override
    public void attack() {
        System.out.println(getName() + " slashes with sword for " + getAttackPower() + " damage!");
    }

    @Override
    public String describeClass() {
        return getName() + " is a Warrior.";
    }

    @Override
    public void block() {
        System.out.println(getName() + " blocks using shield!");
    }

    @Override
    public int getDefenseRating() {
        return armorRating;
    }
}