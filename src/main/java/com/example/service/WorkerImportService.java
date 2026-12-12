package com.example.service;

import com.example.dto.WorkerImportRow;
import com.example.entity.*;
import com.example.exception.InvalidOperationException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class WorkerImportService {

    @Inject
    private WorkerService workerService;

    @Transactional
    public int importWorkers(WorkerImportRow[] rows) {
        for (int i = 0; i < rows.length; i++) {
            Worker worker = toWorker(rows[i], i + 1);
            workerService.create(worker);
        }

        return rows.length;
    }

    private Worker toWorker(WorkerImportRow row, int recordNumber) {
        String prefix = "Запись №" + recordNumber + ". ";

        if (row == null) {
            throw new InvalidOperationException(prefix + "Ожидается объект работника");
        }
        if (row.name == null || row.salary == null || row.rating == null || row.startDate == null) {
            throw new InvalidOperationException(prefix + "Укажите имя, зарплату, рейтинг и дату начала");
        }

        Worker worker = new Worker();
        worker.setName(row.name);
        worker.setSalary(row.salary);
        worker.setRating(row.rating);
        worker.setStartDate(row.startDate);
        worker.setCoordinates(toCoordinates(row.coordinates, prefix));
        worker.setPosition(row.position);
        worker.setEndDate(row.endDate);
        worker.setOrganization(toOrganization(row.organization, prefix));
        worker.setPerson(toPerson(row.person, prefix));
        return worker;
    }

    private Coordinates toCoordinates(WorkerImportRow.CoordinatesRow row, String prefix) {
        if (row == null || row.x == null || row.y == null) {
            throw new InvalidOperationException(prefix + "Укажите обе координаты");
        }
        return new Coordinates(row.x, row.y);
    }

    private Organization toOrganization(WorkerImportRow.OrganizationRow row, String prefix) {
        if (row == null) {
            return null;
        }
        if (row.fullName == null || row.annualTurnover == null || row.rating == null) {
            throw new InvalidOperationException(prefix
                    + "Укажите название, оборот и рейтинг организации");
        }

        Address address = toAddress(row.officialAddress, prefix);
        return new Organization(address, row.annualTurnover, row.employeesCount,
                row.fullName, row.rating);
    }

    private Address toAddress(WorkerImportRow.AddressRow row, String prefix) {
        if (row == null) {
            return null;
        }
        if (row.street == null || row.town == null) {
            throw new InvalidOperationException(prefix
                    + "Укажите улицу и город официального адреса");
        }

        Location town = toLocation(row.town, prefix + "Город. ");
        return new Address(row.street, town);
    }

    private Person toPerson(WorkerImportRow.PersonRow row, String prefix) {
        if (row == null) {
            return null;
        }
        if (row.eyeColor == null) {
            throw new InvalidOperationException(prefix + "Укажите цвет глаз");
        }

        Location location = toLocation(row.location, prefix + "Местоположение. ");
        return new Person(row.eyeColor, row.hairColor, location, row.birthday, row.nationality);
    }

    private Location toLocation(WorkerImportRow.LocationRow row, String prefix) {
        if (row == null) {
            return null;
        }
        if (row.name == null || row.x == null || row.y == null || row.z == null) {
            throw new InvalidOperationException(prefix + "Укажите название и координаты X, Y, Z");
        }

        return new Location(row.x, row.y, row.z, row.name);
    }
}
