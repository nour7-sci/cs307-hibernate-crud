package org.example.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Entity
@Table(name = "categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Category {

  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cat_gen")
  @SequenceGenerator(name = "cat_gen", sequenceName = "cat_seq")
  private Integer id;

  @Column(name = "name", length = 50, nullable = false)
  private String name;

  public  Category(String name){
    this.name = name;
  }
}
