package com.Semicolon.org.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.Semicolon.org.dto.CreateOrgDTO;
import com.Semicolon.org.service.CreateOrgService;

@Controller
@RequestMapping("/org")
public class CreateOrgController {

    @Autowired
    private CreateOrgService createOrgService;

    @GetMapping("/create")
    public String showCreateOrgPage() {
        return "organization/createOrg";
    }

    @PostMapping("/create")
    public ModelAndView createOrganization(
            CreateOrgDTO organization,
            @RequestParam(value = "memberInvite", required = false) String memberInviteStr
    ) {
        String publicStatus = "공개".equals(organization.getOrIsPublic()) ? "Y" : "N";
        organization.setOrIsPublic(publicStatus);
        
        //organization.setMemberId(로그인한_사용자_ID); 
        organization.setMemberRole("관리자");

        List<String> invitedMembersList = null;
        if (memberInviteStr != null && !memberInviteStr.isEmpty()) {
            invitedMembersList = Arrays.asList(memberInviteStr.split(","));
        }
        organization.setInvitedMembers(invitedMembersList);

        createOrgService.createOrganization(organization);

        ModelAndView mav = new ModelAndView("redirect:/org/myorg");
        return mav;
    }
}