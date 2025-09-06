package com.pm.springstream.loader;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import lombok.extern.slf4j.Slf4j;

import javax.sql.DataSource;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@Slf4j
public class RetailDataLoader {
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm");

    public void loadCSVIntoDatabase(String csvPath, DataSource dataSource) throws IOException, CsvException, SQLException {
        try (CSVReader reader = new CSVReader(new FileReader(csvPath))) {
            // Skip header row
            String[] headers = reader.readNext();

            try (Connection conn = dataSource.getConnection()) {
                conn.setAutoCommit(false);

                String insertQuery = """
                        INSERT INTO RETAIL_TRANSACTIONS (
                            INVOICE_NO, STOCK_CODE, DESCRIPTION, QUANTITY,
                            INVOICE_DATE, UNIT_PRICE, CUSTOMER_ID, COUNTRY
                        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                        """;

                try (PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {
                    String[] line;
                    int batchSize = 0;

                    while ((line = reader.readNext()) != null) {
                        mapRowToStatement(pstmt, line);
                        pstmt.addBatch();

                        if (++batchSize % 1000 == 0) {
                            pstmt.executeBatch();
                            conn.commit();
                            log.info("Processed batch of 1000 records");
                        }
                    }

                    // Execute remaining batch
                    pstmt.executeBatch();
                    conn.commit();
                }
            }
        }
    }

    private void mapRowToStatement(PreparedStatement pstmt, String[] row) throws SQLException {
        pstmt.setString(1, row[0]);           // InvoiceNo
        pstmt.setString(2, row[1]);           // StockCode
        pstmt.setString(3, row[2]);           // Description

        pstmt.setInt(4, Integer.parseInt(row[3]));              // Quantity
        pstmt.setTimestamp(5, parseInvoiceDate(row[4]));        // InvoiceDate

        pstmt.setDouble(6, Double.parseDouble(row[5]));         // UnitPrice
        pstmt.setLong(7, row[6].isEmpty() ? 0 : Long.parseLong(row[6]));               // CustomerID
        pstmt.setString(8, row[7]);                             // Country
    }

    private java.sql.Timestamp parseInvoiceDate(String dateString) {
        return java.sql.Timestamp.valueOf(LocalDateTime.now());
    }
}
