package com.example.web.notifier;

import com.example.service.event.ImportHistoryChanged;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.event.TransactionPhase;
import jakarta.faces.push.Push;
import jakarta.faces.push.PushContext;
import jakarta.inject.Inject;

@ApplicationScoped
public class ImportHistoryPushNotifier {

    @Inject
    @Push(channel = "importHistory")
    private PushContext history;

    public void onImportHistoryChanged(@Observes(during = TransactionPhase.AFTER_SUCCESS) ImportHistoryChanged event) {
        history.send("updated");
    }
}