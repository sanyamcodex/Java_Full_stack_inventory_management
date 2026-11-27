package com.sanyam.inventory.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name="products")
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Column(nullable=false) private String name;
 @NotBlank @Column(nullable=false, unique=true) private String sku;
 @NotBlank @Column(nullable=false) private String category;
 @PositiveOrZero private double price;
 @PositiveOrZero private int quantity;
 @PositiveOrZero private int reorderLevel=5;
 private LocalDateTime updatedAt=LocalDateTime.now();

 public Product() {}
 public Product(String name,String sku,String category,double price,int quantity,int reorderLevel) {
  this.name=name; this.sku=sku; this.category=category; this.price=price;
  this.quantity=quantity; this.reorderLevel=reorderLevel;
 }
 @PreUpdate public void touch(){updatedAt=LocalDateTime.now();}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public String getSku(){return sku;} public void setSku(String v){sku=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public double getPrice(){return price;} public void setPrice(double v){price=v;}
 public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v;}
 public int getReorderLevel(){return reorderLevel;} public void setReorderLevel(int v){reorderLevel=v;}
 public LocalDateTime getUpdatedAt(){return updatedAt;}
}
