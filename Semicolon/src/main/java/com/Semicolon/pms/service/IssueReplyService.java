package com.Semicolon.pms.service;

import java.sql.SQLException;
import com.Semicolon.pms.dto.IssueReplyDTO;

public interface IssueReplyService {
    
    // 댓글 추가
    void addReply(IssueReplyDTO reply) throws SQLException;
    
    // 댓글 삭제
    void deleteReply(String replyNumber) throws SQLException;
}
