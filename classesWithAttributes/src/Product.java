public class Product {

    //Constructive Way
    public Product(int id,String name,double price, int stockAmount,String renk, String kod){
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockAmount = stockAmount;
        this.renk = renk;
        this.kod = kod;

    }

    //attribute field
    private int id;
    private String name;
    private double price;
    private int stockAmount;
    private String renk;
    private String kod;

    //getter
    public int getId(){
        return id;
    }
    //setter
    public void setId(int id){
        this.id = id; //this kullanmak yerine degerlerin basina _ koyarak da karisiklik önlenir.
        //this demek bu class in icerisindeki deger demek
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public int getStockAmount(){
        return stockAmount;
    }
    public void setStockAmount(int stockAmount){
        this.stockAmount = stockAmount;
    }

}
