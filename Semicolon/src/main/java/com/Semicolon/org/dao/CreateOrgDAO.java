package com.Semicolon.org.dao;

import com.Semicolon.org.dto.CreateOrgDTO;
import java.util.Map;

public interface CreateOrgDAO {
    void createOrganization(CreateOrgDTO organization);
    void insertInvitedMember(Map<String, Object> params);
}