package tugasinheritance;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== 1. MEMBUAT KARAKTER DENGAN 3 CONSTRUCTOR ===");

        // Constructor 1
        KarakterRPG karakter1 = new KarakterRPG();

        // Constructor 2
        KarakterRPG karakter2 = new KarakterRPG(
                "Aether",
                "Mage"
        );

        // Constructor 3
        KarakterRPG karakter3 = new KarakterRPG(
                "Lancelot",
                "Assassin",
                20,
                1500,
                250
        );

        System.out.println("\n=== 2. MEMBUAT HERO DARI CLASS TURUNAN ===");

        HeroRPG hero = new HeroRPG(
                "Alucard",
                "Fighter",
                25,
                2000,
                300,
                "Dark Moon",
                "Great Sword"
        );

        System.out.println("\n=== 3. MENJALANKAN SEMUA METHOD ===");

        // CREATE
        hero.createKarakter();

        // READ
        String dataHero = hero.readKarakter();
        System.out.println("Data Hero : " + dataHero);

        // UPDATE
        hero.updateLevel(30);

        // DELETE
        boolean isDeleted = hero.deleteKarakter();
        System.out.println("Apakah karakter dihapus? " + isDeleted);

        // Method child
        hero.tampilGuild();
        hero.tampilWeapon();

        // Method return int
        int damage = hero.hitungDamage();
        System.out.println("Total Damage : " + damage);

        // Method return String
        System.out.println(hero.cekGuild());

        // Getter
        System.out.println("Nama Hero : " + hero.getNama());
    }
}