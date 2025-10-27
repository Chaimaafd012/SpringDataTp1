package org.sid.j.repository;

import org.sid.j.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

@RepositoryRestResource(path="etudiants")
public interface EtudiantRepository extends JpaRepository<Etudiant,Long> {
}
