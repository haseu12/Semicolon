package com.Semicolon.pms.service;

import java.sql.SQLException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.Semicolon.pms.dao.IssueReplyDAO;
import com.Semicolon.pms.dto.IssueReplyDTO;

@Service("issueReplyService")
public class IssueReplyServiceImpl implements IssueReplyService {

    @Autowired
    private IssueReplyDAO issueReplyDAO;

    @Override
    public void addReply(IssueReplyDTO reply) throws SQLException {
        issueReplyDAO.insertReply(reply);
    }

    @Override
    public void deleteReply(String replyNumber) throws SQLException {
        issueReplyDAO.deleteReply(replyNumber);
    }
}
