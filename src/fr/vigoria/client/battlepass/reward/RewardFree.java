package fr.vigoria.client.battlepass.reward;

public class RewardFree {

    private int id;
    private int palier;
    private String name;
    private String image;
    private Double money;
    private String command;
    private int rarity;
    private int type;

    public RewardFree(int id, int palier, String name, String image, Double money, String command, int rarity, int type) {
        this.id = id;
        this.palier = palier;
        this.name = name;
        this.image = image;
        this.money = money;
        this.command = command;
        this.rarity = rarity;
        this.type = type;
    }

    public int getPalier() {
        return palier;
    }

    public String getName() {
        return name;
    }

    public String getImage() {
        return image;
    }

    public Double getMoney() {
        return money;
    }

    public String getCommand() {
        return command;
    }

    public int getRarity() {
        return rarity;
    }

    public int getType() {
        return type;
    }

    public int getId() {
        return id;
    }
}
