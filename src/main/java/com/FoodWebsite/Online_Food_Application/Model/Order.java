package com.FoodWebsite.Online_Food_Application.Model;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// @Lombok
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "orders")
public class Order {

  private long id;
  @ManyToOne

  private User customer;
  @JsonIgnore
  @ManyToOne
  private RestaurantDto restaurant;
  private long totalAmount;
  private String orderStatus;
  private Date createdAt;
  @ManyToOne
  private Address deliveryAddress;
  @OneToMany
  private List<OrderItems> items;
  private int totalItems;

  private int totalPrice;

}
