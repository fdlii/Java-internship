package senla.internship;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import senla.internship.config.BaseConfig;
import senla.internship.controller.AppUserController;
import senla.internship.controller.BookingController;
import senla.internship.controller.RoomController;
import senla.internship.controller.SubscriptionController;
import senla.internship.controller.UserCredentialsController;
import senla.internship.controller.UserSubscriptionController;
import senla.internship.dto.request.AppUserRequest;
import senla.internship.dto.request.CreateBookingRequest;
import senla.internship.dto.request.CreateUserSubscriptionRequest;
import senla.internship.dto.request.RoomRequest;
import senla.internship.dto.request.SubscriptionRequest;
import senla.internship.dto.request.UpdateBookingRequest;
import senla.internship.dto.request.UpdateUserSubscriptionRequest;
import senla.internship.dto.request.UserCredentialsRequest;
import senla.internship.entity.BookingStatus;
import senla.internship.entity.RoomType;

import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.List;

public class Application {
    public static void main(String[] args) throws Exception {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(BaseConfig.class)) {

        }
    }
}
