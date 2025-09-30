package rest.model;

public class WarehouseInhalt {
    private int productID;
    private String productName;
    private Kategorie category;
    private int quantity;
    private String Unity;

    public WarehouseInhalt(int productID, String productName, Kategorie category, int quantity, String unity) {
        this.productID = productID;
        this.productName = productName;
        this.category = category;
        this.quantity = quantity;
        this.Unity = unity;
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Kategorie getCategory() {
        return category;
    }

    public void setCategory(Kategorie category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getUnity() {
        return Unity;
    }

    public void setUnity(String unity) {
        Unity = unity;
    }
}
