package github.ryanocerou5.coolcards.item;

public enum CardClass {
    CREATURE("creature", 0xA80000),
    EVENT("event", 0xFCA800),
    FOOD("food", 0x00A800),
    ITEM("item", 0x5454FC);

    private final String key;
    private final int color;

    CardClass(String key, int color) {
        this.key = key;
        this.color = color;
    }

    public String getKey()
    {
        return key;
    }

    public int getColor()
    {
        return color;
    }
}
