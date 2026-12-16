package com.example.web;

import com.example.entity.ImportHistoryEntry;
import com.example.service.WorkerImportService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.List;

@Named
@RequestScoped
public class ImportHistoryBean {

    @Inject
    private WorkerImportService workerImportService;

    private List<ImportHistoryEntry> entries;

    @PostConstruct
    public void load() {
        entries = workerImportService.findVisibleHistory();
    }

    public List<ImportHistoryEntry> getEntries() {
        return entries;
    }
}