abstract class Karakter {
    protected String nama;
    protected String tier;
    protected int hp;
    protected String attackPower;


    // Constructor
    public Karakter(String nama, String tier, int hp, String attackPower) {
        this.nama = nama;
        this.tier = tier;
        this.hp = hp;
        this.attackPower = attackPower;
    }

    // setter
    void setNama(String nama) {
        this.nama = nama;
    }
    void setTier(String tier) {
        this.tier = tier;
    }
    void setHp(int hp) {
        if (hp < 0) {
            System.out.println("HP tidak boleh negatif");
        } else {
            this.hp = hp;
        }
    }
    void setAttackPower(String attackPower) {
        this.attackPower = attackPower;
    }

    // getter
    String getNama() {
        return this.nama;
    }
    String getTier() {
        return this.tier;
    }
    int getHp() {
        return this.hp;
    }
    String getAttackPower() {
        return this.attackPower;
    }

    public void displayInfo() {
        System.out.println("Nama: " + this.nama);
        System.out.println("Tier: " + this.tier);
        System.out.println("HP: " + this.hp);
        System.out.println("Attack Power: " + this.attackPower);
    }
    
    public void useSkill() {}
}

class Warrior extends Karakter {
    protected int stamina;

    public Warrior(String nama, String tier, int hp, String attackPower, int stamina) {
        super(nama, tier, hp, attackPower);
        this.stamina = stamina;
    }

    void setStamina(int stamina) {
        if (stamina < 0) {
            System.out.println("Stamina tidak boleh negatif");
        } else {
            this.stamina = stamina;
        }
    }

    int getStamina() {
        return this.stamina;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Stamina: " + this.stamina);
    }

    @Override
    public void useSkill() {}
}

class Mage extends Karakter {
    protected int mana;

    public Mage(String nama, String tier, int hp, String attackPower, int mana) {
        super(nama, tier, hp, attackPower);
        this.mana = mana;
    }

    void setMana(int mana) {
        if (mana < 0) {
            System.out.println("Mana tidak boleh negatif");
        } else {
            this.mana = mana;
        }
    }

    int getMana() {
        return this.mana;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Mana: " + this.mana);
    }

    @Override
    public void useSkill() {}
}



public class Main {
    public static void main(String[] args) throws Exception {
        
    }
}
