package com.kokilamishra.creatoros;

import com.kokilamishra.creatoros.CreatorModels.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CreatorController {
    private final CreatorService service;

    public CreatorController(CreatorService service) {
        this.service = service;
    }

    @GetMapping("/summary")
    public EarningsSummary summary() { return service.summary(); }

    @GetMapping("/tools")
    public List<AiTool> tools(@RequestParam(required = false) String category) { return service.listTools(category); }

    @PostMapping("/tools")
    public AiTool addTool(@RequestBody AiTool body) {
        return service.addTool(body.name(), body.category(), body.tags(), body.url());
    }

    @GetMapping("/earnings")
    public List<Earning> earnings() { return service.listEarnings(); }

    @PostMapping("/earnings")
    public Earning addEarning(@RequestBody Earning body) {
        return service.recordEarning(body.program(), body.amount(), body.currency(), body.status(), body.month());
    }

    @GetMapping("/content")
    public List<ContentPost> content() { return service.listContent(); }

    @PostMapping("/content")
    public ContentPost addContent(@RequestBody ContentPost body) {
        return service.planContent(body.title(), body.channel(), body.scheduledDate(), body.status());
    }

    @GetMapping("/sponsors")
    public List<SponsorDeal> sponsors() { return service.listSponsors(); }

    @PostMapping("/sponsors")
    public SponsorDeal addSponsor(@RequestBody SponsorDeal body) {
        return service.addSponsor(body.brand(), body.stage(), body.rate());
    }

    @PatchMapping("/sponsors/{id}/stage")
    public SponsorDeal moveSponsor(@PathVariable String id, @RequestBody Map<String, String> body) {
        return service.updateSponsorStage(id, body.getOrDefault("stage", "lead"));
    }
}
