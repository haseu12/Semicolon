package com.Semicolon.org.controller;

import com.Semicolon.org.dto.MemberDTO;
import com.Semicolon.org.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Arrays;

/**
 * 멤버 관련 웹 요청을 처리하는 컨트롤러입니다.
 * `@Controller` 어노테이션을 사용하여 스프링 MVC의 컨트롤러로 등록됩니다.
 * `@RequestMapping("/project/org/members")`를 통해 모든 하위 메서드의 URL이
 * `/project/org/members`를 기본 경로로 가지게 됩니다.
 */
@Controller
@RequestMapping("/project/org/members")
public class MemberController {

    // MemberService를 자동 주입(Dependency Injection)하여 실제 비즈니스 로직을 처리합니다.
    @Autowired
    private MemberService memberService;

    /**
     * "팀원 목록" 페이지를 로드하고, 멤버 데이터를 Model에 추가하여 뷰로 전달합니다.
     * URL: GET /project/org/members (ex: /project/org/members?orId=1)
     * `@RequestParam`을 사용하여 URL 쿼리 파라미터 `orId`를 받습니다.
     * `required = false`로 설정하여 `orId` 파라미터가 없어도 이 메서드가 호출될 수 있게 합니다.
     *
     * @param orId 조회할 조직의 ID. 이 파라미터는 선택 사항입니다.
     * @param model 뷰로 전달할 데이터를 담는 객체입니다.
     * @return 뷰 이름 ("member")을 반환하여 `/WEB-INF/views/member.jsp`를 렌더링합니다.
     */
    @GetMapping
    public String getMembersPage(@RequestParam(value = "orId", required = false) String orId, Model model) {
        List<MemberDTO> members;

        // orId가 null이거나 비어있는 경우, 테스트/개발을 위한 더미 데이터를 생성합니다.
        if (orId == null || orId.isEmpty()) {
            System.out.println("orId가 없어 Mock 데이터를 사용하여 화면을 구성합니다.");
            // 추후 MemberDTO의 생성자를 실제 필드에 맞게 수정해야 합니다.
            // 현재는 userId, memberRole, major, status 필드에 맞게 구성되었습니다.
            members = Arrays.asList(
                new MemberDTO("jaehoon123", "PM", "기획", "active"),
                new MemberDTO("qwert12", "개발자", "프론트엔드", "away"),
                new MemberDTO("asdf1234", "개발자", "프론트엔드", "away"),
                new MemberDTO("ewq4321", "개발자", "백엔드", "away"),
                new MemberDTO("qwert1324", "개발자", "백엔드", "active"),
                new MemberDTO("mimi", "개발자", "데이터 엔지니어", "active")
            );
        } else {
            System.out.println("orId = " + orId + " 를 사용하여 실제 데이터를 조회합니다.");
            // orId가 있는 경우, MemberService를 통해 데이터베이스에서 실제 데이터를 조회합니다.
            // 이 메서드는 MemberService에 구현되어 있어야 합니다.
            members = memberService.getMembersByOrId(orId);
        }

        // `members` 리스트를 "members"라는 이름으로 모델에 추가합니다.
        // 이 데이터는 JSP 파일에서 `${members}`로 접근할 수 있습니다.
        model.addAttribute("members", members);

        return "member";
    }

    // `removeMemberByEngId` 메서드는 REST API용이므로 JSP 렌더링과 관련이 없어 그대로 두었습니다.
}
