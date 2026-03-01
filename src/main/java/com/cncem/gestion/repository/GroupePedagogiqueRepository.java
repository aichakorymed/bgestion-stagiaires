package com.cncem.gestion.repository;

import com.cncem.gestion.entity.GroupePedagogique;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupePedagogiqueRepository extends JpaRepository<GroupePedagogique, Integer> {
    List<GroupePedagogique> findByPromotion_IdPromotion(Integer idPromotion);
    List<GroupePedagogique> findByLibelleContainingIgnoreCase(String libelle);
}