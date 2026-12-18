package com.clancompanion.plugin;

import java.util.List;

/** Mirrors GET /api/plugin/admin/events's response body. */
class AdminEventsResponse extends ClanSiteApiClient.ApiResponse
{
	List<AdminEvent> events;
}
