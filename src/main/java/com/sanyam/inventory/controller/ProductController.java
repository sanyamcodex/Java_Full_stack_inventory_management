package com.sanyam.inventory.controller;
import com.sanyam.inventory.model.Product;
import com.sanyam.inventory.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins="*")
public class ProductController {
 private final InventoryService service;
 public ProductController(InventoryService service){this.service=service;}
 @GetMapping public List<Product> all(){return service.getAll();}
 @GetMapping("/{id}") public Product one(@PathVariable Long id){return service.getById(id);}
 @PostMapping public ResponseEntity<Product> create(@Valid @RequestBody Product p){
  return ResponseEntity.status(HttpStatus.CREATED).body(service.create(p));
 }
 @PutMapping("/{id}") public Product update(@PathVariable Long id,@Valid @RequestBody Product p){return service.update(id,p);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){
  service.delete(id); return ResponseEntity.noContent().build();
 }
 @GetMapping("/search") public List<Product> search(@RequestParam String keyword){return service.search(keyword);}
 @GetMapping("/low-stock") public List<Product> lowStock(){return service.lowStock();}
 @PatchMapping("/{id}/stock") public Product adjustStock(@PathVariable Long id,@RequestParam int change){
  return service.adjustStock(id,change);
 }
}
