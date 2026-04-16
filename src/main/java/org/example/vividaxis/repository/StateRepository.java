package org.example.vividaxis.repository;

import org.example.vividaxis.entity.VividAxisState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StateRepository extends JpaRepository<VividAxisState, Long> {
}