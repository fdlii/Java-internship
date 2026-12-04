package senla.internship;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import senla.internship.config.BaseConfig;
import senla.internship.config.ObjectMapperConfig;
import senla.internship.controller.AppUserController;
import senla.internship.controller.BookingController;
import senla.internship.controller.RoomController;
import senla.internship.controller.SubscriptionController;
import senla.internship.controller.UserCredentialsController;
import senla.internship.controller.UserSubscriptionController;
import senla.internship.dto.request.AppUserRequestDTO;
import senla.internship.dto.request.CreateBookingRequestDTO;
import senla.internship.dto.request.CreateUserSubscriptionRequestDTO;
import senla.internship.dto.request.RoomRequestDTO;
import senla.internship.dto.request.SubscriptionRequestDTO;
import senla.internship.dto.request.UpdateBookingRequestDTO;
import senla.internship.dto.request.UpdateUserSubscriptionRequestDTO;
import senla.internship.dto.request.UserCredentialsRequestDTO;
import senla.internship.entity.BookingStatus;
import senla.internship.entity.RoomType;

import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.List;

public class Application {
    public static void main(String[] args) throws Exception {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(BaseConfig.class)) {
            UserCredentialsController userCredentialsController = context.getBean(UserCredentialsController.class);
            SubscriptionController subscriptionController = context.getBean(SubscriptionController.class);
            AppUserController appUserController = context.getBean(AppUserController.class);
            RoomController roomController = context.getBean(RoomController.class);
            UserSubscriptionController userSubscriptionController = context.getBean(UserSubscriptionController.class);
            BookingController bookingController = context.getBean(BookingController.class);

            System.out.println("========== UserCredentials ==========");
            long userCredentialsId1 = userCredentialsController.createUserCredentials(
                    UserCredentialsRequestDTO.builder()
                            .login("john.doe")
                            .password("password1")
                            .role("USER")
                            .build());
            long userCredentialsId2 = userCredentialsController.createUserCredentials(
                    UserCredentialsRequestDTO.builder()
                            .login("jane.doe")
                            .password("password2")
                            .role("USER")
                            .build());
            System.out.println("Created UserCredentials ids: " + userCredentialsId1 + ", " + userCredentialsId2);

            System.out.println("UserCredentials #1 after creation:");
            System.out.println(userCredentialsController.findUserCredentialsById(userCredentialsId1));

            userCredentialsController.deleteUserCredentials(userCredentialsId2);

            userCredentialsController.updateUserCredentials(userCredentialsId1,
                    UserCredentialsRequestDTO.builder()
                            .login("john.doe.updated")
                            .password("updated_password1")
                            .role("ADMIN")
                            .build());

            System.out.println("UserCredentials #1 after update:");
            System.out.println(userCredentialsController.findUserCredentialsById(userCredentialsId1));

            System.out.println("========== Subscription ==========");
            long subscriptionId1 = subscriptionController.createSubscription(
                    SubscriptionRequestDTO.builder()
                            .name("Basic")
                            .cost(99.99)
                            .discount(0.05)
                            .build());
            long subscriptionId2 = subscriptionController.createSubscription(
                    SubscriptionRequestDTO.builder()
                            .name("Premium")
                            .cost(199.99)
                            .discount(0.1)
                            .build());
            System.out.println("Created Subscription ids: " + subscriptionId1 + ", " + subscriptionId2);

            System.out.println("Subscription #1 after creation:");
            System.out.println(subscriptionController.findSubscriptionById(subscriptionId1));

            subscriptionController.deleteSubscription(subscriptionId2);

            subscriptionController.updateSubscription(subscriptionId1,
                    SubscriptionRequestDTO.builder()
                            .name("Basic Updated")
                            .cost(149.99)
                            .discount(0.25)
                            .build());

            System.out.println("Subscription #1 after update:");
            System.out.println(subscriptionController.findSubscriptionById(subscriptionId1));

            System.out.println("========== AppUser ==========");
            long appUserId1 = appUserController.createAppUser(
                    AppUserRequestDTO.builder()
                            .userCredentialsId(userCredentialsId1)
                            .firstName("John")
                            .middleName("Michael")
                            .lastName("Doe")
                            .email("john.doe@example.com")
                            .phone("+375291111111")
                            .build());
            long appUserId2 = appUserController.createAppUser(
                    AppUserRequestDTO.builder()
                            .userCredentialsId(userCredentialsId1)
                            .firstName("Jane")
                            .middleName("Ann")
                            .lastName("Doe")
                            .email("jane.doe@example.com")
                            .phone("+375292222222")
                            .build());
            System.out.println("Created AppUser ids: " + appUserId1 + ", " + appUserId2);

            System.out.println("AppUser #1 after creation:");
            System.out.println(appUserController.findAppUserById(appUserId1));

            appUserController.deleteAppUser(appUserId2);

            appUserController.updateAppUser(appUserId1,
                    AppUserRequestDTO.builder()
                            .userCredentialsId(userCredentialsId1)
                            .firstName("Johnathan")
                            .middleName("Michael")
                            .lastName("Doe-Smith")
                            .email("johnathan.doe@example.com")
                            .phone("+375293333333")
                            .build());

            System.out.println("AppUser #1 after update:");
            System.out.println(appUserController.findAppUserById(appUserId1));

            System.out.println("========== Room ==========");
            long roomId1 = roomController.createRoom(
                    RoomRequestDTO.builder()
                            .code("A-101")
                            .name("Meeting Room A")
                            .floor((short) 1)
                            .capacity((short) 4)
                            .bufferMinutes((short) 15)
                            .opensAt(LocalTime.of(9, 0))
                            .closesAt(LocalTime.of(21, 0))
                            .type(RoomType.PARTIAL)
                            .hoursSeatCost(100.0)
                            .equipment(List.of("projector", "whiteboard"))
                            .build());
            long roomId2 = roomController.createRoom(
                    RoomRequestDTO.builder()
                            .code("B-202")
                            .name("Conference Hall B")
                            .floor((short) 2)
                            .capacity((short) 10)
                            .bufferMinutes((short) 30)
                            .opensAt(LocalTime.of(8, 0))
                            .closesAt(LocalTime.of(22, 0))
                            .type(RoomType.FULL)
                            .hoursSeatCost(250.0)
                            .equipment(List.of("projector", "sound system", "whiteboard"))
                            .build());
            System.out.println("Created Room ids: " + roomId1 + ", " + roomId2);

            System.out.println("Room #1 after creation:");
            System.out.println(roomController.findRoomById(roomId1));

            roomController.deleteRoom(roomId2);

            roomController.updateRoom(roomId1,
                    RoomRequestDTO.builder()
                            .code("A-102")
                            .name("Meeting Room A Updated")
                            .floor((short) 3)
                            .capacity((short) 6)
                            .bufferMinutes((short) 20)
                            .opensAt(LocalTime.of(10, 0))
                            .closesAt(LocalTime.of(20, 0))
                            .type(RoomType.PARTIAL)
                            .hoursSeatCost(150.0)
                            .equipment(List.of("projector", "whiteboard", "video call kit"))
                            .build());

            System.out.println("Room #1 after update:");
            System.out.println(roomController.findRoomById(roomId1));

            System.out.println("========== UserSubscription ==========");
            long userSubscriptionId1 = userSubscriptionController.createUserSubscription(
                    CreateUserSubscriptionRequestDTO.builder()
                            .appUserId(appUserId1)
                            .subscriptionId(subscriptionId1)
                            .numberOfMonth((short) 6)
                            .build());
            long userSubscriptionId2 = userSubscriptionController.createUserSubscription(
                    CreateUserSubscriptionRequestDTO.builder()
                            .appUserId(appUserId1)
                            .subscriptionId(subscriptionId1)
                            .numberOfMonth((short) 12)
                            .build());
            System.out.println("Created UserSubscription ids: " + userSubscriptionId1 + ", " + userSubscriptionId2);

            System.out.println("UserSubscription #1 after creation:");
            System.out.println(userSubscriptionController.findUserSubscriptionById(userSubscriptionId1));

            userSubscriptionController.deleteUserSubscription(userSubscriptionId2);

            userSubscriptionController.updateUserSubscription(userSubscriptionId1,
                    UpdateUserSubscriptionRequestDTO.builder()
                            .startsAt(ZonedDateTime.now().plusDays(1))
                            .expiresAt(ZonedDateTime.now().plusMonths(12))
                            .finalCost(999.99)
                            .finalDiscount(0.5)
                            .build());

            System.out.println("UserSubscription #1 after update:");
            System.out.println(userSubscriptionController.findUserSubscriptionById(userSubscriptionId1));

            System.out.println("========== Booking ==========");
            long bookingId1 = bookingController.createBooking(
                    CreateBookingRequestDTO.builder()
                            .appUserId(appUserId1)
                            .roomId(roomId1)
                            .numberOfHours((short) 3)
                            .capacity((short) 2)
                            .build());
            long bookingId2 = bookingController.createBooking(
                    CreateBookingRequestDTO.builder()
                            .appUserId(appUserId1)
                            .roomId(roomId1)
                            .numberOfHours((short) 5)
                            .capacity((short) 3)
                            .build());
            System.out.println("Created Booking ids: " + bookingId1 + ", " + bookingId2);

            System.out.println("Booking #1 after creation:");
            System.out.println(bookingController.findBookingById(bookingId1));

            bookingController.deleteBooking(bookingId2);

            bookingController.updateBooking(bookingId1,
                    UpdateBookingRequestDTO.builder()
                            .startAt(ZonedDateTime.now().plusDays(1))
                            .endAt(ZonedDateTime.now().plusDays(1).plusHours(4))
                            .status(BookingStatus.ACTIVE)
                            .capacity((short) 5)
                            .finalCost(777.77)
                            .build());

            System.out.println("Booking #1 after update:");
            System.out.println(bookingController.findBookingById(bookingId1));
        }
    }
}
