package com.Semicolon.org.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Semicolon.org.dao.CreateOrgDAO;
import com.Semicolon.org.dto.CreateOrgDTO;

@Service
public class CreateOrgServiceImpl implements CreateOrgService {

	@Autowired
    private CreateOrgDAO createOrgDAO;

    /**
     * 새로운 조직을 생성하고, 생성자와 초대된 멤버를 등록하는 서비스 메소드
     * @param createOrgDTO 조직 정보와 초대 멤버 ID를 담고 있는 DTO
     * @return 성공 여부 (1: 성공, 0: 실패)
     */
    @Override
    @Transactional
    public int createOrganizationAndMembers(CreateOrgDTO createOrgDTO) {
        int result = 0;

        // 1. ORGANIZATION 테이블에 조직 정보 삽입
        result = createOrgDAO.createOrganization(createOrgDTO);

        // 조직 생성 실패 시 롤백 (Transactional 어노테이션에 의해 자동 처리)
        if (result == 0) {
            return 0;
        }

        // 2. 생성자 자신을 ORGANIZATION_MEMBER 테이블에 등록
        Map<String, Object> creatorParams = new HashMap<>();
        creatorParams.put("orId", createOrgDTO.getOrId()); // orId는 매퍼에서 자동으로 생성됨
        creatorParams.put("memberId", createOrgDTO.getMemberId());
        creatorParams.put("memberRole", createOrgDTO.getMemberRole());
        creatorParams.put("memberStatus", createOrgDTO.getMemberStatus());
        creatorParams.put("orManagerId", createOrgDTO.getOrManagerId());
        createOrgDAO.insertOrgMember(creatorParams);

        // 3. 초대할 멤버 목록이 존재할 경우, ORGANIZATION_INVITATION 테이블에 등록
        if (createOrgDTO.getMemberInvite() != null && !createOrgDTO.getMemberInvite().isEmpty()) {
            String[] invitedMembers = createOrgDTO.getMemberInvite().split(",");
            for (String memberId : invitedMembers) {
                Map<String, Object> inviteParams = new HashMap<>();
                inviteParams.put("orId", createOrgDTO.getOrId()); // orId는 매퍼에서 자동으로 생성됨
                inviteParams.put("memberId", memberId.trim()); // 공백 제거
                createOrgDAO.insertInvitation(inviteParams);
            }
        }

        return 1; // 모든 작업 성공
    }
}
