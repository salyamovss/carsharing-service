package car.carshering.impl.service;

import car.carshering.api.dto.CarDto;
import car.carshering.localization.service.LocalizedMessageService;

import org.junit.jupiter.api.Test;
import org.springframework.context.support.ResourceBundleMessageSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CarServiceTest {

    @Test
    void shouldReturnLocalizedStatusForRussianLocale() {
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setBasename("i18n/messages");
        messageSource.setDefaultEncoding("UTF-8");

        LocalizedMessageService localizedMessageService = new LocalizedMessageService(messageSource);
        CarService service = new CarService(localizedMessageService);
        CarDto car = service.getCar(1L, "ru");

        assertEquals("ДОСТУПЕН", car.status());
    }
}
