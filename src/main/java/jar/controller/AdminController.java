package jar.controller;



import jar.dto.DashboardVisitDto;
import jar.dto.VisitHistoryDto;
import jar.model.Visit;
import jar.model.VisitStatus;
import jar.repository.VisitRepository;
import jar.service.VisitorService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private VisitRepository visitRepository;

    @Autowired
    private VisitorService visitorService;

    // Inject ObjectMapper to handle JSON conversion
    @Autowired
    private ObjectMapper objectMapper;

    @GetMapping("/dashboard")
    public String getDashboard(Model model) throws JsonProcessingException {
        List<Visit> checkedInVisits = visitRepository.findAll().stream()
                .filter(visit -> visit.getStatus() == VisitStatus.CHECKED_IN)
                .sorted(Comparator.comparing(Visit::getCheckInTime).reversed())
                .collect(Collectors.toList());

        // Convert entities to our new DTOs
        List<DashboardVisitDto> visitDtos = checkedInVisits.stream()
                .map(DashboardVisitDto::fromEntity)
                .collect(Collectors.toList());

        // Convert the DTO list to a JSON string and add it to the model
        model.addAttribute("visitsJson", objectMapper.writeValueAsString(visitDtos));
        return "admin-dashboard";
    }

    @PostMapping("/checkout/{visitId}")
    @ResponseBody
    public ResponseEntity<String> checkOutVisitor(@PathVariable Long visitId) {
        visitorService.checkOutVisitor(visitId);
        return ResponseEntity.ok("Visitor checked out successfully.");
    }

    @GetMapping("/history")
    public String getHistoryPage() {
        return "visitor-history";
    }

    @GetMapping("/api/history")
    @ResponseBody
    public List<VisitHistoryDto> getVisitHistory() {
        return visitRepository.findAll().stream()
                .sorted(Comparator.comparing(Visit::getId).reversed())
                .map(VisitHistoryDto::fromEntity)
                .collect(Collectors.toList());
    }
}
