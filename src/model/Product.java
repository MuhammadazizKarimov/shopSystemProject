package model;

public class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;

    public Product(int id, String name, double price, int quantity){
        this.id= id;
        this.name = name;
        this.price =  price;
        this.quantity = quantity;
    }
    // getter va setter

 public int getId(){
        return id;
 }
 public void setId(int id){
        this.id=id;
 }
 public String getName(){
        return name;
 }
 public void setName(){
        this.name =name;
 }
 public double getPrice(){
        return price;
 }
 public void setPrice(){
        this.price = price;
 }
 public int getQuantity(){
        return quantity;
 }
 public void setQuantity(int newQty){
        this.quantity = quantity;
 }
 @Override
    public String toString(){
        return "ID: " + id + ", Nomi: " + name + ", Narxi: " + price + ", Miqdori: " + quantity;

 }

}
