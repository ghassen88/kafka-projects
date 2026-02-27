package com.gh.repository;





import com.gh.model.ClientUnicite;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface permettant d'accéder à la base de données.
 */
public interface ClientUniciteRepository
        extends JpaRepository<ClientUnicite, Long> {
}