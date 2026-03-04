package org.example.repository;

import org.example.config.DBConnection;
import org.example.model.Task;
import org.example.model.TaskStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskRepositoryImpl implements TaskRepository {

    @Override
    public void addTask(Task task) {

        String sql = "INSERT INTO tasks(title,description,status,deadline) VALUES(?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());
            ps.setString(3, task.getStatus().name());
            ps.setDate(4,Date.valueOf(task.getDeadline()));

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Task> getAllTasks() {

        List<Task> tasks = new ArrayList<>();

        String sql = "SELECT * FROM tasks";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Task task = new Task(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        TaskStatus.valueOf(rs.getString("status")),
                        rs.getDate("deadline").toLocalDate()
                );

                tasks.add(task);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return tasks;
    }

    @Override
    public Task findTaskById(int id) {

        String sql = "SELECT * FROM tasks WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Task(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        TaskStatus.valueOf(rs.getString("status")),
                        rs.getDate("deadline").toLocalDate()
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public boolean updateStatus(int id, TaskStatus status) {

        String sql = "UPDATE tasks SET status=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status.name());
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean deleteTask(int id) {

        String selectSQL = "SELECT * FROM tasks WHERE id=?";
        String archiveSQL = "INSERT INTO archived_tasks(id,title,description,status) VALUES(?,?,?,?)";
        String deleteSQL = "DELETE FROM tasks WHERE id=?";

        try (Connection conn = DBConnection.getConnection()) {

            conn.setAutoCommit(false);

            PreparedStatement select = conn.prepareStatement(selectSQL);
            select.setInt(1, id);

            ResultSet rs = select.executeQuery();

            if (!rs.next())
                return false;

            PreparedStatement archive = conn.prepareStatement(archiveSQL);

            archive.setInt(1, rs.getInt("id"));
            archive.setString(2, rs.getString("title"));
            archive.setString(3, rs.getString("description"));
            archive.setString(4, rs.getString("status"));

            archive.executeUpdate();

            PreparedStatement delete = conn.prepareStatement(deleteSQL);
            delete.setInt(1, id);

            delete.executeUpdate();

            conn.commit();

            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}