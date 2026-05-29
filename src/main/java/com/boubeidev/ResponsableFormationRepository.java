package com.boubeidev;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@Repository
public interface ResponsableFormationRepository extends JpaRepository<ResponsableFormation, Integer> {
}
