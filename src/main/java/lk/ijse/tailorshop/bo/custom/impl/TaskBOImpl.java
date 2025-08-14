package lk.ijse.tailorshop.bo.custom.impl;

import lk.ijse.tailorshop.bo.custom.TaskBO;
import lk.ijse.tailorshop.dao.DAOFactory;
import lk.ijse.tailorshop.dao.custom.TaskDAO;
import lk.ijse.tailorshop.dto.TaskDto;
import lk.ijse.tailorshop.entity.Task;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TaskBOImpl implements TaskBO {

      TaskDAO taskDAO = (TaskDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.TASK);

    @Override
    public boolean saveTask(TaskDto dto) throws SQLException, ClassNotFoundException {
        Task task = new Task(dto.getTaskId(), dto.getOrderId(), dto.getClothingItem(), dto.getEmployeeId(), dto.getStatus(), dto.getNotes());
        return taskDAO.save(task);
    }

    @Override
    public boolean updateTask(TaskDto dto) throws SQLException, ClassNotFoundException {
        Task task = new Task(dto.getTaskId(), dto.getOrderId(), dto.getClothingItem(), dto.getEmployeeId(), dto.getStatus(), dto.getNotes());
        return taskDAO.update(task);
    }

    @Override
    public boolean deleteTask(String taskId) throws SQLException, ClassNotFoundException {
        return taskDAO.delete(taskId);
    }

    @Override
    public List<TaskDto> getAllTasks() throws SQLException, ClassNotFoundException {
        List<Task> tasks = taskDAO.getAll();
        List<TaskDto> dtoList = new ArrayList<>();
        for (Task t : tasks) {
            dtoList.add(new TaskDto(t.getTaskId(), t.getOrderId(), t.getClothingItem(), t.getEmployeeId(), t.getStatus(), t.getNotes()));
        }
        return dtoList;
    }

    @Override
    public String generateTaskId() throws SQLException, ClassNotFoundException {
        return taskDAO.generateNewId();
    }

    @Override
    public TaskDto searchTask(String taskId) throws SQLException, ClassNotFoundException {
        Task task = taskDAO.search(taskId);
        if (task != null) {
            return new TaskDto(task.getTaskId(), task.getOrderId(), task.getClothingItem(), task.getEmployeeId(), task.getStatus(), task.getNotes());
        }
        return null;
    }
}
