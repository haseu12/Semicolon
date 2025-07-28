package com.Semicolon.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// 새로 분리된 DTO 클래스들을 import 합니다.
import com.Semicolon.dto.IssueDto;
import com.Semicolon.dto.CommentDto;

@Controller
public class IssueController {

    @GetMapping("/main/issuelist")
    public String issueList(Model model) {
        System.out.println("Spring MVC IssueController: GET /main/issuelist 요청 수신.");

        List<IssueDto> issueList = new ArrayList<>();
        issueList.add(new IssueDto("ISU-220", "ISU-220 긴급 오류 발생", "Ongoing", "Critical", "Task A", "긴급 시스템 오류 발생, 즉시 처리 필요.", null));
        issueList.add(new IssueDto("ISU-210", "ISU-210 로그인 기능 개선", "Completed", "Moderate", "Task B", "사용자 경험 향상을 위한 로그인 기능 개선.", null));
        issueList.add(new IssueDto("ISU-205", "ISU-205 UI/UX 디자인 개선", "InReview", "Minor", "Task C", "메인 페이지 UI/UX 개선 작업.", null));
        issueList.add(new IssueDto("ISU-198", "ISU-198 데이터베이스 연동 문제", "Pending", "High", "Task D", "데이터베이스 연결 시 발생하는 문제점 해결.", null));

        model.addAttribute("issueList", issueList);

        return "organization/issue/issuelist";
    }

    @GetMapping("/main/issue/{issueId}")
    public String getIssueDetail(@PathVariable("issueId") String issueId, Model model) {
        System.out.println("Spring MVC IssueController: GET /main/issue/" + issueId + " 요청 수신.");

        List<CommentDto> comments = new ArrayList<>();
        comments.add(new CommentDto("Kim mimi", "2 hours ago", "댓글메시"));
        comments.add(new CommentDto("Park Chulsu", "1 hour ago", "이슈 확인했습니다. 빠르게 처리하겠습니다."));

        IssueDto issue = null;
        if ("ISU-220".equals(issueId)) {
            issue = new IssueDto("ISU-220", "ISU-220 긴급 오류 발생", "Ongoing", "Critical", "Task A", "긴급 시스템 오류 발생, 즉시 처리 필요.", comments);
        } else if ("ISU-210".equals(issueId)) {
            issue = new IssueDto("ISU-210", "ISU-210 로그인 기능 개선", "Completed", "Moderate", "Task B", "사용자 경험 향상을 위한 로그인 기능 개선.", comments);
        } else if ("ISU-205".equals(issueId)) {
            issue = new IssueDto("ISU-205", "ISU-205 UI/UX 디자인 개선", "InReview", "Minor", "Task C", "메인 페이지 UI/UX 개선 작업.", comments);
        } else if ("ISU-198".equals(issueId)) {
            issue = new IssueDto("ISU-198", "ISU-198 데이터베이스 연동 문제", "Pending", "High", "Task D", "데이터베이스 연결 시 발생하는 문제점 해결.", comments);
        } else {
            System.out.println("Issue ID not found: " + issueId);
            issue = new IssueDto(issueId, "알 수 없는 이슈", "Unknown", "None", "알 수 없는 일감", "해당 이슈를 찾을 수 없습니다.", new ArrayList<>());
        }

        model.addAttribute("issue", issue);

        return "organization/issue/issuedetail";
    }
}