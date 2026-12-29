package senla.internship;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import senla.internship.config.BaseConfig;
import senla.internship.controller.AppUserController;
import senla.internship.controller.BookingController;
import senla.internship.controller.RoomController;
import senla.internship.controller.UserCredentialsController;
import senla.internship.dto.request.AppUserRequest;
import senla.internship.dto.request.CreateBookingRequest;
import senla.internship.dto.request.RoomRequest;
import senla.internship.dto.request.UserCredentialsRequest;
import senla.internship.entity.RoomType;

import java.time.LocalTime;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Application {
    public static void main(String[] args) throws Exception {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(BaseConfig.class)) {

        }
    }
}