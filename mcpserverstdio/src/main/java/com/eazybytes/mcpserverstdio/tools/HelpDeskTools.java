package com.eazybytes.mcpserverstdio.tools;

import com.eazybytes.mcpserverstdio.entity.HelpDeskTicket;
import com.eazybytes.mcpserverstdio.model.TicketRequest;
import com.eazybytes.mcpserverstdio.service.HelpDeskTicketService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Component
@RequiredArgsConstructor
public class HelpDeskTools {

    private static final Logger LOGGER = LoggerFactory.getLogger(HelpDeskTools.class);
    private final HelpDeskTicketService service;

    @Tool(name="createTicket",description = "Create a support ticket")
    String createTicket(@ToolParam(description = "Details to create Support ticket") TicketRequest ticketRequest) {
        HelpDeskTicket savedTicket = service.createTicket(ticketRequest);
        return "Ticket # "+savedTicket.getId()+" Created Successfully for user "+savedTicket.getUsername();
    }

    @Tool(name="getTicketStatus",description = "Get the status of the ticket")
    List<HelpDeskTicket> getTicketStatus(@ToolParam(description = "Details to create Support ticket") String username) {
        return service.getTicketsByUsername(username);
    }
}
