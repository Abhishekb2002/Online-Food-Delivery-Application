package com.FoodWebsite.Online_Food_Application.Model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Food {

  private long id;
  private String name;
  private String description;
  private double price;

  @ManyToOne
  private Category foodCategory;

  @Column(length = 1000)
  @ElementCollection
  private List<String> images;

  private Boolean available;

  @ManyToOne
  private RestaurantDto restaurant;

  private Boolean isVegetarian;
  private Boolean isSeasonal;

  @ManyToMany
  private List<IngredientsItems> ingredients = new ArrayList<>();

  private Date CreationDate;

}
