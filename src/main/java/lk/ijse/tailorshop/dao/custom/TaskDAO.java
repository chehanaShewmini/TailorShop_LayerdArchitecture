package lk.ijse.tailorshop.dao.custom;

import lk.ijse.tailorshop.dao.CrudDAO;
import lk.ijse.tailorshop.dto.TaskDto;
import lk.ijse.tailorshop.entity.Task;

import java.sql.SQLException;
import java.util.ArrayList;

public interface TaskDAO extends CrudDAO<Task> {
    // You can add any task-specific methods here if needed
}
