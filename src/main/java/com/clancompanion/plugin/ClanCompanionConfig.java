package com.clancompanion.plugin;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Range;

/**
 * Per-member settings: which clan website to use, and this member's link to
 * it. Everything clan-wide (clan name, colour theme) comes from the website
 * instead, since RuneLite config is per-user.
 */
@ConfigGroup(ClanCompanionPlugin.CONFIG_GROUP)
public interface ClanCompanionConfig extends Config
{
	@ConfigItem(
		keyName = "siteUrl",
		name = "Clan website URL",
		description = "Your clan website's address, e.g. https://www.example.com. Your clan's staff can tell you what to enter. Changing it unlinks this client.",
		position = 1
	)
	default String siteUrl()
	{
		return "";
	}

	@ConfigItem(
		keyName = "apiKey",
		name = "Linked client key",
		description = "Set automatically when you link this client from the panel. You don't need to enter anything here. Clear it to unlink.",
		secret = true,
		position = 2
	)
	default String apiKey()
	{
		return "";
	}

	@ConfigItem(
		keyName = "linkedSite",
		name = "",
		description = "The website that issued the linked client key. The key is only ever sent there.",
		hidden = true
	)
	default String linkedSite()
	{
		return "";
	}

	@Range(min = 5, max = 60)
	@ConfigItem(
		keyName = "pollIntervalMinutes",
		name = "Poll interval (minutes)",
		description = "How often to check your clan website for new events, announcements and prizes (5 minutes minimum)",
		position = 3
	)
	default int pollIntervalMinutes()
	{
		return 5;
	}

	@ConfigSection(
		name = "Clan notifications",
		description = "Tray notifications about your clan",
		position = 10
	)
	String notificationsSection = "notifications";

	@ConfigItem(
		keyName = "notifyEvents",
		name = "New events",
		description = "Notify when the clan adds an upcoming event",
		section = notificationsSection,
		position = 11
	)
	default boolean notifyEvents()
	{
		return true;
	}

	@ConfigItem(
		keyName = "notifyAnnouncements",
		name = "Announcements",
		description = "Notify when the clan posts a new announcement",
		section = notificationsSection,
		position = 12
	)
	default boolean notifyAnnouncements()
	{
		return true;
	}

	@ConfigItem(
		keyName = "notifyPrizes",
		name = "My unpaid prizes",
		description = "Notify about prizes the clan still owes you",
		section = notificationsSection,
		position = 13
	)
	default boolean notifyPrizes()
	{
		return true;
	}

	@ConfigItem(
		keyName = "notifyAdmin",
		name = "Staff: admin backlog",
		description = "Notify staff when unpaid payouts or items to review change",
		section = notificationsSection,
		position = 14
	)
	default boolean notifyAdmin()
	{
		return false;
	}

	@ConfigSection(
		name = "Share with the clan",
		description = "Which of your own achievements are sent to your clan website. The site may post them in the clan's Discord.",
		position = 20
	)
	String sharingSection = "sharing";

	@ConfigItem(
		keyName = "shareLevelUps",
		name = "Level-ups",
		description = "Send your level-ups to your clan website",
		section = sharingSection,
		position = 21
	)
	default boolean shareLevelUps()
	{
		return false;
	}

	@ConfigItem(
		keyName = "shareQuests",
		name = "Quest completions",
		description = "Send your quest completions to your clan website",
		section = sharingSection,
		position = 22
	)
	default boolean shareQuests()
	{
		return false;
	}

	@ConfigItem(
		keyName = "shareKcMilestones",
		name = "Boss KC milestones",
		description = "Send every 50th kill of a boss to your clan website",
		section = sharingSection,
		position = 23
	)
	default boolean shareKcMilestones()
	{
		return false;
	}

	@ConfigItem(
		keyName = "shareClueScrolls",
		name = "Clue scrolls",
		description = "Send your clue scroll completions to your clan website",
		section = sharingSection,
		position = 24
	)
	default boolean shareClueScrolls()
	{
		return false;
	}

	@ConfigItem(
		keyName = "sharePets",
		name = "Pets",
		description = "Send your pet drops to your clan website",
		section = sharingSection,
		position = 25
	)
	default boolean sharePets()
	{
		return false;
	}

	@ConfigItem(
		keyName = "attachPayoutScreenshot",
		position = 30,
		name = "Staff: attach payout screenshot",
		description = "When you mark a payout paid from the panel, capture the game screen and upload it to your clan website as proof of payment"
	)
	default boolean attachPayoutScreenshot()
	{
		return true;
	}
}
