package com.clancompanion.plugin;

/** One row from GET /api/plugin/admin/events -- a current or upcoming event with its check-in code. */
class AdminEvent
{
	String id;
	String title;
	/** ISO-8601 start time. */
	String startTime;
	String location;
	/** Null when anyone can check in without a code. */
	String checkInCode;
	/** The event's check-in page, relative to the clan website (e.g. /events/abc/signup). */
	String checkInPath;
}
