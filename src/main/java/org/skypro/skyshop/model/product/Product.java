package org.skypro.skyshop.model.product;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;
import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable {


    private  String productName;
    @JsonIgnore
    private String getOfTypeContent;

    private final UUID id ;

    public UUID getId() {
        return id;
    }

    public Product(String productName) throws IllegalArgumentException {
        this.id = UUID.randomUUID();
        if (productName.isBlank()) {
            throw new IllegalArgumentException("Название не может быть пустой строкой");
        } else {
            this.productName = productName;
        }
    }

    //Getters
    public String getProductName() {
        return this.productName;

    }

    public abstract double getProductPrice();

    public abstract boolean isSpecial();


    @Override
    public String searchTerm() {
        return productName;

    }


    @Override
    @JsonIgnore
    public String getOfTypeContent() {
        return "PRODUCT";
    }

    @Override
    public String toString() {
        return productName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(productName, product.productName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productName);
    }

}
