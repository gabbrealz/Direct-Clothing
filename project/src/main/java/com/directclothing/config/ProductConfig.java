package com.directclothing.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.directclothing.service.business.Product;

@Configuration
public class ProductConfig {

    @Bean
    public Product tshirt() {
        return new Product("Medium-size, Cotton Fabric T-shirt", 439, "img/Cotton Fabric T-shirt.jpg");
    }

    @Bean
    public Product pants() {
        return new Product("Gray Slim Fit Khaki pants", 547, "img/Gray Slim Fit Khaki pants.jpg");
    }

    @Bean
    public Product jacket() {
        return new Product("Beige Oversized hoodie jacket", 401, "img/Beige Oversized hoodie jacket.webp");
    }

    @Bean
    public Product cardigan() {
        return new Product("Loose Knit Sweater Cardigan", 387, "img/Loose Knit Sweater Cardigan.jpg");
    }

    @Bean
    public Product skirt() {
        return new Product("Long Cotton Skirt Casual", 461, "img/Long Cotton Skirt Casual.jpg");
    }

    @Bean
    public Product polo() {
        return new Product("XL Beige Polo Shirt", 526, "img/XL Beige Polo Shirt.webp");
    }

    @Bean
    public Product jeans() {
        return new Product("Slim Fit Blue Jeans", 599, "img/Slim Fit Blue Jeans.jpg");
    }

    @Bean
    public Product dress() {
        return new Product("Floral Summer Dress", 729, "img/Floral Summer Dress.jpg");
    }

    @Bean
    public Product shorts() {
        return new Product("Casual Cotton Shorts", 399, "img/Casual Cotton Shorts.jpg");
    }

    @Bean
    public Product blazer() {
        return new Product("Formal Black Blazer", 899, "img/Formal Black Blazer.jpg");
    }

    @Bean
    public Product sweater() {
        return new Product("Wool Blend Sweater", 649, "img/Wool Blend Sweater.jpg");
    }

    @Bean
    public Product leggings() {
        return new Product("High Waist Leggings", 479, "img/High Waist Leggings.jpg");
    }

    @Bean
    public Product overalls() {
        return new Product("Denim Overalls", 699, "img/Denim Overalls.jpg");
    }

    @Bean
    public Product trenchCoat() {
        return new Product("Long Trench Coat", 1029, "img/Long Trench Coat.webp");
    }

    @Bean
    public Product jumpsuit() {
        return new Product("Elegant Black Jumpsuit", 859, "img/Elegant Black Jumpsuit.jpg");
    }

    @Bean
    public Product hoodie() {
        return new Product("Loose Fit Cotton Hoodie", 439, "img/Loose Fit Cotton Hoodie.jpg");
    }

    @Bean
    public Product chinos() {
        return new Product("Slim Fit Navy Chinos", 547, "img/Slim Fit Navy Chinos.jpg");
    }

    @Bean
    public Product bomberJacket() {
        return new Product("Black Bomber Jacket", 401, "img/Black Bomber Jacket.jpg");
    }

    @Bean
    public Product turtleneck() {
        return new Product("Ribbed Turtleneck Sweater", 387, "img/Ribbed Turtleneck Sweater.jpg");
    }

    @Bean
    public Product wrapSkirt() {
        return new Product("Wrap Midi Skirt", 461, "img/Wrap Midi Skirt.jpg");
    }

    @Bean
    public Product henleyShirt() {
        return new Product("Long Sleeve Henley Shirt", 526, "img/Long Sleeve Henley Shirt.jpg");
    }

    @Bean
    public Product cargoPants() {
        return new Product("Relaxed Fit Cargo Pants", 599, "img/Relaxed Fit Cargo Pants.jpg");
    }

    @Bean
    public Product maxiDress() {
        return new Product("Bohemian Maxi Dress", 729, "img/Bohemian Maxi Dress.jpg");
    }

    @Bean
    public Product denimShorts() {
        return new Product("High-Waisted Denim Shorts", 399, "img/High-Waisted Denim Shorts.jpg");
    }

    @Bean
    public Product peacoat() {
        return new Product("Wool Blend Peacoat", 899, "img/Wool Blend Peacoat.webp");
    }

    @Bean
    public Product fleeceSweater() {
        return new Product("Soft Fleece Pullover", 649, "img/Soft Fleece Pullover.jpg");
    }

    @Bean
    public Product joggers() {
        return new Product("Tapered Fit Joggers", 479, "img/Tapered Fit Joggers.webp");
    }

    @Bean
    public Product dungarees() {
        return new Product("Classic Denim Dungarees", 699, "img/Classic Denim Dungarees.jpg");
    }

    @Bean
    public Product parkaCoat() {
        return new Product("Waterproof Parka Coat", 1029, "img/Waterproof Parka Coat.jpg");
    }

    @Bean
    public Product romper() {
        return new Product("Casual Cotton Romper", 859, "img/Casual Cotton Romper.jpg");
    }
}