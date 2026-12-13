package shop.processing.model;

import lombok.Getter;
import lombok.AllArgsConstructor;

@Getter
@AllArgsConstructor
public abstract class Product {
    private final String name;
    private final double price;

    public abstract String getCategory();
}
