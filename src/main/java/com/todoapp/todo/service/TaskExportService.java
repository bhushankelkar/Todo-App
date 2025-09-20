package com.todoapp.todo.service;

import com.todoapp.todo.entity.Task;
import com.todoapp.todo.repository.TaskRepository;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskExportService {
    private final TaskRepository taskRepository;

    public void exportToCsv(HttpServletResponse response){
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition","attachment; filename=tasks.csv");
        CSVPrinter csvPrinter = null;
        try {
            csvPrinter = new CSVPrinter(response.getWriter(), CSVFormat.DEFAULT.withHeader("Id", "Title", "Status","Priority", "CreatedAt", "User full name"));
            DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE;
            List<Task> tasks = taskRepository.findAll();
            for(Task t : tasks){
                csvPrinter.printRecord(t.getId(),
                        t.getTitle(),
                        t.getStatus(),
                        t.getPriority(),
                        t.getCreatedAt().format(fmt),
                        t.getUser() != null && !t.getUser().getFullName().isEmpty() ? t.getUser().getFullName() : null);
            }
            csvPrinter.flush();
        }
        catch (IOException ioException){

        }
    }
}
