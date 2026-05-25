package ru.semenovpn.agent007.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.semenovpn.agent007.model.LoadedDocument;

@Repository
public interface DocumentRepository extends JpaRepository<LoadedDocument, Long> {
    boolean existsByFilenameAndContentHash(String fileName, String contentHash);
}
