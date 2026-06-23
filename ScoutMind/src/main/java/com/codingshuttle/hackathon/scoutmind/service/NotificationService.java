package com.codingshuttle.hackathon.scoutmind.service;

import com.codingshuttle.hackathon.scoutmind.entity.InterviewSchedule;
import com.codingshuttle.hackathon.scoutmind.entity.JobInvitation;

public interface NotificationService {
    void sendJobInvitationEmail(JobInvitation invitation);

    void sendInterviewScheduledNotification(InterviewSchedule interview);

    void sendInterviewRescheduledNotification(InterviewSchedule interview);

    void sendInterviewCancelledNotification(InterviewSchedule interview, String reason);
}
