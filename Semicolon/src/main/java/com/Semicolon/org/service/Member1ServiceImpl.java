package com.Semicolon.org.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Semicolon.org.dao.Member1DAO;
import com.Semicolon.org.dto.Member1DTO;


@Service
public class Member1ServiceImpl implements Member1Service {

    private final Member1DAO member1DAO;

    @Autowired
    public Member1ServiceImpl(Member1DAO member1DAO) { // <-- [수정됨] @Qualifier("orgMemberDAO")를 삭제했습니다.
        this.member1DAO = member1DAO;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Member1DTO getMemberById(int engId) {
        return member1DAO.getMemberById(engId);
    }

    /**
     * {@inheritDoc}
     *
     * @Transactional 어노테이션은 이 메서드가 데이터베이스 트랜잭션 내에서 실행되도록 보장합니다.
     * 만약 여러 DB 작업이 있다면, 하나라도 실패하면 전체가 롤백됩니다.
     */
    @Override
    @Transactional
    public void deleteMember(int engId) {
        member1DAO.deleteMember(engId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public int updateMemberRole(int engId, String newRole) {
        return member1DAO.updateMemberRole(engId, newRole);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Member1DTO> searchMembersByFilter(Map<String, Object> filter) {
        return member1DAO.searchMembersByFilter(filter);
    }
}
