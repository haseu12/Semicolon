package com.Semicolon.service;

import com.Semicolon.dto.ReplyDto;
import java.sql.SQLException;
import java.util.List;

public interface ReplyService {
    List<ReplyDto> getRepliesByIssueId(String bno) throws SQLException;
    void addReply(ReplyDto replyDto) throws SQLException;
    void deleteReply(int replyNumber) throws SQLException;
    void deleteRepliesByIssueId(String bno) throws SQLException;
}