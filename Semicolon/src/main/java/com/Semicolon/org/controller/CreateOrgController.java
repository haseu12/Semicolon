package com.Semicolon.org.controller;

import com.Semicolon.org.dto.CreateOrgDTO;
import com.Semicolon.org.service.CreateOrgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession; // HttpSession import 추가

@Controller
@RequestMapping("/org") // 클래스 레벨에 공통 URL 경로 추가
public class CreateOrgController {

    @Autowired
    private CreateOrgService createOrgService;

    /**
     * 조직 생성 페이지를 보여주는 메서드
     * GET /project/org/create
     * @return 조직 생성 페이지 view name
     */
    @GetMapping("/create")
    public String showCreateOrgPage() {
        return "organization/createOrg"; // 반환하는 view의 경로를 정확히 명시하는 것이 좋습니다.
    }

    @PostMapping("/create") // POST 경로를 /create로 통일
    public String createOrganization(CreateOrgDTO organization, HttpSession session, Model model) {
        
        // 1. 세션에서 로그인한 사용자 ID 가져오기
        // 실제 세션에 저장된 속성 이름("loggedInUserId")으로 변경해야 합니다.
        String loggedInUserId = (String) session.getAttribute("loggedInUserId");

        if (loggedInUserId == null) {
            // 로그인 정보가 없으면 로그인 페이지로 리다이렉트
            return "redirect:/login"; 
        }
        
        // 2. DTO에 필요한 정보 설정
        organization.setMemberId(loggedInUserId); // 세션에서 가져온 ID 설정
        organization.setMemberRole("Creator");    // 생성자 역할은 'Creator'로 고정
        organization.setMemberStatus("Accept"); // 생성자 상태는 'Accept'로 고정
        
        // 공개 여부 값을 'Y' 또는 'N'으로 변환 (필요 시)
        // String isPublicValue = "public".equals(organization.getOrIsPublic()) ? "Y" : "N";
        // organization.setOrIsPublic(isPublicValue);

        // 3. 서비스 호출
        try {
            createOrgService.createOrganizationAndMembers(organization);
            // 성공 메시지는 RedirectAttributes를 사용하는 것이 더 좋습니다.
            // 여기서는 간단하게 모델에 추가합니다.
            model.addAttribute("message", "조직이 성공적으로 생성되었습니다.");
            return "redirect:/mainPage"; // 성공 시 메인 페이지로 리다이렉트

        } catch (Exception e) {
            // 에러 로깅 (실제 운영 코드에서는 로거를 사용해야 합니다)
            System.err.println("조직 생성 실패: " + e.getMessage());
            
            model.addAttribute("error", "조직 생성에 실패했습니다. 다시 시도해 주세요.");
            return "organization/createOrg"; // 실패 시 생성 페이지로 돌아감
        }
    }
}
