package com.example.web;

import com.example.exception.BusinessException;
import com.example.service.WorkerImportService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.Part;
import com.example.dto.WorkerImportRow;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.json.bind.JsonbException;

import java.io.InputStream;

@Named
@RequestScoped
public class WorkerImportBean {

    @Inject
    private WorkerImportService workerImportService;

    private Part file;

    public Part getFile() {
        return file;
    }

    public void setFile(Part file) {
        this.file = file;
    }

    public String upload() {
        WorkerImportRow[] rows;
        int count;

        try (InputStream input = file.getInputStream();
             Jsonb jsonb = JsonbBuilder.create()) {
            rows = jsonb.fromJson(input, WorkerImportRow[].class);
        } catch (JsonbException e) {
            return failImport("Ожидается JSON-массив работников");
        } catch (Exception e) {
            return failImport(ErrorMessages.describe(e));
        }

        if (rows == null) {
            return failImport("Ожидается JSON-массив работников");
        }

        try {
            count = workerImportService.importWorkers(rows);
        } catch (BusinessException e) {
            return failImport(e.getMessage());
        } catch (RuntimeException e) {
            return failImport(ErrorMessages.describe(e));
        }
        FacesContext context = FacesContext.getCurrentInstance();
        context.addMessage(null, new FacesMessage("Добавлено работников: " + count));
        context.getExternalContext().getFlash().setKeepMessages(true);
        return "/pages/index?faces-redirect=true";
    }

    private String failImport(String message) {
        FacesContext context = FacesContext.getCurrentInstance();
        context.addMessage(null, new FacesMessage(
                FacesMessage.SEVERITY_ERROR, message, null));

        try {
            workerImportService.recordFailedImport();
        } catch (RuntimeException e) {
            ErrorMessages.describe(e);
            context.addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR, "Не удалось записать ошибку в историю", null));
        }

        return null;
    }
}