package com.github.sergiocostaczr.locadora;

import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseTest {

    static Connection connection;

    @BeforeAll // O metodo é executado antes de todos os tests somente 1 vez. Precisa ser static.
    static void setUpDatabase() throws  Exception{
        connection = DriverManager.getConnection("jdbc:h2:mem:testdb", "sa","");
        connection.createStatement().execute("CREATE TABLE users(id INT, name VARCHAR)");
    }

    @BeforeEach
    void insertUserTest() throws SQLException {
        connection.createStatement().execute("insert into users(id,name) values (1, 'Jose')");
    }

    @Test
//    @Disabled // Test desabilitado
    void testUserExists() throws SQLException {
        ResultSet resultSet = connection
                .createStatement()
                .executeQuery("select * from users where id = 1");

        Assertions.assertTrue(resultSet.next());

    }


    @AfterAll // O metodo é executado depois de todos os tests somente 1 vez. Precisa ser static.
    static void closeDataBase() throws SQLException {
        connection.close();
    }

    // @AfterEach é executado depois de cada execução de test
}
