package com.example.jersey_hh_hw.dto;

import jakarta.persistence.*;

@Entity
@Table(name = "advertisements")
public class Advertisement {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "advertisementid")
  Integer id;
  @Column(name = "name")
  String name;
  @Column(name = "description")
  String description;
  @Column(name = "price")
  Integer price;

  public Advertisement(){
  }
  public Advertisement(String name,String description,Integer price){
    this.description=description;
    this.name=name;
    this.price=price;
  }
  public Advertisement(AdvertisementCreationDto advertisementCreationDto){
    this.description=advertisementCreationDto.description();
    this.name=advertisementCreationDto.name();
    this.price=advertisementCreationDto.price();
  }
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public Integer getPrice() {
    return price;
  }

  public void setPrice(Integer price) {
    this.price = price;
  }

  @Override
  public String toString() {
    return "Advertisement{" +
        "id=" + id +
        ", name='" + name + '\'' +
        ", description='" + description + '\'' +
        ", price=" + price +
        '}';
  }
}
