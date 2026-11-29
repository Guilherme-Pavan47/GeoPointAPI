
package br.edu.atitus.geopoint.services;

import br.edu.atitus.geopoint.dtos.PointRequest;
import br.edu.atitus.geopoint.entities.PointEntity;
import br.edu.atitus.geopoint.repositories.PointRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

public class PointService {

    private final PointRepository repository;

    public PointService(PointRepository repository) {
        this.repository = repository;
    }

    public PointEntity insert(PointRequest pointRequest) {
        PointEntity point = preparePoint(pointRequest);
        point.setId(UUID.randomUUID());
        return repository.insert(point);
    }

    public List<PointEntity> findAll() {
        return repository.findAll();
    }

    public PointEntity findById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "Ponto não localizado com o ID: " + id));
    }

    public PointEntity update(UUID id, PointRequest pointRequest) {
        findById(id);

        PointEntity point = preparePoint(pointRequest);
        point.setId(id);

        return repository.update(point);
    }

    public void deleteById(UUID id) {
        findById(id);

        if (!repository.deleteById(id)) {
            throw new NoSuchElementException(
                    "Ponto não localizado com o ID: " + id);
        }
    }

    private PointEntity preparePoint(PointRequest request) {

        if (request == null) {
            throw new IllegalArgumentException("Objeto nulo");
        }

        if (request.name() == null || request.name().isBlank()) {
            throw new IllegalArgumentException("Nome inválido");
        }

        String name = request.name().trim();

        if (name.length() > 100) {
            throw new IllegalArgumentException(
                    "Nome deve possuir no máximo 100 caracteres");
        }

        String description = request.description() == null
                ? null : request.description().trim();

        if (description != null && description.length() > 255) {
            throw new IllegalArgumentException(
                    "Descrição deve possuir no máximo 255 caracteres");
        }

        if (request.latitude() == null
                || request.latitude().compareTo(BigDecimal.valueOf(-90)) < 0
                || request.latitude().compareTo(BigDecimal.valueOf(90)) > 0) {
            throw new IllegalArgumentException(
                    "Latitude inválida - Intervalo aceito: -90 a 90");
        }

        if (request.longitude() == null
                || request.longitude().compareTo(BigDecimal.valueOf(-180)) < 0
                || request.longitude().compareTo(BigDecimal.valueOf(180)) > 0) {
            throw new IllegalArgumentException(
                    "Longitude inválida - Intervalo aceito: -180 a 180");
        }

        PointEntity point = new PointEntity();

        point.setName(name);
        point.setDescription(description);
        point.setLatitude(request.latitude()
                .setScale(7, RoundingMode.HALF_UP));
        point.setLongitude(request.longitude()
                .setScale(7, RoundingMode.HALF_UP));

        return point;
    }
}
