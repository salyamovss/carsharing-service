package car.carshering.impl.service;

import car.carshering.api.dto.CarDto;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class CarService {

    private static final Map<Long, String> CAR_MODELS = Map.of(
            1L, "Tesla Model 3",
            2L, "Toyota Corolla"
    );

    private final MessageSource messageSource;

    public CarService(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    public List<CarDto> getCars() {
        return CAR_MODELS.entrySet().stream()
                .map(entry -> new CarDto(entry.getKey(), entry.getValue(), "AVAILABLE"))
                .toList();
    }

    public CarDto getCar(Long carId, String localeCode) {
        String model = CAR_MODELS.getOrDefault(carId, "Unknown model");
        Locale locale = Locale.forLanguageTag(localeCode);
        String status = messageSource.getMessage("car.status.available", null, locale);
        return new CarDto(carId, model, status);
    }
}
