package com.jumbotail.shipping.config;

import com.jumbotail.shipping.entity.Customer;
import com.jumbotail.shipping.entity.Product;
import com.jumbotail.shipping.entity.Seller;
import com.jumbotail.shipping.entity.Warehouse;
import com.jumbotail.shipping.repository.CustomerRepository;
import com.jumbotail.shipping.repository.ProductRepository;
import com.jumbotail.shipping.repository.SellerRepository;
import com.jumbotail.shipping.repository.WarehouseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(
            CustomerRepository customerRepository,
            SellerRepository sellerRepository,
            ProductRepository productRepository,
            WarehouseRepository warehouseRepository
    ) {
        return args -> {
            if (customerRepository.count() > 0) {
                return;
            }

            Customer customer1 = new Customer();
            customer1.setName("Shree Kirana Store");
            customer1.setPhoneNumber("9847000000");
            customer1.setLatitude(11.232);
            customer1.setLongitude(23.445495);
            customer1.setServiceable(true);
            customerRepository.save(customer1);

            Customer customer2 = new Customer();
            customer2.setName("Andheri Mini Mart");
            customer2.setPhoneNumber("9101000000");
            customer2.setLatitude(17.232);
            customer2.setLongitude(33.445495);
            customer2.setServiceable(true);
            customerRepository.save(customer2);

            Customer customer3 = new Customer();
            customer3.setName("Remote Kirana");
            customer3.setPhoneNumber("7777000000");
            customer3.setLatitude(35.0);
            customer3.setLongitude(90.0);
            customer3.setServiceable(false);
            customerRepository.save(customer3);

            Seller seller1 = new Seller();
            seller1.setName("Nestle Seller");
            seller1.setPhoneNumber("8888000000");
            seller1.setLatitude(13.0827);
            seller1.setLongitude(80.2707);
            sellerRepository.save(seller1);

            Seller seller2 = new Seller();
            seller2.setName("Rice Seller");
            seller2.setPhoneNumber("9999000000");
            seller2.setLatitude(19.0760);
            seller2.setLongitude(72.8777);
            sellerRepository.save(seller2);

            Product p1 = new Product();
            p1.setName("Maggie 500g Packet");
            p1.setSellingPrice(BigDecimal.valueOf(10));
            p1.setWeightKg(0.5);
            p1.setLengthCm(10.0);
            p1.setWidthCm(10.0);
            p1.setHeightCm(10.0);
            p1.setSeller(seller1);
            productRepository.save(p1);

            Product p2 = new Product();
            p2.setName("Rice Bag 10Kg");
            p2.setSellingPrice(BigDecimal.valueOf(500));
            p2.setWeightKg(10.0);
            p2.setLengthCm(100.0);
            p2.setWidthCm(80.0);
            p2.setHeightCm(50.0);
            p2.setSeller(seller2);
            productRepository.save(p2);

            Product p3 = new Product();
            p3.setName("Sugar Bag 25Kg");
            p3.setSellingPrice(BigDecimal.valueOf(700));
            p3.setWeightKg(25.0);
            p3.setLengthCm(100.0);
            p3.setWidthCm(90.0);
            p3.setHeightCm(60.0);
            p3.setSeller(seller2);
            productRepository.save(p3);

            Warehouse wh1 = new Warehouse();
            wh1.setName("BLR_Warehouse");
            wh1.setLatitude(12.99999);
            wh1.setLongitude(77.923273);
            wh1.setActive(true);
            warehouseRepository.save(wh1);

            Warehouse wh2 = new Warehouse();
            wh2.setName("MUMB_Warehouse");
            wh2.setLatitude(18.99999);
            wh2.setLongitude(72.923273);
            wh2.setActive(true);
            warehouseRepository.save(wh2);
        };
    }
}
