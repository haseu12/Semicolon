package com.Semicolon.dao;

import com.Semicolon.dto.CalendarDto;
import java.sql.SQLException;
import java.util.List;

public interface CalendarDAO {
    void insertCalendar(CalendarDto calendarDto) throws SQLException;
    List<CalendarDto> getAllCalendars() throws SQLException;
    CalendarDto getCalendarById(int calendarId) throws SQLException;
    void updateCalendar(CalendarDto calendarDto) throws SQLException;
    void deleteCalendar(int calendarId) throws SQLException;
}