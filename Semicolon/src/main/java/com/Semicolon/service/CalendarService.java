package com.Semicolon.service;

import com.Semicolon.dto.CalendarDto;
import java.sql.SQLException;
import java.util.List;

public interface CalendarService {
    void addCalendar(CalendarDto calendarDto) throws SQLException;
    List<CalendarDto> getAllCalendars() throws SQLException;
    CalendarDto getCalendarById(int calendarId) throws SQLException;
    void updateCalendar(CalendarDto calendarDto) throws SQLException;
    void deleteCalendar(int calendarId) throws SQLException;
}