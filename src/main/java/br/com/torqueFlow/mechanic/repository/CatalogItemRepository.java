package br.com.torqueFlow.mechanic.repository;

import br.com.torqueFlow.mechanic.domain.entity.CatalogItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CatalogItemRepository extends JpaRepository<CatalogItem, Long> {
    CatalogItem findByCode(String code);
}
