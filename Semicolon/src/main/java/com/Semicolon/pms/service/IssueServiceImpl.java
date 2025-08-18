package com.Semicolon.pms.service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Semicolon.command.PageMaker;
import com.Semicolon.pms.dao.IssueDAO;
import com.Semicolon.pms.dao.IssueReplyDAO;
import com.Semicolon.pms.dto.IssueDto;
import com.Semicolon.pms.dto.IssueReplyDTO;

@Service("issueService")
public class IssueServiceImpl implements IssueService {
    
    @Autowired
    private IssueDAO issueDAO;
    
    @Autowired
    private IssueReplyDAO issueReplyDAO;

    @Override
    public List<IssueDto> getIssueListByProjectId(String projectId, PageMaker pageMaker) throws SQLException {
        pageMaker.setProjectId(projectId);
        return issueDAO.getIssueListByProjectId(pageMaker);
    }
    
    @Override
    public int getTotalCountByProjectId(String projectId, PageMaker pageMaker) throws SQLException {
        pageMaker.setProjectId(projectId);
        return issueDAO.getTotalCountByProjectId(pageMaker);
    }
    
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
        IssueDto issue = issueDAO.getIssueById(issueId);

        if (issue != null) {
            // 새로운 DAO와 DTO를 사용하여 댓글 목록을 가져옵니다.
            List<IssueReplyDTO> replies = issueReplyDAO.selectRepliesByIssueId(issueId);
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
        // 이슈에 속한 모든 댓글을 먼저 삭제합니다.
        issueReplyDAO.deleteAllRepliesByIssueId(issueId);
        // 그 다음 이슈를 삭제합니다.
        issueDAO.deleteIssue(issueId);
    }
}
