
package controller;
import model.Product;
import view.Productview;
import java.util.ArrayList;
import java.util.List;

public class Storecontroller {
    private List<Product>products=new ArrayList<>();
    private Productview view;
    public Storecontroller(Productview view){
        this.view=view;
        products.add(new Product(1,"laptop",800));
        products.add(new Product(2,"phone",500));
    }
    public void displayproducts(){
        view.showProduct(products);
    }
}
