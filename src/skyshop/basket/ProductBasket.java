package skyshop.basket;


import skyshop.product.Product;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ProductBasket {
    private final List <Product> products;


    public ProductBasket() {
        products = new LinkedList<>();

    }

    public void add(Product product) {
      if (product != null){
          products.add(product);
      }else {
          System.out.println("Нельзя добавить продукт null");
      }
    }

    public int totalBasket() {
        int result = 0;
        for (int i = 0; i < products.size(); i++) {
            result = result + products.get(i).getPrice();
        }
        return result;
    }

    public void printBasket() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
            return;
        }

        int specialCount = 0;
        for (int i = 0; i < products.size(); i++) {
            System.out.println(products.get(i).toString());
            if (products.get(i).isSpecial()){
                specialCount++;
            }
        }
        System.out.println("Итого: " + totalBasket() + " руб.");
        System.out.println("Количество специальных товаров " + specialCount);
    }

    public void printResultSearchName(String name){
       if (searchName(name)){
           System.out.println("Товар: " + name + " найден");
       }else {
           System.out.println("Товар: " + name + " не найден");
       }
    }

    boolean searchName(String name) {
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) return true;
        }
        return false;
    }

    public List <String> deletingProductByName(String name){
        List <String> deleteProducts = new LinkedList<>();
        Iterator<Product> iterator = products.iterator();
        while (iterator.hasNext()){
            Product product = iterator.next();
            if (product.getName().equalsIgnoreCase(name)){
                deleteProducts.add(product.getName());
                iterator.remove();
            }
        }
        return  deleteProducts;
    }

    public void clear(){
       products.clear();
        System.out.println("Корзина очищена");
    }

}
