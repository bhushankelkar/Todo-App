package com.todoapp.todo.service;

import com.jcraft.jsch.IO;
import com.todoapp.todo.dto.RecordDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.*;
import java.time.format.DateTimeFormatter;

//@Service
//@Slf4j
//public class CsvSchedulerService {
//
//    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmm");
//
//    //@Scheduled(cron = "0 * * * * *") //every 1 min
//    public void generateCsv(){
//        log.info("Scheduler triggered at {}", LocalDateTime.now());
//
//        List<RecordDTO> list = getDummyData();
//
//        String fileName = "records_" + FORMATTER.format(LocalDateTime.now()) + ".csv";
//        Path path = Paths.get("output",fileName);
//
//        try{
//            Files.createDirectories(path.getParent());
//            try(CSVWriter csvWriter = new CSVWriter(new FileWriter(path.toFile()))){
//                csvWriter.writeNext(new String[]{
//                        "ID",
//                        "Name",
//                        "Timestamp"
//                });
//                for(RecordDTO recordDTO : list){
//                    csvWriter.writeNext(new String[]{
//                            recordDTO.getId(),
//                            recordDTO.getName(),
//                            recordDTO.getTimestamp().toString()
//                    });
//                }
//            }
//            log.info("File exported successfully to path : " + path.toAbsolutePath());
//        }
//        catch (IOException ex){
//            log.error("Exception while exporting file");
//        }
//    }
//
//    private List<RecordDTO> getDummyData() {
//        List<RecordDTO> list = new ArrayList<>();
//        for (int i = 1; i <= 5; i++) {
//            RecordDTO dto = new RecordDTO();
//            dto.setId("ID-" + i);
//            dto.setName("Name " + i);
//            dto.setTimestamp(LocalDateTime.now());
//            list.add(dto);
//        }
//        return list;
//    }
//}
