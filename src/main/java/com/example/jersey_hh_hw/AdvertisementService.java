package com.example.jersey_hh_hw;

import com.example.jersey_hh_hw.dao.AdvertisementDao;
import com.example.jersey_hh_hw.dto.Advertisement;
import com.example.jersey_hh_hw.dto.AdvertisementCreationDto;
import com.example.jersey_hh_hw.dto.AdvertisementStat;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Set;

@Component
@Transactional
public class AdvertisementService {
  private final AdvertisementDao advertisementDao;

  @Autowired
  public AdvertisementService(AdvertisementDao advertisementDao){
    this.advertisementDao=advertisementDao;
  }

  public AdvertisementStat getAdvertisementStat(){
    return advertisementDao.getStat();
  }

  public Set<Advertisement> getAllAd(){
    return advertisementDao.GetAll();
  }

  public Optional<Advertisement> getById(Integer id) {
    return advertisementDao.getBy(id);
  }

  public Advertisement addAdvertisement(AdvertisementCreationDto advertisementCreationDto){
    Advertisement advertisement = new Advertisement(advertisementCreationDto);
    advertisementDao.saveNew(advertisement);
    return advertisement;
  }

  public boolean deleteById(Integer id){
    if(advertisementDao.getBy(id).isPresent()){
      advertisementDao.deleteBy(id);
      return true;
    }
    return false;
  }
  public void deleteAll(){
    advertisementDao.deleteAll();
  }
}
