package com.cncem.gestion.service;

import com.cncem.gestion.entity.GroupePedagogique;
import com.cncem.gestion.entity.Promotion;
import com.cncem.gestion.repository.GroupePedagogiqueRepository;
import com.cncem.gestion.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class GroupePedagogiqueService {

    private final GroupePedagogiqueRepository groupeRepo;
    private final PromotionRepository promotionRepo;

    public List<GroupePedagogique> findAll() {
        return groupeRepo.findAll();
    }

    public GroupePedagogique findById(Integer id) {
        return groupeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Groupe pédagogique introuvable : " + id));
    }

    public List<GroupePedagogique> findByPromotion(Integer idPromotion) {
        return groupeRepo.findByPromotion_IdPromotion(idPromotion);
    }

    public GroupePedagogique save(GroupePedagogique groupe) {
        if (groupe.getPromotion() != null && groupe.getPromotion().getIdPromotion() != null) {
            Promotion promotion = promotionRepo.findById(groupe.getPromotion().getIdPromotion())
                    .orElseThrow(() -> new RuntimeException("Promotion introuvable"));
            groupe.setPromotion(promotion);
        }
        return groupeRepo.save(groupe);
    }

    public GroupePedagogique update(Integer id, GroupePedagogique groupe) {
        GroupePedagogique existing = findById(id);
        existing.setLibelle(groupe.getLibelle());
        if (groupe.getPromotion() != null && groupe.getPromotion().getIdPromotion() != null) {
            Promotion promotion = promotionRepo.findById(groupe.getPromotion().getIdPromotion())
                    .orElseThrow(() -> new RuntimeException("Promotion introuvable"));
            existing.setPromotion(promotion);
        }
        return groupeRepo.save(existing);
    }

    public void delete(Integer id) {
        GroupePedagogique groupe = findById(id);
        groupeRepo.delete(groupe);
    }
}
