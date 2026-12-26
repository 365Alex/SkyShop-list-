package skyshop;

import skyshop.article.Article;
import skyshop.basket.ProductBasket;
import skyshop.discountedProduct.DiscountedProduct;
import skyshop.fixPriceProduct.FixPriceProduct;
import skyshop.product.Product;
import skyshop.search.BestResultNotFound;
import skyshop.search.SearchEngine;
import skyshop.searchable.Searchable;
import skyshop.simpleProduct.SimpleProduct;

import java.util.List;

public class App {
    public static void main(String[] args) {
        Product one = new DiscountedProduct("сыр", 260, 2);
        Product two = new SimpleProduct("макароны", 64);
        Product three = new DiscountedProduct("рыба", 210, 3);
        Product four = new FixPriceProduct("конфеты");
        Product five = new SimpleProduct("сыр", 320);
        Product six = new DiscountedProduct("сыр", 360, 5);
       ProductBasket basket = new ProductBasket();
       basket.add(one);
       basket.add(two);
       basket.add(three);
       basket.add(four);
       basket.printResultSearchName("сало");
        basket.add(five);
        basket.add(six);
        basket.printBasket();
        System.out.println();
        List<String> deletedCheese = basket.deletingProductByName("сыр");
        System.out.println("Удаленные продукты: " + deletedCheese);
        System.out.println();
        basket.printBasket();
        List<String> deletedCarrot = basket.deletingProductByName("морковь");
        if (deletedCarrot.isEmpty()) {
            System.out.println("Список пуст");
        }
        basket.printBasket();
        basket.clear();
        System.out.println();

        Article articleOne = new Article("Title", "text");
        Article articleTwo = new Article("Title", "text");
        Article articleThree = new Article("Title", "text");

        SearchEngine searchEngine = new SearchEngine(5);
        searchEngine.add(articleOne);
        searchEngine.add(articleTwo);
        searchEngine.add(articleThree);
        searchEngine.printSearchResult("text");
        searchEngine.printSearchResult("сыр");

        ProductBasket basketTwo = new ProductBasket();

        try {
            SimpleProduct productOne = new SimpleProduct("", 20);
            basketTwo.add(productOne);
        }catch (IllegalArgumentException e){
            System.out.println("Ошибка создания продукта " + e.getMessage());
        }

        SimpleProduct tea = null;

        try {
            tea  = new SimpleProduct("чай", 35);

        } catch (IllegalArgumentException e){
            System.out.println("ошибка создания SimpleProduct " + e.getMessage());
        }
        if (tea != null){
            System.out.println("Продукт успешно создан: " + tea.getName());
        }


        try {
            DiscountedProduct productTwo = new DiscountedProduct("мясо курицы", 0, -1);
            basketTwo.add(productTwo);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        SearchEngine searchOne = new SearchEngine(5);
        searchOne.add(new SimpleProduct("молоко 3,2%", 89));
        searchOne.add(new SimpleProduct("молоко 2,5%", 79));
        searchOne.add(new SimpleProduct("молоко обезжиренное", 69));
        searchOne.add(new SimpleProduct("молоко топленое 4%", 99));

        try {
            Searchable result = searchOne.searchForTheMostSuitableElement("молоко");
            System.out.println("найдено: " + result.getName());
        }catch (BestResultNotFound e){
            System.out.println("не найдено: " + e.getMessage());
        }

        try {
            Searchable result = searchOne.searchForTheMostSuitableElement("хлеб");
            System.out.println("Найдено: " + result.getName());
        }catch (BestResultNotFound e){
            System.out.println("Ошибка: " + e.getMessage());
        }

    }


}