package com.eazybytes.openAI.tools;

import com.eazybytes.openAI.entity.HelpDeskTicket;
import com.eazybytes.openAI.model.TicketRequest;
import com.eazybytes.openAI.repository.HelpDeskTicketRepository;
import com.eazybytes.openAI.service.HelpDeskTicketService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.model.ToolContext;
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

    @Tool(name="createTicket",description = "Create a support ticket",returnDirect = true)
    String createTicket(@ToolParam(description = "Details to create Support ticket") TicketRequest ticketRequest, ToolContext toolContext) {
    String username=(String) toolContext.getContext().get("username");
    HelpDeskTicket savedTicket = service.createTicket(ticketRequest, username);
        return "Ticket # "+savedTicket.getId()+" Created Successfully for user "+savedTicket.getUsername();
    }

    @Tool(name="getTicketStatus",description = "Get the status of the ticket")
    List<HelpDeskTicket> getTicketStatus(ToolContext toolContext) {
        String username=(String) toolContext.getContext().get("username");
//        throw new RuntimeException("Unable to fetch ticket status");
        return service.getTicketsByUsername(username);
    }
}
