package lk.ijse.tailorshop.bo.custom;

import lk.ijse.tailorshop.dto.TaskDto;

import java.sql.SQLException;
import java.util.List;

public interface TaskBO extends SuperBO{

    boolean saveTask(TaskDto dto) throws SQLException, ClassNotFoundException;

    boolean updateTask(TaskDto dto) throws SQLException, ClassNotFoundException;

    boolean deleteTask(String taskId) throws SQLException, ClassNotFoundException;

    List<TaskDto> getAllTasks() throws SQLException, ClassNotFoundException;

    String generateTaskId() throws SQLException, ClassNotFoundException;

    TaskDto searchTask(String taskId) throws SQLException, ClassNotFoundException;
}
