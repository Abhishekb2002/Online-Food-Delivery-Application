package com.FoodWebsite.Online_Food_Application.Model;

import java.util.ArrayList;
import java.util.List;

import com.FoodWebsite.Online_Food_Application.Enum.ROLE;

import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

  private long id;
  private String fullname;
  private String email;
  private String password;
  ROLE role;

  @ElementCollection
  private List<RestaurantDto> favorites = new ArrayList<>();

  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Address> Addresses = new ArrayList<>();

}
