package com.kokilamishra.creatoros;

import java.util.List;

public class CreatorModels {
    public record AiTool(String id, String name, String category, List<String> tags, String url) {}
    public record Earning(String id, String program, double amount, String currency, String status, String month) {}
    public record ContentPost(String id, String title, String channel, String scheduledDate, String status) {}
    public record SponsorDeal(String id, String brand, String stage, double rate) {}
    public record EarningsSummary(double confirmed, double pending, double total, double signedPipeline) {}
}
