package org.sid.j;

import org.junit.jupiter.api.Test;
import org.sid.j.model.Etudiant;
import org.sid.j.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@SpringBootApplication
public class SpringDataTp1ApplicationTests implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(SpringDataTp1ApplicationTests.class, args);
    }
    @Autowired
    EtudiantRepository etudiantRepository;
    @Override
    public void run(String... args) throws Exception {
        Etudiant et1=Etudiant.builder()
                .nom("Adnani")
                .prenom("Morad")
                .genre(Etudiant.Genre.Homme)
                .build();
        etudiantRepository.save(et1);

    }
}
