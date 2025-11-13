package com.directclothing.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import com.directclothing.service.business.Catalog;
import com.directclothing.service.business.Item;
import com.directclothing.service.business.Product;
import com.directclothing.service.general.Date;


@Configuration
@Import(ProductConfig.class)
public class CatalogConfig {

    private final Item[] maleCatalogItems;
    private final Item[] femaleCatalogItems;
    private final Item[] summerCatalogItems;
    private final Item[] winterCatalogItems;

    // Constructor injection
    @Autowired
    public CatalogConfig(Product tshirt, Product pants, Product jacket, Product cardigan, 
                        Product skirt, Product polo, Product jeans, Product dress, 
                        Product shorts, Product blazer, Product sweater, Product leggings, 
                        Product overalls, Product trenchCoat, Product jumpsuit, Product hoodie, 
                        Product chinos, Product bomberJacket, Product turtleneck, Product wrapSkirt, 
                        Product henleyShirt, Product cargoPants, Product maxiDress, Product denimShorts, 
                        Product peacoat, Product fleeceSweater, Product joggers, Product dungarees, 
                        Product parkaCoat, Product romper) {

        this.maleCatalogItems = new Item[] {
            new Item(tshirt, 699.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(pants, 599.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(jacket, 1199.99, Catalog.Section.MONTHLY_SPECIAL, 20.00),
            new Item(polo, 749.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(jeans, 599.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(shorts, 399.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(blazer, 899.99, Catalog.Section.CLOSEOUT_ITEM, 25.00),
            new Item(sweater, 649.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(overalls, 699.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(hoodie, 439.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(chinos, 547.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(bomberJacket, 1199.99, Catalog.Section.MONTHLY_SPECIAL, 20.00),
            new Item(henleyShirt, 526.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(cargoPants, 599.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(denimShorts, 399.99, Catalog.Section.NORMAL_ITEM, 0.00)
        };
        
        this.femaleCatalogItems = new Item[] {
            new Item(cardigan, 799.99, Catalog.Section.MONTHLY_SPECIAL, 15.00),
            new Item(skirt, 499.99, Catalog.Section.CLOSEOUT_ITEM, 50.00),
            new Item(dress, 729.99, Catalog.Section.MONTHLY_SPECIAL, 10.00),
            new Item(leggings, 479.99, Catalog.Section.MONTHLY_SPECIAL, 15.00),
            new Item(trenchCoat, 1029.99, Catalog.Section.MONTHLY_SPECIAL, 20.00),
            new Item(jumpsuit, 859.99, Catalog.Section.CLOSEOUT_ITEM, 30.00),
            new Item(wrapSkirt, 461.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(turtleneck, 387.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(maxiDress, 729.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(peacoat, 899.99, Catalog.Section.CLOSEOUT_ITEM, 25.00),
            new Item(fleeceSweater, 649.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(joggers, 479.99f, Catalog.Section.NORMAL_ITEM, 0.00f),
            new Item(dungarees, 699.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(parkaCoat, 1029.99, Catalog.Section.MONTHLY_SPECIAL, 20.00),
            new Item(romper, 859.99, Catalog.Section.CLOSEOUT_ITEM, 30.00)
        };
    
        this.summerCatalogItems = new Item[] {
            new Item(tshirt, 699.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(pants, 599.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(jacket, 1199.99, Catalog.Section.MONTHLY_SPECIAL, 20.00),
            new Item(polo, 749.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(jeans, 599.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(shorts, 399.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(blazer, 899.99, Catalog.Section.CLOSEOUT_ITEM, 25.00),
            new Item(sweater, 649.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(overalls, 699.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(hoodie, 439.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(chinos, 547.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(bomberJacket, 1199.99, Catalog.Section.MONTHLY_SPECIAL, 20.00),
            new Item(henleyShirt, 526.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(cargoPants, 599.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(denimShorts, 399.99, Catalog.Section.NORMAL_ITEM, 0.00)
        };
        this.winterCatalogItems = new Item[] {
            new Item(cardigan, 799.99, Catalog.Section.MONTHLY_SPECIAL, 15.00),
            new Item(skirt, 499.99, Catalog.Section.CLOSEOUT_ITEM, 50.00),
            new Item(dress, 729.99, Catalog.Section.MONTHLY_SPECIAL, 10.00),
            new Item(leggings, 479.99, Catalog.Section.MONTHLY_SPECIAL, 15.00),
            new Item(trenchCoat, 1029.99, Catalog.Section.MONTHLY_SPECIAL, 20.00),
            new Item(jumpsuit, 859.99, Catalog.Section.CLOSEOUT_ITEM, 30.00),
            new Item(wrapSkirt, 461.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(turtleneck, 387.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(maxiDress, 729.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(peacoat, 899.99, Catalog.Section.CLOSEOUT_ITEM, 25.00),
            new Item(fleeceSweater, 649.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(joggers, 479.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(dungarees, 699.99, Catalog.Section.NORMAL_ITEM, 0.00),
            new Item(parkaCoat, 1029.99, Catalog.Section.MONTHLY_SPECIAL, 20.00),
            new Item(romper, 859.99, Catalog.Section.CLOSEOUT_ITEM, 30.00)
        };
    }

    @Bean
    public Catalog maleCatalog() {
        return new Catalog("The Maverick Collection", maleCatalogItems, Date.create(2024, 2, 14));
    }

    @Bean
    public Catalog femaleCatalog() {
        return new Catalog("Urban Empress Collection", femaleCatalogItems, Date.create(2024, 11, 27));
    }

    @Bean
    public Catalog summerCatalog() {
        return new Catalog("Tropical Vibes 2025", summerCatalogItems, Date.create(2025, 3, 7));
    }

    @Bean
    public Catalog winterCatalog() {
        return new Catalog("The Winter Edit 2025", winterCatalogItems, Date.create(2025, 11, 3));
    }
}
