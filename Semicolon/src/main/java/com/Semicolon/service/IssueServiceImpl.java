package com.Semicolon.service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Semicolon.dao.IssueDAO;
import com.Semicolon.dto.IssueDto;

@Service("issueService")
public class IssueServiceImpl implements IssueService {
	
	@Autowired
	private IssueDAO issueDAO;

	@Override
	public List<IssueDto> getIssueList() throws SQLException {
		return issueDAO.selectIssueList();
	}

	@Override
	public void createNewIssue(IssueDto issue) throws SQLException {
		issueDAO.insertNewIssue(issue);
	}
}