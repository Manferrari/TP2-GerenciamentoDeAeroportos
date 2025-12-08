package com.example.api_aeroportos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.api_aeroportos.model.Aeroporto;

public interface AeroportoRepository extends JpaRepository<Aeroporto, Long> {

}
