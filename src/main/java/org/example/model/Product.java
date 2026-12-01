package org.example.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Product {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "prod_gen")
  @SequenceGenerator(name = "prod_gen", sequenceName = "prod_seq")
  private Integer id;

  @Column(name = "name", length = 100, nullable = false)
  private String name;

  @Column(name = "price", nullable = false)
  private double price;

  @ToString.Exclude
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "category_id")
  private Category category;

  public Product (String name, double price, Category category){
    this.name = name;
    this.category = category;
    this.price = price;
  }
}
