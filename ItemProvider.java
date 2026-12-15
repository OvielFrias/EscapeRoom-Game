/**
 * Catalog of the items that can be found in the rooms.
 */
public final class ItemProvider {

    private ItemProvider() {}

    public static Item hammer() {
        return new Item("Hammer", ItemType.TOOL, 1, "Items/hammer.png")
                .withDescription("A sturdy hammer. Good for fixing things.");
    }

    public static Item planks() {
        return new Item("Planks", ItemType.GENERIC_ITEM, 2, "Items/lumber.png")
                .withDescription("A couple of wooden planks. They could patch something up.");
    }

    public static Item flashlight() {
        return new Item("Flashlight", ItemType.FLASHLIGHT, 1, "Items/flashlight.png")
                .withDescription("A flashlight. It lights up dark corners.");
    }
}
