package net.hind.bdccensetspring;

import net.hind.bdccensetspring.entities.Product;
import net.hind.bdccensetspring.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BdccEnsetSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(BdccEnsetSpringApplication.class, args);
    }

    @Bean
    public CommandLineRunner start(ProductRepository productRepository) {
        return args -> {
            productRepository.save(Product.builder().name("Computer").price(5400).quantity(12).build());
            productRepository.save(Product.builder().name("Printer").price(1200).quantity(11).build());
            productRepository.save(Product.builder().name("Smartphone").price(12000).quantity(33).build());

            productRepository.findAll().forEach(System.out::println);
        };
    }
}
