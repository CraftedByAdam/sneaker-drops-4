package com.pluralsight.sneakerdrops;

import com.pluralsight.sneakerdrops.data.BrandRepository;
import com.pluralsight.sneakerdrops.data.SneakerRepository;
import com.pluralsight.sneakerdrops.models.Brand;
import com.pluralsight.sneakerdrops.models.Sneaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class StartupRunner implements CommandLineRunner {

    private final BrandRepository brandRepository;
    private final SneakerRepository sneakerRepository;

    @Autowired
    public StartupRunner(BrandRepository brandRepository, SneakerRepository sneakerRepository) {
        this.brandRepository = brandRepository;
        this.sneakerRepository = sneakerRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        seedData();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n===Sneaker Drops===");
            System.out.println("1)List all shoes");
            System.out.println("0)Quit");
            System.out.print("Choose: ");
            switch (scanner.nextLine()) {
                case "1" -> listSneakers();
                case "0" -> running = false;
                default -> System.out.println("Invalid input");
            }
        }
    }

    private void listSneakers() {
        System.out.println("---" +  sneakerRepository.count() + " Sneakers---");
        for (Sneaker s : sneakerRepository.findAll()) {
            System.out.println(s.getId() + " - " + s.getModel() + "(" + s.getPrice() + ")");
        }
    }

    private void seedData() {
        if (brandRepository.count() == 0) {
            brandRepository.save(new Brand("Nike"));
            brandRepository.save(new Brand("Adidas"));
            brandRepository.save(new Brand("New Balance"));
            brandRepository.save(new Brand("Puma"));
            brandRepository.save(new Brand("Asics"));
        }
        if (sneakerRepository.count() == 0) {
            sneakerRepository.save(new Sneaker("Moon Shoe", 105, 1972));
            sneakerRepository.save(new Sneaker("Super Star", 50, 1970));
            sneakerRepository.save(new Sneaker("Track Star", 15, 1961));
            sneakerRepository.save(new Sneaker("Atom", 55, 1950));
            sneakerRepository.save(new Sneaker("Kihachiro Onitsuka", 30, 1950));
        }
    }
}
