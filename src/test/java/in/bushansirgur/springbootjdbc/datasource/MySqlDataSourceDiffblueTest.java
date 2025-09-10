package in.bushansirgur.springbootjdbc.datasource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.zaxxer.hikari.HikariDataSource;

import java.util.Properties;

import org.junit.jupiter.api.Test;

class MySqlDataSourceDiffblueTest {
    /**
     * Method under test: {@link MySqlDataSource#hikariDataSource()}
     */
    @Test
    void testHikariDataSource() {
        //   Diffblue Cover was unable to write a Spring test,
        //   so wrote a non-Spring test instead.
        //   Diffblue AI was unable to find a test

        HikariDataSource actualHikariDataSourceResult = (new MySqlDataSource()).hikariDataSource();
        assertEquals(-1, actualHikariDataSourceResult.getMaximumPoolSize());
        assertEquals(-1, actualHikariDataSourceResult.getMinimumIdle());
        assertEquals(0L, actualHikariDataSourceResult.getKeepaliveTime());
        assertEquals(1800000L, actualHikariDataSourceResult.getMaxLifetime());
        assertEquals(1L, actualHikariDataSourceResult.getInitializationFailTimeout());
        assertEquals(30000L, actualHikariDataSourceResult.getConnectionTimeout());
        assertEquals(5000L, actualHikariDataSourceResult.getValidationTimeout());
        assertEquals(600000L, actualHikariDataSourceResult.getIdleTimeout());
        assertFalse(actualHikariDataSourceResult.isClosed());
        assertTrue(actualHikariDataSourceResult.isAutoCommit());
        Properties healthCheckProperties = actualHikariDataSourceResult.getHealthCheckProperties();
        assertTrue(healthCheckProperties.isEmpty());
        assertEquals(healthCheckProperties, actualHikariDataSourceResult.getDataSourceProperties());
    }
}
