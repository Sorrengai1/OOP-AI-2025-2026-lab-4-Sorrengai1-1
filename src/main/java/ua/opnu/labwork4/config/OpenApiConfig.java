package ua.opnu.labwork4.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Система керування бронюванням коворкінгів")
                        .version("1.0.0")
                        .description(
                                "Backend-сервіс для управління системою бронювання робочих місць у коворкінг-просторах. " +
                                        "Система забезпечує зберігання та обробку інформації про коворкінги, робочі місця, " +
                                        "користувачів та бронювання. Користувачі мають можливість переглядати доступні " +
                                        "робочі місця, створювати бронювання на певний час, змінювати або скасовувати їх. " +
                                        "Один користувач може створювати багато бронювань, а одне робоче місце може " +
                                        "бронюватися різними користувачами у різний час. Робочі місця можуть належати " +
                                        "до кількох типів (open space, private office, meeting room). " +
                                        "Технології: Spring Boot 4, PostgreSQL, Java Spring, DTO, валідація, " +
                                        "глобальна обробка помилок, Springdoc OpenAPI (Swagger) для документації.\n\n" +
                                        "Контакт: 9242104@stud.op.edu.ua" )
                        .contact(new Contact()
                                .name("Кафедра комп'ютерних наук, Національний університет «Одеська політехніка»")
                                .email("9242104@stud.op.edu.ua")
                        )
                );
    }
}