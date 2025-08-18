package com.Semicolon.pms.controller;

import java.util.Collections;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.Semicolon.cmnt.dto.MemberVO; // 로그인 유저 정보를 위해 import
import com.Semicolon.pms.dto.IssueReplyDTO;
import com.Semicolon.pms.service.IssueReplyService; // 별도의 ReplyService를 만드는 것이 좋습니다.

@Controller
@RequestMapping("/replies/issue")
public class IssueReplyController {

    // IssueReplyService를 별도로 만들어 주입하는 것을 권장합니다.
    // 여기서는 설명을 위해 DAO를 직접 호출하는 예시를 보여드릴 수 있으나,
    // 계층 구조를 위해 Service를 만드는 것이 좋습니다.
    // 우선은 Service가 있다고 가정하고 코드를 작성합니다.
    @Autowired
    private IssueReplyService issueReplyService;

    @PostMapping("")
    public ResponseEntity<Map<String, String>> addIssueReply(@RequestBody IssueReplyDTO reply, HttpSession session) {
        
        // MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");
        // if (loginUser == null) {
        //     return new ResponseEntity<>(Collections.singletonMap("error", "로그인이 필요합니다."), HttpStatus.UNAUTHORIZED);
        // }
        // reply.setUserId(loginUser.getId());
        
        try {
            issueReplyService.addReply(reply);
            return new ResponseEntity<>(Collections.singletonMap("message", "댓글이 등록되었습니다."), HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(Collections.singletonMap("error", "댓글 등록에 실패했습니다."), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{replyNumber}")
    public ResponseEntity<Map<String, String>> deleteIssueReply(@PathVariable String replyNumber, HttpSession session) {
        
        // MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");
        // if (loginUser == null) {
        //     return new ResponseEntity<>(Collections.singletonMap("error", "로그인이 필요합니다."), HttpStatus.UNAUTHORIZED);
        // }
        
        // Optional: 댓글 작성자와 로그인 유저가 같은지 확인하는 로직 추가
        
        try {
            issueReplyService.deleteReply(replyNumber);
            return new ResponseEntity<>(Collections.singletonMap("message", "댓글이 삭제되었습니다."), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(Collections.singletonMap("error", "댓글 삭제에 실패했습니다."), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
