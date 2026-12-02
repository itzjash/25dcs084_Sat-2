package kitchen.model;

public final class Menu {

    private Menu() {
    
    }

    public static final class ItemUnavailableException extends Exception {
        public ItemUnavailableException(String item) {
            super("Item unavailable: " + item);
        }
    }

    public static int price(String item) throws ItemUnavailableException {
        switch (item) {
            case "Pizza" -> { return 300; }
            case "Pasta" -> { return 250; }
            case "Soup" -> { return 150; }
            default -> throw new ItemUnavailableException(item);
        }
    }
}
