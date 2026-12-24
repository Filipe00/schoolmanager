package com.projects.schoolmanager.repositories;

import com.projects.schoolmanager.entities.AlunoMateriaTurma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AlunoMateriaTurmaRepository extends JpaRepository<AlunoMateriaTurma, UUID> {
}
