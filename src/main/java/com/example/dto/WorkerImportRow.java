package com.example.dto;

import com.example.entity.Color;
import com.example.entity.Country;
import com.example.entity.Position;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;

public class WorkerImportRow {
    public String name;
    public Float salary;
    public Integer rating;
    public LocalDate startDate;
    public CoordinatesRow coordinates;
    public Position position;
    public ZonedDateTime endDate;
    public OrganizationRow organization;
    public PersonRow person;

    public static class CoordinatesRow {
        public Float x;
        public Long y;
    }

    public static class OrganizationRow {
        public String fullName;
        public Integer annualTurnover;
        public Integer employeesCount;
        public Long rating;
        public AddressRow officialAddress;
    }

    public static class AddressRow {
        public String street;
        public LocationRow town;
    }

    public static class PersonRow {
        public Color eyeColor;
        public Color hairColor;
        public LocalDateTime birthday;
        public Country nationality;
        public LocationRow location;
    }

    public static class LocationRow {
        public String name;
        public Integer x;
        public Float y;
        public Long z;
    }
}