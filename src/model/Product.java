package model;

import enums.Category;

import java.util.ArrayList;
import java.util.List;

public class Product {
    private  Long id;
    private String name;
    private int price;
    private Category category;
    private List<Characters>  character = new ArrayList<>();

    public Product(){}

    public Product(Long id, Category category, String name, List<Characters> character, int price) {
        this.id = id;
        this.category = category;
        this.name = name;
        this.character = character;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public List<Characters> getCharacter() {
        return character;
    }

    public void setCharacter(List<Characters> character) {
        this.character = character;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", category=" + category +
                ", character=" + character +
                '}';
    }
}
