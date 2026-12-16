package com.example.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "import_history")
public class ImportHistoryEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    @Positive(message = "Значение поля должно быть больше 0")
    Long id;

    @Column(name = "username", nullable = false)
    String username;

    @Column(name = "successful", nullable = false)
    boolean successful;

    @Column(name = "worker_count", nullable = true)
    Integer workerCount;

    protected ImportHistoryEntry() {
    }

    public ImportHistoryEntry(String username, boolean successful, Integer workerCount) {
        this.username = username;
        this.successful = successful;
        this.workerCount = workerCount;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public Integer getWorkerCount() {
        return workerCount;
    }
}
