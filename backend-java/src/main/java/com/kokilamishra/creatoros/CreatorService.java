package com.kokilamishra.creatoros;

import com.kokilamishra.creatoros.CreatorModels.*;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class CreatorService {
    private static final Set<String> VALID_STAGES = Set.of("lead", "pitched", "negotiated", "signed", "delivered");
    private final List<AiTool> tools = new CopyOnWriteArrayList<>();
    private final List<Earning> earnings = new CopyOnWriteArrayList<>();
    private final List<ContentPost> posts = new CopyOnWriteArrayList<>();
    private final List<SponsorDeal> sponsors = new CopyOnWriteArrayList<>();
    private final AtomicInteger seq = new AtomicInteger(1);

    public CreatorService() {
        addTool("Sample Video Editor AI", "Video", List.of("shorts", "captions"), "https://example.com/video-ai");
        addTool("Sample Code Copilot", "Coding", List.of("ide", "reviews"), "https://example.com/copilot");
        recordEarning("Demo Video AI", 180, "USD", "confirmed", "2026-11");
        recordEarning("Demo Code Copilot", 310, "USD", "confirmed", "2026-12");
        recordEarning("Demo Audio Lab", 95, "USD", "pending", "2026-12");
        addSponsor("Sample Cloud Co.", "signed", 800);
        addSponsor("Demo DevTools", "negotiated", 550);
    }

    public AiTool addTool(String name, String category, List<String> tags, String url) {
        AiTool item = new AiTool("tool-" + seq.getAndIncrement(), name, category, tags == null ? List.of() : tags, url == null ? "" : url);
        tools.add(item);
        return item;
    }

    public List<AiTool> listTools(String category) {
        if (category == null || category.isBlank()) return tools;
        return tools.stream().filter(t -> t.category().equalsIgnoreCase(category)).toList();
    }

    public Earning recordEarning(String program, double amount, String currency, String status, String month) {
        if (amount < 0) throw new IllegalArgumentException("Amount cannot be negative");
        Earning item = new Earning("earn-" + seq.getAndIncrement(), program, amount, currency == null ? "USD" : currency, status == null ? "pending" : status, month);
        earnings.add(item);
        return item;
    }

    public List<Earning> listEarnings() { return earnings; }

    public ContentPost planContent(String title, String channel, String scheduledDate, String status) {
        ContentPost item = new ContentPost("cnt-" + seq.getAndIncrement(), title, channel, scheduledDate, status == null ? "idea" : status);
        posts.add(item);
        return item;
    }

    public List<ContentPost> listContent() { return posts; }

    public SponsorDeal addSponsor(String brand, String stage, double rate) {
        String st = stage == null ? "lead" : stage.toLowerCase();
        if (!VALID_STAGES.contains(st)) throw new IllegalArgumentException("Invalid stage: " + stage);
        SponsorDeal item = new SponsorDeal("sp-" + seq.getAndIncrement(), brand, st, rate);
        sponsors.add(item);
        return item;
    }

    public SponsorDeal updateSponsorStage(String id, String stage) {
        String st = stage.toLowerCase();
        if (!VALID_STAGES.contains(st)) throw new IllegalArgumentException("Invalid stage: " + stage);
        for (int i = 0; i < sponsors.size(); i++) {
            SponsorDeal s = sponsors.get(i);
            if (s.id().equals(id)) {
                SponsorDeal updated = new SponsorDeal(s.id(), s.brand(), st, s.rate());
                sponsors.set(i, updated);
                return updated;
            }
        }
        throw new NoSuchElementException("Sponsor not found: " + id);
    }

    public List<SponsorDeal> listSponsors() { return sponsors; }

    public EarningsSummary summary() {
        double confirmed = earnings.stream().filter(e -> "confirmed".equalsIgnoreCase(e.status())).mapToDouble(Earning::amount).sum();
        double pending = earnings.stream().filter(e -> "pending".equalsIgnoreCase(e.status())).mapToDouble(Earning::amount).sum();
        double pipeline = sponsors.stream().filter(s -> "signed".equals(s.stage()) || "delivered".equals(s.stage())).mapToDouble(SponsorDeal::rate).sum();
        return new EarningsSummary(confirmed, pending, confirmed + pending, pipeline);
    }
}
