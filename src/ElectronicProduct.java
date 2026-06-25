public class ElectronicProduct extends Product{ //Subclass
    private String brand;
    private int warrantyMonths;

    public ElectronicProduct(String id, String name, double salePrice, double cost, String brand, int warrantyMonths){
        super(id, name, salePrice, cost);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public void showProductInfo() {
        super.showProductInfo();
        System.out.println("Brand: " + this.brand);
        System.out.println("Warranty Period: " + this.warrantyMonths + " Months");
    }
}
