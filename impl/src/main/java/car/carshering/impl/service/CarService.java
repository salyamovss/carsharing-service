package car.carshering.impl.service;

import car.carshering.api.dto.CarDto;
import car.carshering.localization.service.LocalizedMessageService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CarService {

    private static final Map<Long, String> CAR_MODELS = Map.of(
            1L, "Tesla Model 3",
            2L, "Toyota Corolla"
    );

    private final LocalizedMessageService localizedMessageService;

    public CarService(LocalizedMessageService localizedMessageService) {
        this.localizedMessageService = localizedMessageService;

    }

    public List<CarDto> getCars() {
        return CAR_MODELS.entrySet().stream()
                .map(entry -> new CarDto(entry.getKey(), entry.getValue(), "AVAILABLE"))
                .toList();
    }

    public CarDto getCar(Long carId, String localeCode) {
        String model = CAR_MODELS.getOrDefault(carId, "Unknown model");
        String status = localizedMessageService.getMessage("car.status.available", localeCode);

        return new CarDto(carId, model, status);
    }
}
