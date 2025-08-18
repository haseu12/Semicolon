package com.Semicolon.pms.controller;

import java.sql.SQLException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.Semicolon.pms.dto.IssueDto;
import com.Semicolon.pms.service.IssueService;
import com.Semicolon.command.PageMaker;

@Controller
@RequestMapping("/main/project")
public class IssueController {

    @Autowired
    private IssueService issueService;

    // Issue list page
    @GetMapping("/{projectId}/issuelist")
    public String getIssueList(@PathVariable("projectId") String projectId,
                               @RequestParam(value = "page", defaultValue = "1") int page,
                               @RequestParam(value = "perPageNum", defaultValue = "10") int perPageNum,
                               Model model) {
        
        System.out.println("------------------ Debugging Start ------------------");
        System.out.println("projectId received from URL: " + projectId);
        System.out.println("Current page: " + page);
        System.out.println("Items per page: " + perPageNum);
        System.out.println("----------------------------------------------");

        try {
            // Create and initialize PageMaker object
            PageMaker pageMaker = new PageMaker();
            pageMaker.setProjectId(projectId);
            pageMaker.setPage(page);
            pageMaker.setPerPageNum(perPageNum);

            // Get total issue count
            int totalCount = issueService.getTotalCountByProjectId(pageMaker.getProjectId(), pageMaker);
            
            // Set total count in PageMaker (calculates pagination)
            pageMaker.setTotalCount(totalCount);
            
            // Get issue list for the current page
            List<IssueDto> issueList = issueService.getIssueListByProjectId(pageMaker.getProjectId(), pageMaker);
            
            // Add data to the model
            model.addAttribute("issueList", issueList);
            model.addAttribute("pageMaker", pageMaker);
            model.addAttribute("projectId", projectId);

        } catch (SQLException e) {
            e.printStackTrace();
            model.addAttribute("errorMsg", "An error occurred while loading the issue list.");
            return "errorPage";
        }
        return "organization/pms/issue/issuelist";
    }

    // New issue creation (POST /main/project/{projectId}/issues)
    @PostMapping("/{projectId}/issues")
    @ResponseBody
    public Map<String, Object> createIssue(@PathVariable("projectId") String projectId,
                                           @RequestBody IssueDto newIssue) {
        Map<String, Object> response = new HashMap<>();
        try {
            newIssue.setProjectId(projectId);
            issueService.createNewIssue(newIssue);
            response.put("status", "success");
            response.put("message", "New issue successfully created.");
        } catch (SQLException e) {
            e.printStackTrace();
            response.put("status", "error");
            response.put("message", "An error occurred while creating the issue.");
        }
        return response;
    }
    
    // Issue detail page (GET /main/project/{projectId}/issuelist/{issueId})
    @GetMapping("/{projectId}/issuelist/{issueId}")
    public String getIssueDetail(@PathVariable("issueId") String issueId, Model model) {
        try {
            IssueDto issue = issueService.getIssueById(issueId);
            model.addAttribute("issue", issue);
        } catch (SQLException e) {
            e.printStackTrace();
            model.addAttribute("errorMsg", "An error occurred while loading issue details.");
            return "errorPage";
        }
        return "organization/pms/issue/issuedetail";
    }
    
    // Issue update (PUT /main/project/{projectId}/issuelist/update)
    @PutMapping("/{projectId}/issuelist/update")
    @ResponseBody
    public Map<String, String> updateIssue(@PathVariable("projectId") String projectId,
                                           @RequestBody IssueDto issueDto) {
        try {
            issueDto.setProjectId(projectId);
            issueService.updateIssue(issueDto);
            return Collections.singletonMap("message", "Issue successfully updated.");
        } catch (SQLException e) {
            e.printStackTrace();
            return Collections.singletonMap("error", "An error occurred while updating the issue.");
        }
    }
    
    // Issue delete (DELETE /main/project/{projectId}/issuelist/{issueId})
    @DeleteMapping("/{projectId}/issuelist/{issueId}")
    @ResponseBody
    public Map<String, String> deleteIssue(@PathVariable("projectId") String projectId,
                                           @PathVariable("issueId") String issueId) {
        try {
            issueService.deleteIssue(issueId);
            return Collections.singletonMap("message", "Issue successfully deleted.");
        } catch (SQLException e) {
            e.printStackTrace();
            return Collections.singletonMap("error", "An error occurred while deleting the issue.");
        }
    }
}
