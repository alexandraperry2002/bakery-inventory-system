package com.example.demo.bootstrap;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (partRepository.count() == 0) {
            //5 Ingredients
            OutsourcedPart flour = new OutsourcedPart();
            flour.setName("Flour");
            flour.setPrice(5.99);
            flour.setInv(20);
            flour.setMinInv(1);
            flour.setMaxInv(40);
            flour.setCompanyName("General Mills");
            outsourcedPartRepository.save(flour);

            OutsourcedPart sugar = new OutsourcedPart();
            sugar.setName("Granulated Sugar");
            sugar.setPrice(4.99);
            sugar.setInv(20);
            sugar.setMinInv(1);
            sugar.setMaxInv(40);
            sugar.setCompanyName("Michigan Sugar Company");
            outsourcedPartRepository.save(sugar);

            OutsourcedPart brownSugar = new OutsourcedPart();
            brownSugar.setName("Brown Sugar");
            brownSugar.setPrice(9.99);
            brownSugar.setInv(15);
            brownSugar.setMinInv(1);
            brownSugar.setMaxInv(40);
            brownSugar.setCompanyName("Domino Company");
            outsourcedPartRepository.save(brownSugar);

            OutsourcedPart vanilla = new OutsourcedPart();
            vanilla.setName("Vanilla Extract");
            vanilla.setPrice(29.99);
            vanilla.setInv(6);
            vanilla.setMinInv(1);
            vanilla.setMaxInv(20);
            vanilla.setCompanyName("Nestle");
            outsourcedPartRepository.save(vanilla);

            OutsourcedPart sprinkles = new OutsourcedPart();
            sprinkles.setName("Cake Sprinkles");
            sprinkles.setPrice(2.99);
            sprinkles.setInv(5);
            sprinkles.setMinInv(1);
            sprinkles.setMaxInv(15);
            sprinkles.setCompanyName("American Sprinkles");
            outsourcedPartRepository.save(sprinkles);

        }


        if (productRepository.count() == 0) {
            //5 Baked Goods
            Product cheeseCake = new Product("Vanilla Cheesecake", 20.99, 5);
            productRepository.save(cheeseCake);
            Product muffin = new Product("American Sprinkles Muffin", 6.99, 7);
            productRepository.save(muffin);
            Product cookie = new Product("Chocolate Chip Cookie", 3.99, 11);
            productRepository.save(cookie);
            Product cupcake = new Product("Strawberry Cupcake", 4.99, 20);
            productRepository.save(cupcake);
            Product cinnamonRoll = new Product("Cinnamon Rolls", 9.99, 6);
            productRepository.save(cinnamonRoll);


            System.out.println("The inventory was added (ingredients + baked goods were empty).");
        }
        else {
            System.out.println("The inventory NOT added (database already has ingreditents/baked goods).");
        }

       /*
        OutsourcedPart o= new OutsourcedPart();
        o.setCompanyName("Western Governors University");
        o.setName("out test");
        o.setInv(5);
        o.setPrice(20.0);
        o.setId(100L);
        outsourcedPartRepository.save(o);
        OutsourcedPart thePart=null;
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            if(part.getName().equals("out test"))thePart=part;
        }

        System.out.println(thePart.getCompanyName());

        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            System.out.println(part.getName()+" "+part.getCompanyName());
        }

        /*
        Product bicycle= new Product("bicycle",100.0,15);
        Product unicycle= new Product("unicycle",100.0,15);
        productRepository.save(bicycle);
        productRepository.save(unicycle);

        */
        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());


    }
}
