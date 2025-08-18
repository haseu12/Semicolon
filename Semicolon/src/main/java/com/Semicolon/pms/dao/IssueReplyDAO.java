package com.Semicolon.pms.dao;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.Semicolon.pms.dto.IssueReplyDTO;
@Mapper
public interface IssueReplyDAO {
    
    // 특정 이슈의 모든 댓글 조회
    List<IssueReplyDTO> selectRepliesByIssueId(String issueId) throws SQLException;
    
    // 새로운 댓글 추가
    void insertReply(IssueReplyDTO reply) throws SQLException;
    
    // 댓글 삭제
    void deleteReply(String replyNumber) throws SQLException;
    
    // 특정 이슈의 모든 댓글 삭제 (이슈 삭제 시 사용)
    void deleteAllRepliesByIssueId(String issueId) throws SQLException;
}
