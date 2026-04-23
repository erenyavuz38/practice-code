//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product product = new Product(2785,"Macbook air m3",1200,3,"Orange","a");
        product.setName("Macbook Air m3");
        product.setId(2785);
        product.setPrice(1200);
        product.setStockAmount(3);

        ProductManager productManager = new ProductManager();
        productManager.Add(product);


    }
}