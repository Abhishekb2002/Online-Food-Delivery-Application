package com.FoodWebsite.Online_Food_Application.Model;

import java.util.List;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Embeddable
@AllArgsConstructor
@NoArgsConstructor
public class RestaurantDto {

  private String title;
  List<String> images;
  private String description;
  private long id;

}
