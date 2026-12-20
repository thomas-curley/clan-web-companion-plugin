# Clan Web Companion

Connects RuneLite to your Old School RuneScape clan's website. It works with any clan
website that serves the Clan Web Companion plugin API (the `/api/plugin/*` routes), for example
[Gn0me Home](https://www.gn0mehome.com). Nothing about any particular clan is built in: you
enter your clan website's address, and the clan's name and colour theme come from the
website.

## What it does

A **Clan Web Companion** panel in RuneLite's sidebar shows:

- **Upcoming events** for the next week, with one-click **check-in** (including events that
  need a code word) and an undo if you checked in by mistake.
- **Announcements** from the clan, and a tray notification when a new one is posted.
- **Skill/Boss of the Week** standings, with your own placement and a link to the full
  standings on Wise Old Man.
- Any **prizes you're still owed**.
- **Staff tools**, only for ranks the site allows: the unpaid-payouts list (mark a prize
  paid, with an optional screenshot as proof), the admin backlog, each event's check-in
  code with buttons to copy the code or the check-in link, and a step-by-step guide
  that highlights each field while you create a clan event in the in-game Clan Events
  interface. The guide only highlights. It never clicks or types for you.

It can also share your own achievements with the site, so the clan can celebrate them
(for example, with a post in the clan's Discord). You choose which under **Share with the
clan** in the settings:

| Achievement | Shared by default |
| --- | --- |
| Boss kill-count milestones (every 50 kills) | No |
| Pets | No |
| Level-ups | No |
| Quest completions | No |
| Clue scrolls | No |

Tray notifications are only about your clan: new events, announcements and prizes you're
owed, plus an optional admin-backlog notification for staff (off by default). You can
turn each one off under **Clan notifications**.

## Setting it up

You need an account on your clan's website. For check-ins, the site may also
require your RSN to be verified there.

1. Enable the plugin and open its settings (wrench icon).
2. Enter your clan website's address under **Clan website URL**, for example
   `https://www.gn0mehome.com`. Your clan's staff can tell you what to enter. Use the exact
   address the site ends up on: if it redirects (say from `example.com` to
   `www.example.com`), the panel tells you the address to use instead.
3. Open the **Clan Web Companion** panel in the sidebar and click **Link this client**. Your
   browser opens the site's approval page. If it doesn't, the panel shows the address to
   visit.
4. Sign in if asked, check that the code on the page matches the one in the panel, and
   click **Approve**.
5. The panel connects by itself within a few seconds. From then on it shows your clan's
   own name and colours.

**Clan owners:** the first person with permission to manage plugin settings on the site sees
a **Set up your clan** card in the panel, to pick the clan name and colour theme every
member's plugin uses.

There's no key to copy. The plugin stores its link in RuneLite's settings as a secret
value, and only ever sends it to the website that issued it: changing the Clan website URL
unlinks the client. To unlink, revoke the client from your account page on the site, or
clear **Linked client key** in the plugin settings.

## What data it sends, and why

The plugin only talks to the clan website you enter under **Clan website URL**; nothing is
sent anywhere until you enter one and link your account. It sends data about **your own
logged-in account only**. It never reads or sends other players' chat, names, gear or locations.

| When | What is sent | Why |
| --- | --- | --- |
| Every 5 minutes (adjustable, 5–60) | Your link token | To fetch your events, announcements, standings and prizes |
| When you level up, if **Level-ups** sharing is on (off by default) | Skill name and new level | Sharing it with the clan (for example, a post in the clan's Discord) |
| When you finish a quest, if **Quest completions** sharing is on (off by default) | Quest name | Sharing it with the clan |
| Every 50 kills of a boss, if **Boss KC milestones** sharing is on (off by default) | Boss name and kill count | Sharing it with the clan |
| When you finish a clue scroll, if **Clue scrolls** sharing is on (off by default) | Clue tier | Sharing it with the clan |
| When you get a pet, if **Pets** sharing is on (off by default) | Your pet's name (from your own follower) | Sharing it with the clan |
| Every 30 minutes while logged in | Account type, combat level, total level, total XP | Your profile on the site |
| When you click Check In | The event and the code word you typed | Event attendance |
| Staff only, when you click Mark Paid | Which payout, plus a screenshot of your game screen if "Staff: attach payout screenshot" is on | Proof of payment |
| Staff only, guided event creation | Which event was created in-game | So the site knows it's done |

Like any website, your clan's website sees your IP address when the plugin connects. What
the website does with this data is up to whoever runs it.

## Building and running locally

Requires JDK 11 or newer.

```bash
./gradlew build    # compile and run the tests
./gradlew run      # start a development RuneLite client with this plugin loaded
```

## License

BSD 2-Clause. See [LICENSE](LICENSE).
