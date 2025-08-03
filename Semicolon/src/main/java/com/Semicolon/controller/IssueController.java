package com.Semicolon.controller;

import com.Semicolon.dto.IssueDto;
import com.Semicolon.service.IssueService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.sql.SQLException;
import java.util.List;

@Controller
@RequestMapping("/main/issuelist")
public class IssueController {

    @Autowired
    private IssueService issueService;

    /**
     * 이슈 목록 화면을 반환합니다.
     */
    @GetMapping
    public String getIssueList(Model model) {
        try {
            // DB에서 이슈 목록을 가져와 모델에 담음
            List<IssueDto> issueList = issueService.getIssueList();
            model.addAttribute("issueList", issueList);
        } catch (SQLException e) {
            e.printStackTrace();
            // 에러 처리 로직
            model.addAttribute("errorMsg", "이슈 목록을 불러오는 중 오류가 발생했습니다.");
            return "errorPage"; // 실제 에러 페이지 경로로 수정
        }
        
        return "organization/issue/issuelist";
    }

    /**
     * 새 이슈를 등록하는 요청을 처리하는 메서드
     * POST 요청으로 IssueDto 객체를 받아 DB에 저장합니다.
     */
    @PostMapping
    public String createIssue(IssueDto issue, RedirectAttributes redirectAttributes) {
        try {
            // Service를 통해 DB에 새 이슈 등록
            issueService.createNewIssue(issue);
            redirectAttributes.addFlashAttribute("successMsg", "새 이슈가 성공적으로 등록되었습니다.");
        } catch (SQLException e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("errorMsg", "이슈 등록 중 오류가 발생했습니다.");
            // 오류 발생 시 이슈 목록 페이지로 리다이렉트
            return "redirect:/main/issuelist"; 
        }
        
        // 등록 후 이슈 목록 페이지로 리다이렉트
        return "redirect:/main/issuelist";
    }

    // 이슈 상세 페이지는 필요하다면 다음과 같이 구현할 수 있습니다.
    // @GetMapping("/{issueId}")
    // public String getIssueDetail(@PathVariable("issueId") String issueId, Model model) {
    //    // DB에서 issueId로 이슈를 조회하는 Service 메소드를 호출
    //    IssueDto issue = issueService.getIssueById(issueId);
    //    model.addAttribute("issue", issue);
    //    return "organization/issue/issuedetail";
    // }
}