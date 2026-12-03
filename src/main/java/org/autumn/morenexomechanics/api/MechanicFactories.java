package org.autumn.morenexomechanics.api;

import org.autumn.morenexomechanics.factories.PotionAurasFactory;
import org.autumn.morenexomechanics.factories.StatTrackFactory;
import org.autumn.morenexomechanics.factories.SwappableEnchantsFactory;

import lombok.Getter;

import org.jetbrains.annotations.ApiStatus;

public final class MechanicFactories {

    @Getter private static SwappableEnchantsFactory swappableEnchants;
    @Getter private static PotionAurasFactory potionAuras;
    @Getter private static StatTrackFactory statTrack;

    private static boolean bootstrapped = false;

    @ApiStatus.Internal
    public static void bootstrap(SwappableEnchantsFactory swappable,
                                 PotionAurasFactory potion,
                                 StatTrackFactory stat) {
        if (bootstrapped)
            throw new IllegalStateException("MechanicFactories API has already been bootstrapped");

        swappableEnchants = swappable;
        potionAuras = potion;
        statTrack = stat;
        bootstrapped = true;
    }

}
