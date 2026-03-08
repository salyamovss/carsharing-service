package car.carshering.impl.service;

import car.carshering.api.dto.CarDto;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.ResourceBundleMessageSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CarServiceTest {

    @Test
    void shouldReturnLocalizedStatusForRussianLocale() {
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setBasename("i18n/messages");
        messageSource.setDefaultEncoding("UTF-8");

        CarService service = new CarService(messageSource);
        CarDto car = service.getCar(1L, "ru");

        assertEquals("ДОСТУПЕН", car.status());
    }
}
