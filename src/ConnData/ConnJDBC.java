package ConnData;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import projectmanagement.Task;

public class ConnJDBC {

    private static String DB_URL = "jdbc:mysql://localhost:3306/task";
    private static String USER_NAME = "root";
    private static String PASSWORD = "";

    public static Connection getConnection() {
        return getConnection(DB_URL, USER_NAME, PASSWORD);
    }

    public static Connection getConnection(String dbURL, String userName,
            String password) {
        Connection connect = null;
        try {
            Class.forName("com.mysql.jdbc.Driver");
//            Class.forName("com.mysql.jc.jdbc.Driver");
            connect = DriverManager.getConnection(dbURL, userName, password);
            System.out.println("connect successfully!");
        } catch (Exception ex) {
            System.out.println("connect failure!");
            ex.printStackTrace();
        }
        return connect;
    }

    public static List<Task> findAll() {
        List<Task> taskList = new ArrayList<>();
        String query = "SELECT * FROM task";

        try {
            Connection connection = getConnection();
            Statement statement = connection.createStatement();

            ResultSet rs = statement.executeQuery(query);

            while (rs.next()) {
                Task task = new Task(rs.getString("title"), rs.getString("type"), rs.getString("content"));
                taskList.add(task);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return taskList;
    }

    public static void insert(Task task) {
        String query = "insert into task(title, type, content) values(?,?,?)";

        try {
            Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setString(1, task.getTitle());
            preparedStatement.setString(2, task.getType());
            preparedStatement.setString(3, task.getContent());

            preparedStatement.execute();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void delete(Task task) {
        String query = "DELETE FROM task WHERE title='" + task.getTitle() + "'";

        try {
            Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteAll() {
        String query = "DELETE FROM task";

        try {
            Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void update(Task task) {
        String query = "update task set title=?,type=?,content=? where title='" + task.getTitle() + "'";

        try {
            Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            
            preparedStatement.setString(1, task.getTitle());
            preparedStatement.setString(2, task.getType());
            preparedStatement.setString(3, task.getContent());

            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Task> findByType(Task t) {
        List<Task> taskList = new ArrayList<>();
        String query = "select from task where type='" + t.getType() + "'";

        try {
            Connection connection = getConnection();
            Statement statement = connection.createStatement();

            ResultSet rs = statement.executeQuery(query);

            while (rs.next()) {
                Task task = new Task(rs.getString("title"), rs.getString("type"), rs.getString("content"));
                taskList.add(task);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return taskList;
    }
}
