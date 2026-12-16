package com.example.repository;

import com.example.entity.ImportHistoryEntry;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class ImportHistoryRepository extends BaseRepository<ImportHistoryEntry, Long> {

    public ImportHistoryRepository() {
        super(ImportHistoryEntry.class);
    }

    public List<ImportHistoryEntry> findByUsername(String username) {
        return em.createQuery("""
            SELECT h FROM ImportHistoryEntry h
            WHERE h.username = :username
            ORDER BY h.id
            """, ImportHistoryEntry.class)
                .setParameter("username", username)
                .getResultList();
    }
}