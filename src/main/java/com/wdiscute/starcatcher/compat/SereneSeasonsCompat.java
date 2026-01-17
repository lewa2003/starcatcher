package com.wdiscute.starcatcher.compat;

import com.wdiscute.starcatcher.storage.FishProperties;
import com.wdiscute.starcatcher.storage.FishProperties.WorldRestrictions.Seasons;
import net.minecraft.world.level.Level;
// TODO: Re-enable when Serene Seasons Fabric API is available
// import sereneseasons.api.season.Season;
// import sereneseasons.api.season.SeasonHelper;

public class SereneSeasonsCompat
{

    public static boolean canCatch(FishProperties fp, Level world)
    {
        // TODO: Implement when Serene Seasons Fabric is available
        return true;
        /*
        if (!fp.wr().seasons().contains(FishProperties.WorldRestrictions.Seasons.ALL))
        {
            return fp.wr().seasons().contains(getSeason(world)) || fp.wr().seasons().contains(getSubSeason(world));
        }
        return true;
        */
    }

    public static Seasons getSeason(Level world)
    {
        // TODO: Implement when Serene Seasons Fabric is available
        return Seasons.ALL;
        /*
        Season season = SeasonHelper.getSeasonState(world).getSeason();
        return switch (season)
        {
            case SPRING -> Seasons.SPRING;
            case SUMMER -> Seasons.SUMMER;
            case AUTUMN -> Seasons.AUTUMN;
            default -> Seasons.WINTER;
        };
        */
    }

    public static Seasons getSubSeason(Level world)
    {
        // TODO: Implement when Serene Seasons Fabric is available
        return Seasons.ALL;
        /*
        Season.SubSeason season = SeasonHelper.getSeasonState(world).getSubSeason();
        return switch (season)
        {
            case EARLY_SPRING -> Seasons.EARLY_SPRING;
            case MID_SPRING -> Seasons.MID_SPRING;
            case LATE_SPRING -> Seasons.LATE_SPRING;

            case EARLY_SUMMER -> Seasons.EARLY_SUMMER;
            case MID_SUMMER -> Seasons.MID_SUMMER;
            case LATE_SUMMER -> Seasons.LATE_SUMMER;

            case EARLY_AUTUMN -> Seasons.EARLY_AUTUMN;
            case MID_AUTUMN -> Seasons.MID_AUTUMN;
            case LATE_AUTUMN -> Seasons.LATE_AUTUMN;

            case EARLY_WINTER -> Seasons.EARLY_WINTER;
            case MID_WINTER -> Seasons.MID_WINTER;
            default -> Seasons.LATE_WINTER;
        };
        */
    }
}
