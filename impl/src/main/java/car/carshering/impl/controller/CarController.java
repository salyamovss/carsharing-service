package car.carshering.impl.controller;

import car.carshering.api.contracts.CarApi;
import car.carshering.api.dto.CarDto;
import car.carshering.impl.service.CarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CarController implements CarApi {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @Override
    public ResponseEntity<List<CarDto>> getCars() {
        return ResponseEntity.ok(carService.getCars());
    }

    @Override
    public ResponseEntity<CarDto> getCarById(String locale, Long carId) {
        return ResponseEntity.ok(carService.getCar(carId, locale));
    }
}
