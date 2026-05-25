package tugasinheritance;

public class HeroRPG extends KarakterRPG {

    // Tambahan 2 atribut
    String guild;
    String weapon;

    // Constructor
    public HeroRPG(String nama, String job,
                   int level, int hp, int attack,
                   String guild, String weapon) {

        super(nama, job, level, hp, attack);

        this.guild = guild;
        this.weapon = weapon;
    }

    // Method tambahan 1
    public void tampilGuild() {
        System.out.println("Guild   : " + guild);
    }

    // Method tambahan 2
    public void tampilWeapon() {
        System.out.println("Weapon  : " + weapon);
    }

    // Method return int
    public int hitungDamage() {
        return attack + (level * 10);
    }

    // Method return String
    public String cekGuild() {
        return "Hero bergabung di guild " + guild;
    }
}