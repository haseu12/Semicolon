package com.Semicolon.org.service;

import com.Semicolon.org.dao.MemberDAO;
import com.Semicolon.org.dto.MemberDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * MemberService 인터페이스의 구현체
 */
@Service
public class MemberServiceImpl implements MemberService {

    @Autowired
    private MemberDAO memberDAO;

    /**
     * 특정 조직에 속한 모든 멤버의 정보를 가져오는 메소드
     * DAO의 selectMembersByOrId 메소드를 호출하여 결과를 반환합니다.
     * 추가적인 비즈니스 로직(예: 데이터 가공, 권한 확인 등)이 필요한 경우 여기에 구현합니다.
     * @param orId 조직 ID
     * @return 해당 조직의 멤버 목록
     */
    @Override
    public List<MemberDTO> getMembersByOrId(String orId) {
        // 비즈니스 로직 추가 가능:
        // 예: orId가 유효한지 검증하는 로직
        // 예: 현재 로그인한 사용자가 이 조직의 멤버를 조회할 권한이 있는지 확인하는 로직
        return memberDAO.selectMembersByOrId(orId);
    }

    /**
     * 특정 멤버를 삭제하는 메소드
     * DAO의 deleteMemberByEngId 메소드를 호출하고, 삭제된 행의 수를 확인하여 성공 여부를 반환합니다.
     * @param engId 멤버 ID
     * @return 삭제 성공 여부 (true/false)
     */
    @Override
    public boolean removeMemberByEngId(int engId) {
        // 비즈니스 로직 추가 가능:
        // 예: 삭제 권한이 있는지 확인하는 로직
        // 예: 삭제하기 전에 다른 테이블과의 연관 관계를 확인하는 로직
        int deletedRows = memberDAO.deleteMemberByEngId(engId);
        return deletedRows > 0;
    }
}
