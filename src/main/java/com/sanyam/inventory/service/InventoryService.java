package com.sanyam.inventory.service;
import com.sanyam.inventory.exception.ResourceNotFoundException;
import com.sanyam.inventory.model.Product;
import com.sanyam.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class InventoryService {
 private final ProductRepository repo;
 public InventoryService(ProductRepository repo){this.repo=repo;}
 public List<Product> getAll(){return repo.findAll();}
 public Product getById(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Product not found: "+id));}
 public Product create(Product p){p.setId(null);return repo.save(p);}
 public Product update(Long id,Product p){
  Product old=getById(id); old.setName(p.getName()); old.setSku(p.getSku());
  old.setCategory(p.getCategory()); old.setPrice(p.getPrice());
  old.setQuantity(p.getQuantity()); old.setReorderLevel(p.getReorderLevel());
  return repo.save(old);
 }
 public void delete(Long id){repo.delete(getById(id));}
 public List<Product> search(String q){return repo.findByNameContainingIgnoreCaseOrCategoryContainingIgnoreCaseOrSkuContainingIgnoreCase(q,q,q);}
 public List<Product> lowStock(){return repo.findByQuantityLessThanEqual(5);}
 @Transactional public Product adjustStock(Long id,int change){
  Product p=getById(id);
  if(change==0) throw new IllegalArgumentException("Stock change cannot be zero");
  if(p.getQuantity()+change<0) throw new IllegalArgumentException("Insufficient stock. Available quantity: "+p.getQuantity());
  p.setQuantity(p.getQuantity()+change);
  return repo.save(p);
 }
}
