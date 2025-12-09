package com.ecc.apimor.repository;

import com.ecc.apimor.model.RimmCmp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RimmCmpRepository  extends JpaRepository<RimmCmp, String> {
}
