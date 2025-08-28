package com.Pratyagra.InventoryService.Repositories;

import com.Pratyagra.InventoryService.Entities.InventoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Repository
public interface InventoryRepository extends JpaRepository<InventoryEntity, UUID> {

    @Query("Select i from InventoryEntity i where i.itemCode = :ItemName")
    public Optional<InventoryEntity> isItemAvailable(@Param("ItemName") String itemName);


    public Set<InventoryEntity> findByItemCodeIn(List<String>itemCodes);

    @Modifying
    @Transactional
    @Query("update InventoryEntity i set i.quantity=:updatedQuantity where i.itemCode = :itemCode")
    public void updateInventory(@Param("itemCode") String itemCode,@Param("updatedQuantity") BigDecimal quantity);


    @Modifying
    @Transactional
    @Query("delete from InventoryEntity i where i.itemCode=:itemCode")
    public void deleteInventoryEntity(@Param("itemCode") String itemCode);

}
