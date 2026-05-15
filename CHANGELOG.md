## Version 1.0.0

### Features
- Added `/tpa <player>` command to request teleportation to another player.
- Added `/tphere <player>` command to request another player to teleport to you.
- Added `/tpaccept` command to accept incoming teleport requests.
- Added `/tpadeny` command to deny incoming teleport requests.
- Added `/sethome` to set your personal home location.
- Added `/home` to teleport back to your saved home location.

### Technical
- Added basic structure for Teleport CE server-side addon.
- Teleport requests automatically expire after 60 seconds.
- Requests prevent cross-dimension teleportation.
