package tugasinheritance;

public class KarakterRPG {

    // 5 atribut
    String nama;
    String job;
    int level;
    int hp;
    int attack;

    // Constructor 1
    public KarakterRPG() {
        System.out.println("Karakter RPG Dibuat");
    }

    // Constructor 2
    public KarakterRPG(String nama, String job) {
        this.nama = nama;
        this.job = job;
    }

    // Constructor 3
    public KarakterRPG(String nama, String job, int level, int hp, int attack) {
        this.nama = nama;
        this.job = job;
        this.level = level;
        this.hp = hp;
        this.attack = attack;
    }

    // Method tanpa nilai balik
    public void tampilData() {
        System.out.println("Nama    : " + nama);
        System.out.println("Job     : " + job);
        System.out.println("Level   : " + level);
        System.out.println("HP      : " + hp);
        System.out.println("Attack  : " + attack);
    }

    // Method dengan nilai balik
    public String getNama() {
        return nama;
    }

    // CREATE
    public void createKarakter() {
        System.out.println("INSERT INTO karakter VALUES ('"
                + nama + "','" + job + "',"
                + level + "," + hp + "," + attack + ");");
    }

    // READ
    public String readKarakter() {
        return "SELECT * FROM karakter WHERE nama='" + nama + "'";
    }

    // UPDATE
    public void updateLevel(int levelBaru) {

        this.level = levelBaru;

        System.out.println("UPDATE karakter SET level="
                + levelBaru
                + " WHERE nama='"
                + nama + "';");
    }

    // DELETE
    public boolean deleteKarakter() {

        System.out.println("DELETE FROM karakter WHERE nama='"
                + nama + "';");

        return true;
    }
}