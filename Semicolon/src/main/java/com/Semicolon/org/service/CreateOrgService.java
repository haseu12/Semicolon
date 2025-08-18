package com.Semicolon.org.service;

import com.Semicolon.org.dto.CreateOrgDTO;

public interface CreateOrgService {
    /**
     * 새로운 조직을 생성하고, 생성자와 초대된 멤버를 등록하는 서비스 메소드
     * @param createOrgDTO 조직 정보와 초대 멤버 ID를 담고 있는 DTO
     * @return 성공 여부 (1: 성공, 0: 실패)
     */
    int createOrganizationAndMembers(CreateOrgDTO createOrgDTO);
}
