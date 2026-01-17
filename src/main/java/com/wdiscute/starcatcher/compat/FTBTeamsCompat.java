package com.wdiscute.starcatcher.compat;

import com.wdiscute.starcatcher.io.FishCaughtCounter;
// TODO: Re-enable when FTB Teams Fabric API is available
// import dev.ftb.mods.ftbteams.api.Team;
// import dev.ftb.mods.ftbteams.data.TeamManagerImpl;
import net.minecraft.world.entity.player.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public class FTBTeamsCompat
{
    private static final Logger log = LoggerFactory.getLogger(FTBTeamsCompat.class);

    public static void awardToTeam(Player player, com.wdiscute.starcatcher.storage.FishProperties fp)
    {
        // TODO: Implement when FTB Teams Fabric is available
        /*
        TeamManagerImpl teamManager = TeamManagerImpl.INSTANCE;
        Optional<Team> teamByID = teamManager.getTeamForPlayerID(player.getUuid());

        if (teamByID.isPresent())
        {
            Set<UUID> members = teamByID.get().getMembers();

            for (UUID uuid : members)
            {
                Player playerByUUID = player.getServer().getPlayerManager().getPlayer(uuid);
                if (playerByUUID != null)
                {
                    FishCaughtCounter.awardFishCaughtCounter(fp, playerByUUID, 0, 0, 0, false, false);
                }
            }
        }
        */
    }
}
