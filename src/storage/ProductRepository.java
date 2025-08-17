package storage;
import model.Product;

import java.util.ArrayList;
import java.util.List;
public class ProductRepository {
    private final List<Product> productList =  new ArrayList<>();
    // Mahsulot qo'shish uchun


    public void addProduct(Product product){
        productList.add(product);
    }


    public List<Product> getAll(){
        return productList;
    }


    public Product getById(int id){
        for(Product p : productList){
            if(p.getId() == id)return p;

        }
        return null;
    }


    public  boolean deleteById(int id){
        return productList.removeIf(product -> product.getId() == id);
    }













}
