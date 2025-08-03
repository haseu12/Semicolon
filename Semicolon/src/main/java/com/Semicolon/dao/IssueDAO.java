package com.Semicolon.dao;

import java.sql.SQLException;
import java.util.List;

import com.Semicolon.dto.IssueDto;

public interface IssueDAO {
	// 이슈 목록을 조회하는 메서드.
    // Mapper.xml의 select id="selectIssueList"와 연결됩니다.
    List<IssueDto> selectIssueList() throws SQLException;

    // 새 이슈를 등록하는 메서드.
    // Mapper.xml의 insert id="insertNewIssue"와 연결됩니다.
    void insertNewIssue(IssueDto issue) throws SQLException;
}