package com.Semicolon.org.dao;

import com.Semicolon.org.dto.CreateOrgDTO;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.Map;
@Mapper
@Repository
public interface CreateOrgDAO {

    /**
     * 새로운 조직 정보를 데이터베이스에 삽입합니다.
     * @param dto 조직 정보를 담고 있는 CreateOrgDTO 객체
     * @return 삽입된 행의 수
     */
    int createOrganization(CreateOrgDTO dto);

    /**
     * 조직 멤버 정보를 데이터베이스에 삽입합니다.
     * @param params 멤버 정보를 담고 있는 Map 객체
     * @return 삽입된 행의 수
     */
    int insertOrgMember(Map<String, Object> params);

    /**
     * 조직 초대 정보를 데이터베이스에 삽입합니다.
     * @param params 초대 정보를 담고 있는 Map 객체
     * @return 삽입된 행의 수
     */
    int insertInvitation(Map<String, Object> params);
}
