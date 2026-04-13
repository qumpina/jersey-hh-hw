package com.example.jersey_hh_hw.dao;

import com.example.jersey_hh_hw.dto.Advertisement;
import com.example.jersey_hh_hw.dto.AdvertisementStat;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Transactional
@Repository
public class AdvertisementDao {
  @PersistenceContext
  private EntityManager entityManager;


  public Set<Advertisement> GetAll() {
    return new HashSet<>(entityManager.createQuery("from Advertisement", Advertisement.class).getResultList());
  }

  public void saveNew(Advertisement advertisement) {
    entityManager.persist(advertisement);
  }

  public Optional<Advertisement> getBy(Integer id) {
    return Optional.ofNullable(
        entityManager.find(Advertisement.class, id)
    );
  }

  public Advertisement getByName(String name) {
    return
        entityManager.find(Advertisement.class, name)
    ;
  }

  public void deleteBy(Integer id) {
    entityManager.createQuery("delete from Advertisement a where a.id=:advertisementId").setParameter("advertisementId", id).executeUpdate();
  }
  public void deleteAll(){
    entityManager.createQuery("delete from Advertisement ").executeUpdate();
  }

  public AdvertisementStat getStat() {
    Long temp = entityManager.createQuery("select count(*) from Advertisement", Long.class).getSingleResult();
    return new AdvertisementStat(temp);
  }
}
