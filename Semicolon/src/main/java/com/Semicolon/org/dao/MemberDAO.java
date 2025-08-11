package com.Semicolon.org.dao;

import com.Semicolon.org.dto.MemberDTO;
import java.util.List;

public interface MemberDAO {

    /**
     * 특정 조직에 속한 모든 멤버 목록을 가져옵니다.
     * @param orId 조직 ID
     * @return 해당 조직의 멤버 목록
     */
    List<MemberDTO> selectMembersByOrId(String orId);

    /**
     * 특정 멤버 ID에 해당하는 멤버 정보를 삭제합니다.
     * @param engId 멤버 ID
     * @return 삭제된 행의 수
     */
    int deleteMemberByEngId(int engId);
}
