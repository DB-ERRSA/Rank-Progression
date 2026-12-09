# Rank Progression

**A custom, multi-server rank progression and playtime tracking system for the ERRSA Minecraft network.**

Rank Progression is a custom plugin developed for the ERRSA Minecraft server. It introduces a milestone-based progression system that rewards players for their time spent on the server, with configurable ranks, automated rewards, leaderboards, and a unique Zenith system.

Built with a combination of **Paper** and **Velocity**, Rank Progression provides centralized player data management and consistent progression across multiple backend servers.

---

## Features

### Rank Progression
- Configurable rank milestones based on a player's total server playtime.
- Customizable rank names, icons, colors, and requirements.
- Automatic rank assignments when players reach progression milestones.
- Support for custom reward commands at each milestone.
- Cumulative rewards for newly initialized players based on their existing progression.
- LuckPerms integration for automated permission group assignments.

### Playtime Tracking
- Centralized playtime tracking across the entire server network.
- Persistent player data, including UUIDs, usernames, playtime, rank progression, and join statistics.
- Automatic playtime updates at configurable intervals.
- Player statistics accessible through in-game commands.

### Leaderboard
- Network-wide playtime leaderboard.
- Automatically updated leaderboard cache maintained by the Velocity proxy.
- Displays the top 28 players.
- Player heads with asynchronously retrieved skin profiles.
- Displays player rank, playtime, first join date, join count, and online status.
- Identifies which backend server an online player is currently connected to.
- Personal statistics displayed alongside leaderboard rankings.

### Zenith System
- A unique, network-wide progression milestone awarded to the player at the top of the playtime leaderboard.
- Automatically detects eligible players.
- Handles Zenith promotions and demotions, including offline players.
- Synchronizes Zenith status across the network.
- Includes broadcast announcements and visual effects when a new Zenith is crowned.

### Network Compatibility
- Designed for multi-server Minecraft networks using Velocity.
- Centralized data management on the proxy.
- Lightweight plugin messaging between Paper and Velocity.
- Supports player synchronization and data transfers between backend servers.

---

## Architecture

Rank Progression is split into two separate components:

| Component | Platform | Responsibility |
|---|---|---|
| Rank Progression Paper | Paper | Player-facing features, GUIs, commands, rank assignments, and reward execution. |
| Rank Progression Proxy | Velocity | Centralized player data, playtime tracking, leaderboard generation, and network-wide progression management. |

The Paper component communicates with the Velocity component through a dedicated plugin messaging channel:

`rankprogression:main`

This architecture allows player progression data to remain consistent regardless of which backend server a player is connected to.

---

## Commands

| Command | Alias | Description |
|---|---|---|
| `/playtime` | `/pt` | Displays personal playtime statistics. |
| `/playtime top` | `/pt top` `/pt leaderboard` | Opens the network-wide playtime leaderboard. |
| `/progression` | | Opens the rank progression GUI. |
| `/syncrankprogression` | | Synchronizes existing player data with the proxy. |
| `/exportplaytimedata` | | Exports player playtime data for analytics. |

---

## Permissions

| Permission | Description |
|---|---|
| `rankprogression.playtime` | Allows access to the `/playtime` command. |
| `rankprogression.progression` | Allows access to the `/progression` command. |
| `rankprogression.syncrankprogression` | Allows access to the `/syncrankprogression` command. |
| `rankprogression.exportplaytimedata` | Allows access to the `/exportplaytimedata` command. |
| `rankprogression.autopromote` | Allows automatic playtime tracking and progression checks. |

Permissions are intended to be managed through LuckPerms.

---

## Configuration

### Paper Server

Plugin and server specific settings are configurable through the Paper plugin config.

```yaml
# =========================================
# Rank Progression Configuration Paper v1.0
# =========================================

# The name for the paper server
# WARNING - Renaming this with existing player data will double their playtime
server-name: server

# How often to update playtime and check for promotions (in minutes)
check-interval: 1

# Allow promotions in server?
# If set to false, playtime is still tracked but players must connect to another server to get promoted
allow-promotions: true

# Broadcast promotions to the whole server?
# If set to false, promotion messages will only send to the player directly
broadcast-promotions: true
```

### Velocity Server

Rank milestones, requirements, rewards, icons, and colors are configurable through the Proxy plugin config.

```yaml
# ============================================
# Rank Progression Configuration Velocity v1.0
# ============================================

# LuckPerms track name
track-name: "rank_progression"

# Rank milestones
ranks:
  coal:
    requirement: 30m
    icon: "●"
    color: "&0"
    reward-text: "1 Diamond and 1 Emerald"
    reward-commands:
      - "give %player% diamond 1"
      - "give %player% emerald 1"
  iron:
    requirement: 1.5h
    icon: "▲"
    color: "&8"
    reward-text: "2 Diamonds and 2 Emeralds"
    reward-commands:
      - "give %player% diamond 2"
      - "give %player% emerald 2"
(Continued...)
```

Reward commands are executed through the server console, with `%player%` available as a player-name placeholder.

The current version of the plugin does **not** support renaming, adding, or removing ranks through the configuration file. Only the individual settings for each existing rank can be modified.

---

## Requirements

- Java 21
- Paper 1.21.4 or compatible version
- Velocity 3.4.0 or compatible version
- LuckPerms plugin installed and configured with matching ranks
- A configured Paper/Velocity network
- Both (Paper & Velocity) Rank Progression plugins installed on their respective servers

---

## Installation

1. Build both the Paper and Velocity modules or download the latest version from the release section.
2. Install the Paper JAR on each backend server.
3. Install the Proxy JAR on the Velocity proxy.
4. Start the network and allow the plugins to generate their configuration and data files.
5. Ensure LuckPerms is configured with the same set of ranks as in the plugin's Velocity config, and that the track name matches.
6. Configure rank milestones, rewards, colors, and icons as desired.

**Important:** Both components are required for the complete network-wide progression system to function correctly.

---

## Credits

**Developed by:** The ERRSA MC Dev Team

**Organization:** Embry-Riddle Student Association (ERRSA)

**Website:** https://errsa-minecraft-handbook.onrender.com/
