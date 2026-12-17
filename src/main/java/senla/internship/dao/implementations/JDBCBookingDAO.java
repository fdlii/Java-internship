package senla.internship.dao.implementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import senla.internship.aop.Transaction;
import senla.internship.dao.ConnectionHolder;
import senla.internship.dao.interfaces.IAppUserDAO;
import senla.internship.dao.interfaces.IBookingDAO;
import senla.internship.dao.interfaces.IRoomDAO;
import senla.internship.entity.Booking;
import senla.internship.entity.BookingStatus;
import senla.internship.exception.DatabaseException;

import java.sql.*;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@Primary
public class JDBCBookingDAO implements IBookingDAO {
    private final IAppUserDAO appUserDAO;
    private final IRoomDAO roomDAO;
    private final ConnectionHolder connectionHolder;

    @Autowired
    public JDBCBookingDAO(IAppUserDAO appUserDAO, IRoomDAO roomDAO, ConnectionHolder connectionHolder) {
        this.appUserDAO = appUserDAO;
        this.roomDAO = roomDAO;
        this.connectionHolder = connectionHolder;
    }

    @Override
    public Optional<Booking> findById(long id) {
        try (Connection connection = connectionHolder.getConnection()){
            String sql = "SELECT * FROM booking WHERE id = ? AND deleted_at IS NULL;";
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setLong(1, id);
                ResultSet set = statement.executeQuery();
                if (!set.next()) {
                    return Optional.empty();
                }
                else {
                    return Optional.of(mapFullRow(set));
                }
            }
        }
        catch (SQLException e) {
            throw new DatabaseException("Ошибка при подключении к БД.", e);
        }
    }

    @Override
    public List<Booking> findAll() {
        String sql = "SELECT * FROM booking WHERE deleted_at IS NULL;";
        try (Connection connection = connectionHolder.getConnection();
                Statement statement = connection.createStatement()) {
            List<Booking> bookings = new ArrayList<>();
            ResultSet set = statement.executeQuery(sql);
            while (set.next()) {
                Booking booking = mapFullRow(set);
                bookings.add(booking);
            }
            return bookings;
        }
        catch (SQLException e) {
            throw new DatabaseException("Ошибка при подключении к БД.", e);
        }
    }

    @Override
    @Transaction
    public long create(Booking entity) {
        String sql = "INSERT INTO booking " +
                "(user_id, room_id, start_at, end_at, status, capacity, final_cost, created_at, updated_at) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                "RETURNING id;";
        try (Connection connection = connectionHolder.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setLong(1, entity.getAppUser().getId());
            statement.setLong(2, entity.getRoom().getId());
            statement.setObject(3, entity.getStartAt());
            statement.setObject(4, entity.getEndAt());
            statement.setString(5, entity.getStatus().name());
            statement.setInt(6, entity.getCapacity());
            statement.setDouble(7, entity.getFinalCost());
            statement.setObject(8, OffsetDateTime.now());
            statement.setObject(9, OffsetDateTime.now());

            try (ResultSet keys = statement.executeQuery()) {
                keys.next();
                return keys.getLong("id");
            }
        }
        catch (SQLException e) {
            throw new DatabaseException("Ошибка при подключении к БД.", e);
        }
    }

    @Override
    @Transaction
    public long update(long id, Booking entity) {
        String sql = "UPDATE booking" +
                " SET start_at = ?, end_at = ?, status = ?, capacity = ?, final_cost = ?, updated_at = ?" +
                " WHERE id = ?;";
        try (Connection connection = connectionHolder.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setObject(1, entity.getStartAt());
            statement.setObject(2, entity.getEndAt());
            statement.setString(3, entity.getStatus().name());
            statement.setInt(4, entity.getCapacity());
            statement.setDouble(5, entity.getFinalCost());
            statement.setObject(6, OffsetDateTime.now());
            statement.setLong(7, id);
            statement.execute();
            return id;
        }
        catch (SQLException e) {
            throw new DatabaseException("Ошибка при подключении к БД.", e);
        }
    }

    @Override
    @Transaction
    public long delete(long id) {
        String sql = "UPDATE booking" +
                " SET deleted_at = ? WHERE id = ?;";
        try (Connection connection = connectionHolder.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setObject(1, OffsetDateTime.now());
            statement.setLong(2, id);
            statement.execute();
            return id;
        }
        catch (SQLException e) {
            throw new DatabaseException("Ошибка при подключении к БД.", e);
        }
    }

    private Booking mapFullRow(ResultSet set) throws SQLException {
        Booking booking = new Booking();
        booking.setId(set.getLong("id"));
        booking.setAppUser(appUserDAO.findById(set.getLong("user_id")).get());
        booking.setRoom(roomDAO.findById(set.getLong("room_id")).get());
        booking.setStartAt(set.getObject("start_at", OffsetDateTime.class));
        booking.setEndAt(set.getObject("end_at", OffsetDateTime.class));
        booking.setStatus(BookingStatus.valueOf(set.getString("status")));
        booking.setCapacity((short) set.getInt("capacity"));
        booking.setFinalCost(set.getDouble("final_cost"));
        booking.setCreatedAt(set.getObject("created_at", OffsetDateTime.class));
        booking.setUpdatedAt(set.getObject("updated_at", OffsetDateTime.class));
        booking.setDeletedAt(set.getObject("deleted_at", OffsetDateTime.class));
        return booking;
    }
}