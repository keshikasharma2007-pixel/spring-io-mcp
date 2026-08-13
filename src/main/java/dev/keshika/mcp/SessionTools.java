package dev.keshika.mcp;


import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.asm.TypeReference;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;


@Component
public class SessionTools {
    private static final Logger log = LoggerFactory.getLogger(SessionTools.class);
    private List<Session> sessions = new ArrayList<>();
    private final ObjectMapper objectMapper;

    public SessionTools(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Tool(name = "spring-io-sessions_from_Spring_IO_2026")
    public List<Session> findAllSessions() {
        return sessions;
    }

    @PostConstruct
    private void init() {
        log.info("loading_sessions_from_Spring_IO_2026");
        try(InputStream inputStream = TypeReference.class.getResourceAsStream("/sessions.json")) {
            var conference = objectMapper.readValue(inputStream, Conference.class);
            this.sessions = conference.sessions();

        } catch (IOException e) {
            throw new RuntimeException("failed to read sessions from JSON");
        }
    }

}
