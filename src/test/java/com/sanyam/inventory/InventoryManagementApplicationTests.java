package com.sanyam.inventory;
import com.sanyam.inventory.model.Product;
import com.sanyam.inventory.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class InventoryManagementApplicationTests {
 @Autowired ProductRepository repository;
 @Test void contextLoads(){assertNotNull(repository);}
 @Test void productCanBeSavedAndRetrieved(){
  Product p=repository.save(new Product("Test Mouse","TEST-M-01","Accessories",599,12,5));
  assertNotNull(p.getId());
  assertEquals("Test Mouse",repository.findById(p.getId()).orElseThrow().getName());
 }
}
