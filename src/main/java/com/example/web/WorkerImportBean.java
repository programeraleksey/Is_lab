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
        FacesContext context = FacesContext.getCurrentInstance();
        WorkerImportRow[] rows;

        try (InputStream input = file.getInputStream();
             Jsonb jsonb = JsonbBuilder.create()) {
            rows = jsonb.fromJson(input, WorkerImportRow[].class);
        } catch (JsonbException e) {
            context.addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR, "Ожидается JSON-массив работников", null));
            return null;
        } catch (Exception e) {
            context.addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR, ErrorMessages.describe(e), null));
            return null;
        }

        if (rows == null) {
            context.addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR, "Ожидается JSON-массив работников", null));
            return null;
        }

        try {
            int count = workerImportService.importWorkers(rows);
            context.addMessage(null, new FacesMessage("Добавлено работников: " + count));
            context.getExternalContext().getFlash().setKeepMessages(true);
            return "/pages/index?faces-redirect=true";
        } catch (BusinessException e) {
            context.addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR, e.getMessage(), null));
        } catch (RuntimeException e) {
            context.addMessage(null, new FacesMessage(
                    FacesMessage.SEVERITY_ERROR, ErrorMessages.describe(e), null));
        }
        return null;
    }
}