package com.directclothing.config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import com.directclothing.service.business.DirectClothing;
import com.directclothing.service.business.Product;
import com.directclothing.service.general.Address;
import com.directclothing.service.people.Customer;
import com.directclothing.service.people.OrderTaker;
import com.directclothing.service.people.Supplier;
import com.directclothing.service.people.WorkerThread;


@Configuration
@Import(ProductConfig.class)
public class PeopleConfig {

    private final Address billingAndShippingAddress = new Address();

    private final Product[] supplier1Products;
    private final Product[] supplier2Products;

    // Creating objects of supplier class
    private final Address supplierAddress1 = new Address("8751 Paseo de Roxas", 
                                            "9/F, Equitable Bank Tower", 
                                            "Makati", 
                                            1473, 
                                            "Metro Manila", 
                                            "Philippines");
    private final Address supplierAddress2 = new Address("551 Padre Faura St.", 
                                            "Ermita 1000", 
                                            "Manila", 
                                            2021, 
                                            "Metro Manila", 
                                            "Philippines");

    // 
    @Autowired
    public PeopleConfig(Product tshirt, Product pants, Product jacket, Product cardigan, Product skirt, Product polo, 
                        Product jeans, Product dress, Product shorts, Product blazer, Product sweater, Product leggings, 
                        Product overalls, Product trenchCoat, Product jumpsuit, Product hoodie, Product chinos, Product bomberJacket, 
                        Product turtleneck, Product wrapSkirt, Product henleyShirt, Product cargoPants, Product maxiDress, Product denimShorts, 
                        Product peacoat, Product fleeceSweater, Product joggers, Product dungarees, Product parkaCoat, Product romper) {

        // Distribute products evenly across two suppliers (15 products each)
        this.supplier1Products = new Product[] {
            tshirt, pants, jacket, cardigan, skirt, polo, 
            jeans, dress, shorts, blazer, sweater, leggings, 
            overalls, trenchCoat, jumpsuit
        };

        this.supplier2Products = new Product[] {
            hoodie, chinos, bomberJacket, turtleneck, wrapSkirt, henleyShirt, 
            cargoPants, maxiDress, denimShorts, peacoat, fleeceSweater, joggers, 
            dungarees, parkaCoat, romper
        };
    }
                                            
    @Bean
    public Supplier supplier1() {
        return new Supplier("Smith & Son, Inc.", supplierAddress1, "0937-436-2491", supplier1Products);
    }
    
    @Bean
    public Supplier supplier2() {
        return new Supplier("Specter Fabric, Inc.", supplierAddress2, "0925-214-6523", supplier2Products);
    }

    @Bean
    public Customer customer1() {
        return new Customer("Gabb Agot", "0915-3769-436", billingAndShippingAddress, billingAndShippingAddress);
    }

    
    private OrderTaker[] orderTakers = new OrderTaker[] {
        new OrderTaker("John Doe", "0987-654-3210", 623453),
        new OrderTaker("Jane Smith", "0912-345-6789", 732512)
    };

    @Autowired DirectClothing clothingSystem;

    @Bean
    public WorkerThread workerThread() {
        return new WorkerThread(clothingSystem, orderTakers);
    }

}