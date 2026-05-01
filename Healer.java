public class Healer extends GameCharacter implements CasterAbility {
    private int mana;

    public Healer(String name, int hp, int attackPower, int mana) {
        super(name, hp, attackPower);
        this.mana = mana;
    }

    @Override
    public void attack() {
        System.out.println(getName() + " strikes with holy staff for " + getAttackPower() + " damage!");
    }

    @Override
    public String describeClass() {
        return getName() + " is a Healer.";
    }

    @Override
    public void castSpell(String spellName) {
        if (mana >= 15) {
            mana -= 15;
            System.out.println(getName() + " casts " + spellName + "!");
        } else {
            System.out.println(getName() + " lacks mana.");
        }
    }

    @Override
    public int getMana() {
        return mana;
    }
}