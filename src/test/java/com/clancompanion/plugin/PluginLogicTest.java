package com.clancompanion.plugin;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import net.runelite.api.Skill;
import java.awt.Component;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import org.junit.Test;

public class PluginLogicTest
{
	@Test
	public void accountTypesMapToValuesTheSiteAccepts()
	{
		assertEquals("normal", ClanCompanionPlugin.siteAccountType(0));
		assertEquals("ironman", ClanCompanionPlugin.siteAccountType(1));
		assertEquals("ultimate_ironman", ClanCompanionPlugin.siteAccountType(2));
		assertEquals("hardcore_ironman", ClanCompanionPlugin.siteAccountType(3));
		assertEquals("group_ironman", ClanCompanionPlugin.siteAccountType(4));
		assertEquals("group_ironman", ClanCompanionPlugin.siteAccountType(5));
		assertEquals("group_ironman", ClanCompanionPlugin.siteAccountType(6));
		assertNull(ClanCompanionPlugin.siteAccountType(99));
	}

	@Test
	public void levelUpNeedsABaselineFirst()
	{
		PluginEventTracker tracker = new PluginEventTracker();
		assertEquals(-1, tracker.onStatChanged(Skill.FISHING, 70));
		assertEquals(-1, tracker.onStatChanged(Skill.FISHING, 70));
		assertEquals(71, tracker.onStatChanged(Skill.FISHING, 71));
	}

	@Test
	public void chatMatchersIgnoreMessagesBeforeLogin()
	{
		PluginEventTracker tracker = new PluginEventTracker();
		assertNull(tracker.matchKc("Your Zulrah kill count is: 100."));
		assertNull(tracker.matchClueTier("You have completed 5 elite Treasure Trails."));
		assertFalse(tracker.isPetMessage("You have a funny feeling like you're being followed."));
	}

	@Test
	public void kcMilestonesAreMultiplesOfFifty() throws Exception
	{
		PluginEventTracker tracker = loggedIn();
		PluginEventTracker.KcMatch kc = tracker.matchKc("Your Zulrah kill count is: 1,050.");
		assertNotNull(kc);
		assertEquals("Zulrah", kc.boss);
		assertEquals(1050, kc.kc);
		assertNull(tracker.matchKc("Your Zulrah kill count is: 1,051."));
	}

	@Test
	public void clueAndPetMessages() throws Exception
	{
		PluginEventTracker tracker = loggedIn();
		assertEquals("elite", tracker.matchClueTier("You have completed 5 elite Treasure Trails."));
		assertTrue(tracker.isPetMessage("You have a funny feeling like you're being followed."));
		assertTrue(tracker.isPetMessage("You feel something weird sneaking into your backpack."));
	}

	@Test
	public void themesFallBackToMoss()
	{
		assertEquals(Theme.TIDE, Theme.fromKey("tide"));
		assertEquals(Theme.MOSS, Theme.fromKey("unknown"));
		assertEquals(Theme.MOSS, Theme.fromKey(null));
	}

	@Test
	public void sidebarIconIsBundled()
	{
		java.awt.image.BufferedImage icon = net.runelite.client.util.ImageUtil.loadImageResource(ClanCompanionPlugin.class, "panel_icon.png");
		assertEquals(16, icon.getWidth());
		assertEquals(16, icon.getHeight());
	}

	private static PluginEventTracker loggedIn() throws InterruptedException
	{
		PluginEventTracker tracker = new PluginEventTracker();
		tracker.onLogin();
		// onLogin opens a 2-second grace window against replayed chat.
		Thread.sleep(2100);
		return tracker;
	}

	@Test
	public void serverTextIsNeverRenderedAsHtml()
	{
		JLabel label = ClanCompanionPanel.plainText(new JLabel("<html><b>Hi</b>"));
		assertEquals(Boolean.TRUE, label.getClientProperty("html.disable"));

		JPanel message = ClanCompanionPanel.plainMessage("Mark <html><img src=x> as paid?\nSecond line");
		assertEquals(2, message.getComponentCount());
		for (Component c : message.getComponents())
		{
			assertEquals(Boolean.TRUE, ((JComponent) c).getClientProperty("html.disable"));
		}
		assertEquals("Mark <html><img src=x> as paid?", ((JLabel) message.getComponent(0)).getText());
	}

	@Test
	public void womLinkPointsAtTheCompetitionPage()
	{
		assertEquals("https://wiseoldman.net/competitions/1234", ClanCompanionPanel.womCompetitionUrl(1234));
		assertNull(ClanCompanionPanel.womCompetitionUrl(0));
	}

	@Test
	public void checkInLinkStaysOnTheClanSite()
	{
		assertEquals("https://www.gn0mehome.com/events/abc/signup",
			ClanCompanionPanel.checkInUrl("https://www.gn0mehome.com", "/events/abc/signup"));
		assertNull(ClanCompanionPanel.checkInUrl("https://www.gn0mehome.com", "//evil.example/x"));
		assertNull(ClanCompanionPanel.checkInUrl("https://www.gn0mehome.com", "https://evil.example/x"));
		assertNull(ClanCompanionPanel.checkInUrl("https://www.gn0mehome.com", "/\\evil.example"));
		assertNull(ClanCompanionPanel.checkInUrl("https://www.gn0mehome.com", null));
		assertNull(ClanCompanionPanel.checkInUrl("", "/events/abc/signup"));
	}

	@Test
	public void aBurstOfFinishedQuestsIsTheQuestLogNotCompletions()
	{
		assertFalse(PluginEventTracker.isQuestLogResync(1));
		assertFalse(PluginEventTracker.isQuestLogResync(2));
		assertTrue(PluginEventTracker.isQuestLogResync(3));
		assertTrue(PluginEventTracker.isQuestLogResync(17));
	}
}
