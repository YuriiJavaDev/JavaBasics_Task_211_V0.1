package com.yurii.pavlenko;

import java.time.LocalDateTime;

/**
 * Secret operation timing utility.
 * Description: Adjusts a mission briefing time by adding hours and subtracting minutes.
 */
public class Solution {

    public static void main(String[] args) {
        // Initial mission briefing: June 1, 2025, at 14:00 (2:00 PM)
        LocalDateTime missionBriefing = LocalDateTime.of(2025, 6, 1, 14, 0);

        // Apply time changes: add 2 hours and subtract 30 minutes
        // We chain the methods because each returns a new LocalDateTime object
        LocalDateTime finalMissionTime = missionBriefing.plusHours(2).minusMinutes(30);

        // Display the final start time for the agents
        System.out.println("Final Mission Start Time: " + finalMissionTime);
    }
}