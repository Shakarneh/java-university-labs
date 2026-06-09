package ru.bstu.it232.shakarneh.lab5;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>Реализация {@link DataHandler} для работы с базой данных MySQL.</p>
 *
 * <p>Использует JDBC для выполнения операций с таблицей {@code medicines}.</p>
 *
 * @author Shakarneh
 * @version 2.0
 * @see DataHandler
 * @see XmlHandler
 */
public class DatabaseHandler implements DataHandler {

    private static final Logger LOGGER = LogManager.getLogger(DatabaseHandler.class);

    /**
     * Создаёт соединение с базой данных.
     *
     * @return объект {@link Connection}
     * @throws SQLException при ошибке подключения
     */
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                AppConfig.getDbUrl(),
                AppConfig.getDbUser(),
                AppConfig.getDbPassword()
        );
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void create(Medicine medicine) {
        String sql = "INSERT INTO medicines (name, type, price, composition, contraindications) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, medicine.getName());
            stmt.setString(2, medicine.getType());
            stmt.setDouble(3, medicine.getPrice());
            stmt.setString(4, medicine.getComposition());
            stmt.setString(5, medicine.getContraindications());
            stmt.executeUpdate();

            LOGGER.info("Medicine added to DB: {}", medicine.getName());
            System.out.println("Лекарство добавлено в БД.");

        } catch (SQLException e) {
            LOGGER.error("Error adding medicine to DB.", e);
            System.out.println(AppConfig.getMsgDbError());
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM medicines WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                LOGGER.info("Medicine deleted from DB. ID: {}", id);
                System.out.println("Лекарство удалено из БД.");
            } else {
                System.out.println("Лекарство с ID " + id + " не найдено.");
            }

        } catch (SQLException e) {
            LOGGER.error("Error deleting medicine from DB.", e);
            System.out.println(AppConfig.getMsgDbError());
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void edit(Medicine medicine) {
        String sql = "UPDATE medicines SET name=?, type=?, price=?, composition=?, contraindications=? WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, medicine.getName());
            stmt.setString(2, medicine.getType());
            stmt.setDouble(3, medicine.getPrice());
            stmt.setString(4, medicine.getComposition());
            stmt.setString(5, medicine.getContraindications());
            stmt.setInt(6, medicine.getId());
            stmt.executeUpdate();

            LOGGER.info("Medicine updated in DB. ID: {}", medicine.getId());
            System.out.println("Лекарство обновлено в БД.");

        } catch (SQLException e) {
            LOGGER.error("Error updating medicine in DB.", e);
            System.out.println(AppConfig.getMsgDbError());
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Medicine> show() {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM medicines";

        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }

            LOGGER.info("Retrieved {} medicines from DB.", list.size());

        } catch (SQLException e) {
            LOGGER.error("Error retrieving medicines from DB.", e);
            System.out.println(AppConfig.getMsgDbError());
        }

        return list;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Medicine show(int id) {
        String sql = "SELECT * FROM medicines WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

        } catch (SQLException e) {
            LOGGER.error("Error retrieving medicine by ID from DB.", e);
            System.out.println(AppConfig.getMsgDbError());
        }

        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Medicine> search(String name, String type, boolean findMin, boolean findMax) {
        List<Medicine> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM medicines WHERE 1=1");

        if (name != null && !name.isEmpty()) {
            sql.append(" AND name LIKE '%").append(name).append("%'");
        }
        if (type != null && !type.isEmpty()) {
            sql.append(" AND type LIKE '%").append(type).append("%'");
        }
        if (findMin) {
            sql.append(" ORDER BY price ASC LIMIT 1");
        } else if (findMax) {
            sql.append(" ORDER BY price DESC LIMIT 1");
        }

        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql.toString())) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }

            LOGGER.info("DB search returned {} results.", list.size());

        } catch (SQLException e) {
            LOGGER.error("Error searching medicines in DB.", e);
            System.out.println(AppConfig.getMsgDbError());
        }

        return list;
    }

    /**
     * {@inheritDoc}
     * <p>Конвертирует все записи из БД в целевое хранилище.</p>
     */
    @Override
    public void convert(DataHandler target) {
        List<Medicine> list = show();
        for (Medicine m : list) {
            target.create(m);
        }
        LOGGER.info("Converted {} medicines from DB to target.", list.size());
        System.out.println("Конвертация завершена. Записей: " + list.size());
    }

    /**
     * Преобразует строку ResultSet в объект Medicine.
     *
     * @param rs объект {@link ResultSet}
     * @return объект {@link Medicine}
     * @throws SQLException при ошибке чтения
     */
    private Medicine mapRow(ResultSet rs) throws SQLException {
        return new Medicine(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("type"),
                rs.getDouble("price"),
                rs.getString("composition"),
                rs.getString("contraindications")
        );
    }
}