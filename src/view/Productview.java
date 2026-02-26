
package view;

import model.Product;
import java.util.List;

public class Productview {
    public void showProduct(List<Product>products){
        System.out.println("===product list===");
        for (Product p :products){
            System.out.println(p.getId()+"-"+p.getName()+"-$"+p.getPrice());
        }
    }
}
