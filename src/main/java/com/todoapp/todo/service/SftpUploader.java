package com.todoapp.todo.service;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.FileInputStream;

@Slf4j
@Component
public class SftpUploader {
//    @Value("${sftp.host}")
//    private String host;
//
//    @Value("${sftp.port}")
//    private int port;
//
//    @Value("${sftp.username}")
//    private String username;
//
//    @Value("${sftp.password}")
//    private String password;
//
//    @Value("${sftp.remote-directory}")
//    private String remoteDir;

//    public void uploadFile(String localFilePath, String remoteFileName) {
//        Session session = null;
//        ChannelSftp channelSftp = null;
//
//        try {
//            JSch jsch = new JSch();
//            session = jsch.getSession(username, host, port);
//            session.setPassword(password);
//
//            java.util.Properties config = new java.util.Properties();
//            config.put("StrictHostKeyChecking", "no");
//            session.setConfig(config);
//            session.connect();
//
//            Channel channel = session.openChannel("sftp");
//            channel.connect();
//            channelSftp = (ChannelSftp) channel;
//
//            channelSftp.cd(remoteDir);
//            try (FileInputStream fis = new FileInputStream(localFilePath)) {
//                channelSftp.put(fis, remoteFileName);
//            }
//
//            log.info("SFTP upload successful: {}", remoteFileName);
//
//        } catch (Exception e) {
//            log.error("SFTP upload failed", e);
//        } finally {
//            if (channelSftp != null) channelSftp.disconnect();
//            if (session != null) session.disconnect();
//        }
//    }
}
