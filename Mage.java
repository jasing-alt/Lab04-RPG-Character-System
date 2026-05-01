public class Mage extends GameCharacter implements CasterAbility {
    private int mana;

    public Mage(String name, int hp, int attackPower, int mana) {
        super(name, hp, attackPower);
        this.mana = mana;
    }

    @Override
    public void attack() {
        System.out.println(getName() + " casts magic bolt for " + getAttackPower() + " damage!");
    }

    @Override
    public String describeClass() {
        return getName() + " is a Mage.";
    }

    @Override
    public void castSpell(String spellName) {
        if (mana >= 20) {
            mana -= 20;
            System.out.println(getName() + " casts " + spellName + "!");
        } else {
            System.out.println(getName() + " has insufficient mana.");
        }
    }

    @Override
    public int getMana() {
        return mana;
    }
}