package com.example.service;

import com.example.entity.Coordinates;
import com.example.exception.InvalidOperationException;
import com.example.repository.BaseRepository;
import com.example.repository.CoordinatesRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.math.BigDecimal;

@ApplicationScoped
public class CoordinatesService extends BaseService<Coordinates, Long> {
    @Inject
    private CoordinatesRepository repo;

    @Override
    protected BaseRepository<Coordinates, Long> repository() {
        return repo;
    }

    @Override
    protected String entityName() {
        return "Координаты";
    }

    @Override
    protected void check(Coordinates coordinates) {
        ensureNotUsed(coordinates, repo.countWorkers(coordinates), "работники");
    }

    public void checkUniqueMult(Coordinates candidate) {
        BigDecimal product = calcMult(candidate);

        for (Coordinates existing : repo.findAll()) {
            BigDecimal existingProduct = calcMult(existing);
            if (existingProduct.compareTo(product) == 0) {
                throw new InvalidOperationException(
                        "Координаты с произведением " + product + " уже существуют");
            }
        }
    }

    private static BigDecimal calcMult(Coordinates coordinates) {
        Float x = coordinates.getX();
        Long y = coordinates.getY();

        if (x == null || y == null) {
            throw new InvalidOperationException("Укажи обе координаты: X и Y");
        }
        if (!Float.isFinite(x)) {
            throw new InvalidOperationException("X должен быть конечным числом");
        }

        return new BigDecimal(Float.toString(x))
                .multiply(BigDecimal.valueOf(y));
    }
}
