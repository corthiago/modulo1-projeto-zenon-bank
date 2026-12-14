package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;

public class TransactionSQLRepository implements TransactionRepository {

    private static final Logger LOGGER = System.getLogger("AppLogger");
    public static final int JDBC_BATCH_SIZE = 1_000;

    @Override
    public Optional<Transaction> findByOriginName(String customerName) {
        String sql = """
                SELECT id, step, type, amount, 
                       origin_customer_name, origin_old_balance, origin_new_balance, 
                       destiny_customer_name, destiny_old_balance, destiny_new_balance, 
                       isFraud, isFlaggedFraud
                FROM transactions
                WHERE origin_customer_name = ?
                LIMIT 1;
                """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, customerName);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Transaction transaction = mapResultSetToTransaction(rs);
                    return Optional.of(transaction);
                } else {
                    return Optional.empty();
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void save(Transaction transaction) {
        String sql = """
                INSERT INTO transactions(step, type, amount,
                                       origin_customer_name, origin_old_balance, origin_new_balance,
                                       destiny_customer_name, destiny_old_balance, destiny_new_balance,
                                       isFraud, isFlaggedFraud)
                VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);
                """;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, transaction.step());
            ps.setString(2, transaction.type().name());
            ps.setBigDecimal(3, transaction.amount());

            ps.setString(4, transaction.originCustomer().name());
            ps.setBigDecimal(5, transaction.originCustomer().oldBalance());
            ps.setBigDecimal(6, transaction.originCustomer().newBalance());

            ps.setString(7, transaction.destinyCustomer().name());
            ps.setBigDecimal(8, transaction.destinyCustomer().oldBalance());
            ps.setBigDecimal(9, transaction.destinyCustomer().newBalance());

            ps.setBoolean(10, transaction.isFraud());
            ps.setBoolean(11, transaction.isFlaggedFraud());

            ps.execute();

        } catch (SQLException e) {
            throw new RuntimeException("Error saving transaction: ", e);
        }
    }

    private Transaction mapResultSetToTransaction(ResultSet rs) {

        try {
            int step = rs.getInt("step");
            PaymentType type = PaymentType.valueOf(rs.getString("type"));
            BigDecimal amount = rs.getBigDecimal("amount");

            Customer originCustomer = new Customer(
                    rs.getString("origin_customer_name"),
                    rs.getBigDecimal("origin_old_balance"),
                    rs.getBigDecimal("origin_new_balance"));

            Customer destinyCustomer = new Customer(
                    rs.getString("destiny_customer_name"),
                    rs.getBigDecimal("destiny_old_balance"),
                    rs.getBigDecimal("destiny_new_balance"));

            boolean isFraud = rs.getBoolean("isFraud");
            boolean isFlaggedFraud = rs.getBoolean("isFlaggedFraud");

            return new Transaction(step, type, amount, originCustomer, destinyCustomer, isFraud, isFlaggedFraud);

        } catch (SQLException e) {
            throw new RuntimeException("Error while searching tarnsaction:", e);
        }
    }

    public void saveAll(List<Transaction> transactions) {
        String sql = """
                INSERT INTO transactions(step, type, amount,
                                       origin_customer_name, origin_old_balance, origin_new_balance,
                                       destiny_customer_name, destiny_old_balance, destiny_new_balance,
                                       isFraud, isFlaggedFraud)
                VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);
                """;

        try (Connection conn = ConnectionFactory.getConnection()) {
            conn.setAutoCommit(false);

            int count = 0;
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                for (Transaction transaction : transactions) {
                    ps.setInt(1, transaction.step());
                    ps.setString(2, transaction.type().name());
                    ps.setBigDecimal(3, transaction.amount());

                    ps.setString(4, transaction.originCustomer().name());
                    ps.setBigDecimal(5, transaction.originCustomer().oldBalance());
                    ps.setBigDecimal(6, transaction.originCustomer().newBalance());

                    ps.setString(7, transaction.destinyCustomer().name());
                    ps.setBigDecimal(8, transaction.destinyCustomer().oldBalance());
                    ps.setBigDecimal(9, transaction.destinyCustomer().newBalance());

                    ps.setBoolean(10, transaction.isFraud());
                    ps.setBoolean(11, transaction.isFlaggedFraud());

                    LOGGER.log(Level.INFO,
                            "Adding new transaction to batch " + transaction.step() + " / " + transaction.amount());

                    ps.addBatch();
                    count++;

                    if (count % JDBC_BATCH_SIZE == 0) {
                        LOGGER.log(Level.INFO, "Executing batch...");
                        ps.executeBatch();
                        conn.commit();
                    }
                }

                LOGGER.log(Level.INFO, "Executing final batch for remaining transactions");
                ps.executeBatch();
                conn.commit();
                conn.setAutoCommit(true);

            } catch (SQLException e) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    throw new RuntimeException("Error executing roolback", ex);
                }
                throw new RuntimeException("Error saving transaction: ", e);
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
