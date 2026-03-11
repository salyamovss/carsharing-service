package car.carshering.localization.service;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class LocalizedMessageService {

    private final MessageSource messageSource;

    public LocalizedMessageService(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    public String getMessage(String code, String localeCode) {
        Locale locale = Locale.forLanguageTag(localeCode);
        return messageSource.getMessage(code, null, locale);
    }
}
