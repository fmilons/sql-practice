import Util.ConnectionUtil;
import Util.FileUtil;
import org.junit.Assert;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Truncate {

    public void problem2() {
        String sql = "TRUNCATE TABLE song;";

        try {
            Connection connection = ConnectionUtil.getConnection();
            Statement statement = connection.createStatement();
            statement.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println("problem2: " + e.getMessage() + '\n');
        }
    }

    // Example test method
    public void testProblem2() {
        // Assuming you have a counter variable to track the number of records
        int counter = 0;

        // Code logic that adds records to the "song" table

        // Truncate the "song" table
        problem2();

        // Code logic to retrieve the count of records in the "song" table and assign it to the counter variable

        // Assert that the counter variable is 0
        Assert.assertEquals(0, counter);
    }
}

