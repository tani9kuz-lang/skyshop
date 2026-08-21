package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;
import java.util.Optional;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> productStorage;
    private final Map<UUID, Article> articleStorage;

    public StorageService() {
        this.articleStorage = new HashMap<>();
        this.productStorage = new HashMap<>();

        fillStorageWithTestData();
    }

    public Collection<Product> getAllProducts() {
        return productStorage.values();
    }

    public Collection<Article> getAllArticle() {
        return articleStorage.values();
    }

    private void fillStorageWithTestData() {

        Product product1 = new SimpleProduct("Планшет", 23567);
        Product product2 = new SimpleProduct("Зарядное устройство", 1500);
        Product product3 = new SimpleProduct("Защитное стекло для планшета", 980);
        Product product4 = new SimpleProduct("Чехол для планшета", 1050);
        Product product5 = new SimpleProduct("Наушники безпроводные", 5900);
        Product product6 = new SimpleProduct("Мышка безпроводная", 678);
        Product product17 = new SimpleProduct("Планшет", 26567);

        productStorage.put(product1.getId(), product1);
        productStorage.put(product2.getId(), product2);
        productStorage.put(product3.getId(), product3);
        productStorage.put(product4.getId(), product4);
        productStorage.put(product5.getId(), product5);
        productStorage.put(product6.getId(), product6);
        productStorage.put(product17.getId(), product17);

        Article post1 = new Article("Сравнение iPhone 15 и iPhone 16", "Lorem ipsum dolor sit amet, consectetur Lorem ipsum dolor sit amet, consectetur Lorem ipsum dolor sit amet, consectetur Lorem ipsum dolor sit amet, consecteturadipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat.");
        Article post2 = new Article("Как выбрать наушники", "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat.");
        Article post3 = new Article("Планшет", "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat.");
        Article post4 = new Article("Обзор на iPhone 17 Pro", "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat.");

        articleStorage.put(post1.getId(), post1);
        articleStorage.put(post2.getId(), post2);
        articleStorage.put(post3.getId(), post3);
        articleStorage.put(post4.getId(), post4);
    }

    public Collection<Searchable> getAllSearchables() {
        Collection<Searchable> allSearchables = new ArrayList<>();

        allSearchables.addAll(productStorage.values());
        allSearchables.addAll(articleStorage.values());
        return allSearchables;
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(productStorage.get(id));
    }

}
