package com.example.jersey_hh_hw;

import com.example.jersey_hh_hw.dao.AdvertisementDao;
import com.example.jersey_hh_hw.dto.Advertisement;
import com.example.jersey_hh_hw.dto.AdvertisementCreationDto;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Path("/advertisement")
@Produces(MediaType.APPLICATION_JSON)
@Transactional
public class AdvertisementResource {
  private final AdvertisementDao advertisementDao;
  @Autowired
  public AdvertisementResource(AdvertisementDao advertisementDao){
    this.advertisementDao=advertisementDao;
  }
  @GET
  @Path("/stat")
  public String getAdvertisementStat(){
    return advertisementDao.getStat().toString();
  }
  @GET
  @Path("/board")
  public String getAllAd(){
    return advertisementDao.GetAll().toString();
  }
  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  public Advertisement addAdvertisement(AdvertisementCreationDto advertisementCreationDto){
     Advertisement advertisement = new Advertisement(advertisementCreationDto);
     advertisementDao.saveNew(advertisement);
     return advertisement;
  }
  @DELETE
  @Path("/{id}")
  public Optional<Advertisement> deleteById(@PathParam("id") Integer id){
      Optional<Advertisement> advertisement = advertisementDao.getBy(id);
      advertisementDao.deleteBy(id);
      return advertisement;
  }
  @DELETE
  public void deleteAll(){
    advertisementDao.deleteAll();
  }
}
