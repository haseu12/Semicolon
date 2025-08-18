// src/main/java/com/Semicolon/pms/service/IssueServiceImpl.java

package com.Semicolon.pms.service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Semicolon.command.PageMaker;
import com.Semicolon.pms.dao.IssueDAO;
import com.Semicolon.pms.dao.ReplyDAO;
import com.Semicolon.pms.dto.IssueDto;
import com.Semicolon.pms.dto.ReplyDto;

@Service("issueService")
public class IssueServiceImpl implements IssueService {
    
    @Autowired
    private IssueDAO issueDAO;
    
    @Autowired
    private ReplyDAO replyDAO;

    @Override
    public List<IssueDto> getIssueListByProjectId(String projectId, PageMaker pageMaker) throws SQLException {
        // PageMaker 객체에 projectId를 설정하여 DAO로 전달
        pageMaker.setProjectId(projectId);
        
        return issueDAO.getIssueListByProjectId(pageMaker);
        
    }
    
    @Override
    public int getTotalCountByProjectId(String projectId, PageMaker pageMaker) throws SQLException {
        // PageMaker 객체에 projectId를 설정하여 DAO로 전달
        pageMaker.setProjectId(projectId);
        return issueDAO.getTotalCountByProjectId(pageMaker);
    }
    
    // IssueController에서 호출하는 getTotalCount() 메서드 구현
    @Override
    public int getTotalCount(PageMaker pageMaker) throws SQLException {
       
        return issueDAO.getTotalCountByProjectId(pageMaker);
    }
    
    @Override
    public void createNewIssue(IssueDto issue) throws SQLException {
        issueDAO.insertNewIssue(issue);
    }
    
    @Override
    public IssueDto getIssueById(String issueId) throws SQLException {
        // 1. 이슈 정보를 먼저 가져옵니다.
        IssueDto issue = issueDAO.getIssueById(issueId);

        // 2. 이슈 정보가 존재하면 해당 이슈의 댓글 목록을 가져와서 Dto에 설정합니다.
        if (issue != null) {
            List<ReplyDto> replies = replyDAO.getRepliesByIssueId(issueId);
            issue.setComments(replies);
        }

        return issue;
    }
    
    @Override
    public void updateIssue(IssueDto issue) throws SQLException {
        issueDAO.updateIssue(issue);
    }
    
    @Override
    public void deleteIssue(String issueId) throws SQLException {
        replyDAO.deleteRepliesByIssueId(issueId);
        issueDAO.deleteIssue(issueId);
    }
}
