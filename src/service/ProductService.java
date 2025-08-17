package service;
import model.Product;
import storage.ProductRepository;

import java.util.List;

public class ProductService {
    private final ProductRepository repo = new ProductRepository();

    public void createProduct(int id, String name,  double price, int quantity){
        Product p = new Product(id, name,price,quantity);
        repo.addProduct(p);
    }
    public List<Product> listProduct(){
        return repo.getAll();
    }
    public boolean updateProductQuantity(int id, int newQty){
        Product p = repo.getById(id);
        if(p != null){
            p.setQuantity(newQty);
            return true;
        }
        return false;
    }
    public boolean deleteProduct(int id){
        return repo.deleteById(id);
    }

}
