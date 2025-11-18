package com.Bankapp.repository;

import com.Bankapp.entity.AddBeneficiary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AddBeneficiaryRepository extends JpaRepository<AddBeneficiary, Long> {
    @Query("SELECT a FROM AddBeneficiary a WHERE a.userId= :userId")
    List<AddBeneficiary> findByUserId(@Param("userId") Long userId);
}
