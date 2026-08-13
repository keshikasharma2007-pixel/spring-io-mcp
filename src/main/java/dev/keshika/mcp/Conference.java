package dev.keshika.mcp;

import java.util.List;

public record Conference(String neame, Integer year, String[] dates, String location,
                         List<Session> sessions) {
}
