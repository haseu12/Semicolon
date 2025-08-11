package com.Semicolon.org.service;

import com.Semicolon.org.dto.MemberDTO;
import java.util.List;

/**
 * 멤버 관련 비즈니스 로직을 처리하는 서비스 인터페이스
 */
public interface MemberService {

    /**
     * 특정 조직에 속한 모든 멤버의 정보를 가져옵니다.
     * @param orId 조직 ID
     * @return 해당 조직의 멤버 목록
     */
    List<MemberDTO> getMembersByOrId(String orId);

    /**
     * 특정 멤버 ID에 해당하는 멤버를 삭제합니다.
     * @param engId 멤버 ID
     * @return 삭제 성공 여부 (true/false)
     */
    boolean removeMemberByEngId(int engId);
}
