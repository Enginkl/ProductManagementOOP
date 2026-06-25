public class Product { //SuperClass
    private String id;
    private String name;
    private double salePrice;
    private double cost;

    public Product(String id, String name, double salePrice, double cost) {
        this.id = id;
        this.name = name;
        this.salePrice = salePrice;
        this.cost = cost;
    }

    public void showProductInfo(){
        System.out.println("Product ID: " + this.id);
        System.out.println("Product Name: " + this.name);
        System.out.println("Product Selling Price: " + this.salePrice + " TL");
        System.out.println("Product Cost: " + this.cost + " TL");
    }

    public double calculateProfit(){
        double profit = ((salePrice - cost)/cost)*100;
        return profit;
    }

    public void applyDiscount(int percentage){
        double newPrice = (salePrice * (100 - percentage)/100);
        this.salePrice = newPrice;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(double salePrice) {
        this.salePrice = salePrice;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

}
