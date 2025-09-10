package com.FoodWebsite.Online_Food_Application.Model;

import java.util.List;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class OrderItems {

  private long id;
  private Food food;
  private int quantity;
  private long totalprice;

  private List<String> ingredients;

}
