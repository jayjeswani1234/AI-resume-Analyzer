package com.codingshuttle.hackathon.scoutmind.service;

import com.codingshuttle.hackathon.scoutmind.entity.InterviewSchedule;

public interface CalendarInviteService {
    String generateScheduleInvite(InterviewSchedule interview);

    String generateRescheduleInvite(InterviewSchedule interview);

    String generateCancelInvite(InterviewSchedule interview);
}
