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
            UserCredentialsController userCredentialsController = context.getBean(UserCredentialsController.class);
            SubscriptionController subscriptionController = context.getBean(SubscriptionController.class);
            AppUserController appUserController = context.getBean(AppUserController.class);
            RoomController roomController = context.getBean(RoomController.class);
            UserSubscriptionController userSubscriptionController = context.getBean(UserSubscriptionController.class);
            BookingController bookingController = context.getBean(BookingController.class);

            System.out.println("========== UserCredentials ==========");
            long userCredentialsId1 = userCredentialsController.createUserCredentials(
                    new UserCredentialsRequest("john.doe", "password1", "USER"));
            long userCredentialsId2 = userCredentialsController.createUserCredentials(
                    new UserCredentialsRequest("jane.doe", "password2", "USER"));
            System.out.println("Created UserCredentials ids: " + userCredentialsId1 + ", " + userCredentialsId2);

            System.out.println("UserCredentials #1 after creation:");
            System.out.println(userCredentialsController.findUserCredentialsById(userCredentialsId1));

            userCredentialsController.deleteUserCredentials(userCredentialsId2);

            userCredentialsController.updateUserCredentials(userCredentialsId1,
                    new UserCredentialsRequest("john.doe.updated", "updated_password1", "ADMIN"));

            System.out.println("UserCredentials #1 after update:");
            System.out.println(userCredentialsController.findUserCredentialsById(userCredentialsId1));

            System.out.println("========== Subscription ==========");
            long subscriptionId1 = subscriptionController.createSubscription(
                    new SubscriptionRequest("Basic", 99.99, 0.05));
            long subscriptionId2 = subscriptionController.createSubscription(
                    new SubscriptionRequest("Premium", 199.99, 0.1));
            System.out.println("Created Subscription ids: " + subscriptionId1 + ", " + subscriptionId2);

            System.out.println("Subscription #1 after creation:");
            System.out.println(subscriptionController.findSubscriptionById(subscriptionId1));

            subscriptionController.deleteSubscription(subscriptionId2);

            subscriptionController.updateSubscription(subscriptionId1,
                    new SubscriptionRequest("Basic Updated", 149.99, 0.25));

            System.out.println("Subscription #1 after update:");
            System.out.println(subscriptionController.findSubscriptionById(subscriptionId1));

            System.out.println("========== AppUser ==========");
            long appUserId1 = appUserController.createAppUser(
                    new AppUserRequest(userCredentialsId1, "John", "Michael", "Doe",
                            "john.doe@example.com", "+375291111111"));
            long appUserId2 = appUserController.createAppUser(
                    new AppUserRequest(userCredentialsId1, "Jane", "Ann", "Doe",
                            "jane.doe@example.com", "+375292222222"));
            System.out.println("Created AppUser ids: " + appUserId1 + ", " + appUserId2);

            System.out.println("AppUser #1 after creation:");
            System.out.println(appUserController.findAppUserById(appUserId1));

            appUserController.deleteAppUser(appUserId2);

            appUserController.updateAppUser(appUserId1,
                    new AppUserRequest(userCredentialsId1, "Johnathan", "Michael", "Doe-Smith",
                            "johnathan.doe@example.com", "+375293333333"));

            System.out.println("AppUser #1 after update:");
            System.out.println(appUserController.findAppUserById(appUserId1));

            System.out.println("========== Room ==========");
            long roomId1 = roomController.createRoom(
                    new RoomRequest("A-101", "Meeting Room A", (short) 1, (short) 4, (short) 15,
                            LocalTime.of(9, 0), LocalTime.of(21, 0), RoomType.PARTIAL, 100.0,
                            List.of("projector", "whiteboard")));
            long roomId2 = roomController.createRoom(
                    new RoomRequest("B-202", "Conference Hall B", (short) 2, (short) 10, (short) 30,
                            LocalTime.of(8, 0), LocalTime.of(22, 0), RoomType.FULL, 250.0,
                            List.of("projector", "sound system", "whiteboard")));
            System.out.println("Created Room ids: " + roomId1 + ", " + roomId2);

            System.out.println("Room #1 after creation:");
            System.out.println(roomController.findRoomById(roomId1));

            roomController.deleteRoom(roomId2);

            roomController.updateRoom(roomId1,
                    new RoomRequest("A-102", "Meeting Room A Updated", (short) 3, (short) 6, (short) 20,
                            LocalTime.of(10, 0), LocalTime.of(20, 0), RoomType.PARTIAL, 150.0,
                            List.of("projector", "whiteboard", "video call kit")));

            System.out.println("Room #1 after update:");
            System.out.println(roomController.findRoomById(roomId1));

            System.out.println("========== UserSubscription ==========");
            long userSubscriptionId1 = userSubscriptionController.createUserSubscription(
                    new CreateUserSubscriptionRequest(appUserId1, subscriptionId1, (short) 6));
            long userSubscriptionId2 = userSubscriptionController.createUserSubscription(
                    new CreateUserSubscriptionRequest(appUserId1, subscriptionId1, (short) 12));
            System.out.println("Created UserSubscription ids: " + userSubscriptionId1 + ", " + userSubscriptionId2);

            System.out.println("UserSubscription #1 after creation:");
            System.out.println(userSubscriptionController.findUserSubscriptionById(userSubscriptionId1));

            userSubscriptionController.deleteUserSubscription(userSubscriptionId2);

            userSubscriptionController.updateUserSubscription(userSubscriptionId1,
                    new UpdateUserSubscriptionRequest(ZonedDateTime.now().plusDays(1),
                            ZonedDateTime.now().plusMonths(12), 999.99, 0.5));

            System.out.println("UserSubscription #1 after update:");
            System.out.println(userSubscriptionController.findUserSubscriptionById(userSubscriptionId1));

            System.out.println("========== Booking ==========");
            long bookingId1 = bookingController.createBooking(
                    new CreateBookingRequest(appUserId1, roomId1, (short) 3, (short) 2));
            long bookingId2 = bookingController.createBooking(
                    new CreateBookingRequest(appUserId1, roomId1, (short) 5, (short) 3));
            System.out.println("Created Booking ids: " + bookingId1 + ", " + bookingId2);

            System.out.println("Booking #1 after creation:");
            System.out.println(bookingController.findBookingById(bookingId1));

            bookingController.deleteBooking(bookingId2);

            bookingController.updateBooking(bookingId1,
                    new UpdateBookingRequest(ZonedDateTime.now().plusDays(1),
                            ZonedDateTime.now().plusDays(1).plusHours(4), BookingStatus.ACTIVE,
                            (short) 5, 777.77));

            System.out.println("Booking #1 after update:");
            System.out.println(bookingController.findBookingById(bookingId1));
        }
    }
}
