package com.Semicolon.controller;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Semicolon.dto.IssueDto;
import com.Semicolon.service.IssueService;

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
     * POST 요청으로 JSON 데이터를 받아 DB에 저장합니다.
     */
    @PostMapping // @RequestMapping("/main/issuelist") 경로를 그대로 사용
    @ResponseBody // JSON 데이터를 응답으로 반환하기 위해 필요
    public Map<String, String> createIssue(@RequestBody IssueDto newIssue) {
        try {
            // Service를 통해 DB에 새 이슈 등록
            issueService.createNewIssue(newIssue);
            // 성공 시 JSON 응답 반환
            return Collections.singletonMap("message", "새 이슈가 성공적으로 등록되었습니다.");
        } catch (SQLException e) {
            e.printStackTrace();
            // 오류 발생 시 JSON 에러 응답 반환
            return Collections.singletonMap("error", "이슈 등록 중 오류가 발생했습니다.");
        }
    }
}