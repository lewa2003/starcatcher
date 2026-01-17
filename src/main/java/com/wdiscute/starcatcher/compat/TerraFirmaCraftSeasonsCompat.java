package com.wdiscute.starcatcher.compat;

import com.wdiscute.starcatcher.storage.FishProperties;
import com.wdiscute.starcatcher.storage.FishProperties.WorldRestrictions.Seasons;
import net.minecraft.world.level.Level;
// TODO: Re-enable when TerraFirmaCraft Fabric API is available
// import net.dries007.tfc.util.calendar.Calendars;
// import net.dries007.tfc.util.calendar.Month;
// import net.dries007.tfc.util.calendar.Season;

public class TerraFirmaCraftSeasonsCompat
{

    public static boolean canCatch(FishProperties fp, Level world)
    {
        // TODO: Implement when TFC Fabric is available
        return true;
        /*
        if (!fp.wr().seasons().contains(Seasons.ALL))
        {
            return fp.wr().seasons().contains(getSeason(world)) || fp.wr().seasons().contains(getSubSeason(world));
        }
        return true;
        */
    }

    public static Seasons getSeason(Level world)
    {
        // TODO: Implement when TFC Fabric is available
        return Seasons.ALL;
        /*
        Season season;
        if (world.isClientSide)
            season = Calendars.CLIENT.getAbsoluteCalendarMonthOfYear().getSeason();
        else
            season = Calendars.SERVER.getAbsoluteCalendarMonthOfYear().getSeason();

        return switch (season)
        {
            case SPRING -> Seasons.SPRING;
            case SUMMER -> Seasons.SUMMER;
            case FALL -> Seasons.AUTUMN;
            default -> Seasons.WINTER;
        };
        */
    }

    public static Seasons getSubSeason(Level world)
    {
        // TODO: Implement when TFC Fabric is available
        return Seasons.ALL;
        /*
        Month month;
        if (world.isClientSide)
            month = Calendars.CLIENT.getAbsoluteCalendarMonthOfYear();
        else
            month = Calendars.SERVER.getAbsoluteCalendarMonthOfYear();

        return switch (month)
        {
            case JANUARY -> Seasons.MID_WINTER;
            case FEBRUARY -> Seasons.LATE_WINTER;
            case MARCH -> Seasons.EARLY_SPRING;
            case APRIL -> Seasons.MID_SPRING;
            case MAY -> Seasons.LATE_SPRING;
            case JUNE -> Seasons.EARLY_SUMMER;
            case JULY -> Seasons.MID_SUMMER;
            case AUGUST -> Seasons.LATE_SUMMER;
            case SEPTEMBER -> Seasons.EARLY_AUTUMN;
            case OCTOBER -> Seasons.MID_AUTUMN;
            case NOVEMBER -> Seasons.LATE_AUTUMN;
            case DECEMBER -> Seasons.EARLY_WINTER;
        };
        */
    }

}
