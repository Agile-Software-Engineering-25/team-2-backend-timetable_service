package com.ase.userservice.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.ZonedDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/schedule")
public class ScheduledEventsController {

    @GetMapping
    @Operation(summary = "Returns scheduled events (Datum als JSON-Key)", description = "Gibt einen Zeitplan zurück, bei dem das Datum als Property-Name im JSON verwendet wird")
    @ApiResponse(responseCode = "200", description = "Success", content = @Content(mediaType = "application/json", examples = @ExampleObject(name = "Beispiel", value = "{\n"
            +
            "  \"2025-07-23\": [\n" +
            "    {\n" +
            "      \"course_id\": \"de305d54-75b4-431b-adb2-eb6b9e546014\",\n" +
            "      \"room_id\": \"a4f3e1ab-003f-4b88-b4cd-6e6e22a5c9cd\",\n" +
            "      \"lecturer_id\": \"c8763eaa-e57f-49a1-bbfb-7f22d6e4a55c\",\n" +
            "      \"group_id\": \"d1a113fd-d62e-4be1-92fc-2b0977c0c20d\",\n" +
            "      \"start_time\": \"2025-07-23T10:00:00Z\",\n" +
            "      \"end_time\": \"2025-07-23T12:00:00Z\",\n" +
            "      \"title\": \"Database Systems II\"\n" +
            "    }\n" +
            "  ]\n" +
            "}")))
    @ApiResponse(responseCode = "400", description = "Invalid query data", content = @Content(examples = @ExampleObject("Invalid query parameter")))
    @ApiResponse(responseCode = "401", description = "Unauthorized", content = @Content(examples = @ExampleObject("Missing or invalid token")))
    @ApiResponse(responseCode = "403", description = "Forbidden", content = @Content(examples = @ExampleObject("Insufficient permissions")))
    @ApiResponse(responseCode = "404", description = "Not found", content = @Content(examples = @ExampleObject("No entries found")))
    @ApiResponse(responseCode = "500", description = "Error", content = @Content(examples = @ExampleObject("Internal Server Error")))
    public Map<String, List<ScheduledEntry>> getSchedule(
            @Parameter(description = "Filter nach Kurs-ID", example = "de305d54-75b4-431b-adb2-eb6b9e546014") @RequestParam(required = false) UUID courseId,

            @Parameter(description = "Filter nach Dozenten-ID", example = "c8763eaa-e57f-49a1-bbfb-7f22d6e4a55c") @RequestParam(required = false) UUID lecturerId,

            @Parameter(description = "Filter nach Raum-ID", example = "a4f3e1ab-003f-4b88-b4cd-6e6e22a5c9cd") @RequestParam(required = false) UUID roomId) {
        ScheduledEntry entry = new ScheduledEntry(
                UUID.fromString("de305d54-75b4-431b-adb2-eb6b9e546014"),
                UUID.fromString("a4f3e1ab-003f-4b88-b4cd-6e6e22a5c9cd"),
                UUID.fromString("c8763eaa-e57f-49a1-bbfb-7f22d6e4a55c"),
                UUID.fromString("d1a113fd-d62e-4be1-92fc-2b0977c0c20d"),
                ZonedDateTime.parse("2025-07-23T10:00:00Z"),
                ZonedDateTime.parse("2025-07-23T12:00:00Z"),
                "Database Systems II");

        Map<String, List<ScheduledEntry>> response = new LinkedHashMap<>();
        response.put("2025-07-23", Collections.singletonList(entry));
        return response;
    }

    public static class ScheduledEntry {
        private UUID course_id;
        private UUID room_id;
        private UUID lecturer_id;
        private UUID group_id;
        private ZonedDateTime start_time;
        private ZonedDateTime end_time;
        private String title;

        public ScheduledEntry(UUID course_id, UUID room_id, UUID lecturer_id, UUID group_id,
                ZonedDateTime start_time, ZonedDateTime end_time, String title) {
            this.course_id = course_id;
            this.room_id = room_id;
            this.lecturer_id = lecturer_id;
            this.group_id = group_id;
            this.start_time = start_time;
            this.end_time = end_time;
            this.title = title;
        }

        public UUID getCourse_id() {
            return course_id;
        }

        public UUID getRoom_id() {
            return room_id;
        }

        public UUID getLecturer_id() {
            return lecturer_id;
        }

        public UUID getGroup_id() {
            return group_id;
        }

        public ZonedDateTime getStart_time() {
            return start_time;
        }

        public ZonedDateTime getEnd_time() {
            return end_time;
        }

        public String getTitle() {
            return title;
        }
    }
}
