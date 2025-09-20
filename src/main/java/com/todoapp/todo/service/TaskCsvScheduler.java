package com.todoapp.todo.service;

import com.jcraft.jsch.IO;
import com.todoapp.todo.entity.Task;
import com.todoapp.todo.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
@EnableScheduling
@RequiredArgsConstructor
@Slf4j
public class TaskCsvScheduler {
    private final TaskRepository taskRepository;
    private final EmailService emailService;

    //@Scheduled(cron = "0 */1 * * * ?")
    public void generateAndSendCsv() {
//        LocalDate start = LocalDate.now().minusDays(1);
//        List<Task> tasks = taskRepository.findByCreatedAt(start);
//
//        if (tasks.isEmpty()) {
//            System.out.println("No tasks created yesterday.");
//            return;
//        }
//
//        try {
//            // Write to CSV
//            String fileName = "tasks_" + start + ".csv";
//            File csvFile = new File("exports/" + fileName);
//            csvFile.getParentFile().mkdirs();
//            FileWriter writer = new FileWriter(csvFile);
//
//            CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT
//                    .withHeader("Id", "Title", "Status", "CreatedAt", "User Id"));
//
//            DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE;
//
//            for (Task t : tasks) {
//                printer.printRecord(
//                        t.getId(),
//                        t.getTitle(),
//                        t.getStatus(),
//                        t.getCreatedAt().format(fmt),
//                        t.getUser() != null ? t.getUser().getId() : "N/A"
//                );
//            }
//
//            printer.flush();
//            printer.close();
//
//            // Send email
//            emailService.sendCsvReport(
//                    "kulbhushankelkar17@gmail.com",
//                    "Daily Task Report: " + LocalDate.now().minusDays(1),
//                    "Attached is the CSV report for tasks created yesterday.",
//                    csvFile
//            );
//
//        } catch (IOException e) {
//            System.err.println("CSV generation failed: " + e.getMessage());
//        }
        LocalDate createdAt = LocalDate.now().minusDays(1);
        List<Task> tasks = taskRepository.findByCreatedAt(createdAt);

        if(!tasks.isEmpty()){
            log.warn("No tasks found for date: {}",createdAt);
            return;
        }
        try{
            String fileName = "tasks_" + createdAt + ".csv";
            File file = new File("exports/" + fileName);
            FileWriter fileWriter = new FileWriter(file);

            CSVPrinter csvPrinter = new CSVPrinter(fileWriter,CSVFormat.DEFAULT.withHeader("Task Id","Title","Status","Priority","Created At","User id"));

            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE;

            for(Task task : tasks){
                csvPrinter.printRecord(task.getId(),
                        task.getTitle(),
                        task.getStatus(),
                        task.getPriority(),
                        task.getCreatedAt(),
                        task.getUser() != null ? task.getId() : null);
            }
            csvPrinter.flush();
            csvPrinter.close();
            log.info("Attemp to send the file");

            emailService.sendCsvReport("kelkarkulbhushan@gmail.com","Daily task report","Sending daily task report",file);
        }
        catch (IOException io){
            log.error("Exception while sending csv file {}",io.getMessage());
        }
    }
}
