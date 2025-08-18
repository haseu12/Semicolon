package com.Semicolon.cmnt.dao;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.Semicolon.cmnt.command.PageMaker;
import com.Semicolon.cmnt.dto.BoardVO;
@Mapper
public interface BoardDAO {

	List<BoardVO> selectSearchBoardList(PageMaker pageMaker) throws SQLException;

	int selectSearchBoardListCount(PageMaker pageMaker) throws SQLException;

	BoardVO selectBoardByFno(int fno) throws SQLException;

	void insertBoard(BoardVO board) throws SQLException;

	void updateBoard(BoardVO board) throws SQLException;

	void deleteBoard(int fno) throws SQLException;

	void increaseViewCnt(int fno) throws SQLException;

	int selectBoardSeqNext() throws SQLException;
}
