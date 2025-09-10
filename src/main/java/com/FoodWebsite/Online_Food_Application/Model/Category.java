package com.FoodWebsite.Online_Food_Application.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Category {

  private long id;
  private String name;
  @ManyToOne
  @JsonIgnore
  private Restaurant restaurant;

}
