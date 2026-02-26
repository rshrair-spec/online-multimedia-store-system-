
package multimedia.store.system;
import controller.Storecontroller;
import view.Productview;

public class MultimediaStoreSystem {

    
    public static void main(String[] args) {
       System.out.println("Electornic Store using MVC Design pattern");
       Productview view=new Productview();
       Storecontroller controller=new Storecontroller(view);
       controller.displayproducts();
    }
    
}
