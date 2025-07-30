package com.Semicolon.controller; // 실제 프로젝트의 컨트롤러 패키지명으로 수정

import com.Semicolon.dto.IssueDto;    // IssueDto 클래스 임포트
import com.Semicolon.dto.CommentDto;  // CommentDto 클래스 임포트

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable; // 상세 페이지를 위한 PathVariable
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections; // 필요 없으면 제거
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors; // 필요 없으면 제거

@Controller
@RequestMapping("/main/issuelist")
public class IssueController {

    private static final int TOTAL_DUMMY_ISSUES = 10; // 전체 더미 이슈 개수
    private List<IssueDto> allIssues = new ArrayList<>(); // 모든 이슈를 저장할 리스트

    // 컨트롤러 초기화 시 더미 데이터 생성
    public IssueController() {
        this.allIssues = generateDummyIssues(TOTAL_DUMMY_ISSUES);
    }

    /**
     * 이슈 목록 화면을 반환합니다. (페이지네이션 제거)
     */
    @GetMapping
    public String getIssueList(Model model) {
        model.addAttribute("issueList", allIssues); // 모든 이슈 목록
        return "organization/issue/issuelist"; // 실제 JSP 경로로 수정 (예: /WEB-INF/views/organization/issue/issuelist.jsp)
    }

    /**
     * 이슈 상세 화면을 반환합니다.
     * @param issueId 조회할 이슈의 ID
     */
    @GetMapping("/{issueId}") // 예: /main/issue/ISU-001
    public String getIssueDetail(@PathVariable("issueId") String issueId, Model model) {
        // 실제로는 DB에서 issueId에 해당하는 이슈를 조회합니다.
        // 여기서는 더미 데이터에서 찾습니다.
        IssueDto issue = allIssues.stream()
                                  .filter(i -> i.getIssueId().equals(issueId))
                                  .findFirst()
                                  .orElse(null); // 이슈를 찾지 못하면 null 반환

        if (issue == null) {
            // 이슈를 찾지 못했을 경우 에러 페이지 또는 목록 페이지로 리다이렉트
            return "redirect:/main/issuelist"; // 예: 이슈 목록 페이지로 리다이렉트
        }

        model.addAttribute("issue", issue); // 상세 정보를 담은 IssueDto 객체
        return "organization/issue/issuedetail"; // 실제 JSP 경로로 수정
    }


    /**
     * 더미 이슈 데이터를 생성하는 헬퍼 메서드입니다.
     * issueContent와 comments를 더 풍부하게 만듭니다.
     */
    private List<IssueDto> generateDummyIssues(int count) {
        List<IssueDto> dummyIssues = new ArrayList<>();
        String[] statuses = {"진행 중", "완료", "검토 중", "대기 중"};
        String[] urgencies = {"Critical", "High", "Moderate", "Minor"};
        String[] taskNames = {"Task-알파", "Task-베타", "Task-감마", "Task-델타"};
        String[] users = {"김철수", "이영희", "박지성", "최수영", "정민준"};
        Random random = new Random();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        for (int i = 1; i <= count; i++) {
            String status = statuses[(i - 1) % statuses.length];
            String urgency = urgencies[(i - 1) % urgencies.length];
            String taskName = taskNames[(i - 1) % taskNames.length]; // 순수한 일감이름
            String assignedUser = users[random.nextInt(users.length)];

            // taskId를 위한 변수를 여기서 생성 (예: TSK-01, TSK-02 등)
            // 실제 프로젝트 ID는 나중에 일감 파트에서 가져올 것입니다.
            String taskId = "TSK-" + (10 + random.nextInt(20)); // 랜덤 ID (예: TSK-10 ~ TSK-29)

            List<CommentDto> comments = new ArrayList<>();
            int numComments = random.nextInt(4);
            for (int j = 0; j < numComments; j++) {
                LocalDateTime commentTime = LocalDateTime.now().minusMinutes(random.nextInt(24 * 60)).minusSeconds(random.nextInt(60));
                comments.add(new CommentDto(
                    "댓글작성자" + (j % 5 + 1),
                    commentTime.format(formatter),
                    "이슈 #" + (1000 + i) + "에 대한 " + (j + 1) + "번째 댓글입니다. 상세한 의견을 남깁니다. 현재 상태는 " + status + "입니다."
                ));
            }

            dummyIssues.add(new IssueDto(
                "ISU-" + (1000 + i), // issueId
                "이슈 제목 " + i + ": " + taskName + " 관련 버그 수정 요청", // issueName
                status, // status
                urgency, // urgency
                taskName, // taskName (순수한 일감이름만 넘깁니다)
                "이슈 내용 " + i + "입니다. 이 이슈는 " + taskName + " 프로젝트의 중요한 부분으로, " + assignedUser + "님께서 담당하고 있습니다. " +
                "현재 상태는 " + status + "이며, 긴급도는 " + urgency + "로 분류되었습니다. 상세 내용은 첨부된 문서를 참조하거나, 담당자에게 문의 바랍니다.", // issueContent
                comments, // comments 리스트
                taskId // taskId (새로 추가한 필드)
            ));
        }
        return dummyIssues;
    }
}