package org.example.mini_projet_springboot_hymeleaf.repositories;

import org.example.mini_projet_springboot_hymeleaf.entities.Cours;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoursRepository extends JpaRepository<Cours, Long> {
}
