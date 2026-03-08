package car.carshering.api.contracts;

import car.carshering.api.dto.CarDto;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping("/api/v1/cars")
public interface CarApi {

    @GetMapping
    ResponseEntity<List<CarDto>> getCars();

    @GetMapping("/{locale}/{carId}")
    ResponseEntity<CarDto> getCarById(
            @PathVariable @NotBlank String locale,
            @PathVariable Long carId
    );
}
