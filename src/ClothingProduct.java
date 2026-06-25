public class ClothingProduct extends Product{ //Subclass
    private String size;
    private String fabricType;
    public ClothingProduct(String id, String name, double salePrice, double cost, String size, String fabricType) {
        super(id, name, salePrice, cost);
        this.size = size;
        this.fabricType = fabricType;
    }

    @Override
    public void showProductInfo() {
        super.showProductInfo();
        System.out.println("Size: " + size);
        System.out.println("Fabric Type: " + fabricType);
    }
}
