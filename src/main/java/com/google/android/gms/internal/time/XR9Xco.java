package com.google.android.gms.internal.time;

import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XR9Xco implements cfjx7a8d.MY3jR {
    public abstract int eLbhX59K();

    public final Long ivfTYNl(cfjx7a8d.AAnYcst aAnYcst, cfjx7a8d.AAnYcst aAnYcst2) {
        if (aAnYcst.aXYSYCVY() != aAnYcst2.aXYSYCVY()) {
            throw new IllegalArgumentException("Ticks must be from the same origin");
        }
        Long lZDWsfFRp = zDWsfFRp();
        if (lZDWsfFRp == null) {
            return null;
        }
        long jAbs = Math.abs(eszJ2B0a(aAnYcst, aAnYcst2));
        if (eLbhX59K() != 0 || jAbs <= BonusExtensionDefaults.MILLIS_PER_DAY) {
            return Long.valueOf(ZnYtB8l.aXYSYCVY(lZDWsfFRp.longValue(), jAbs) / 1000000);
        }
        return null;
    }

    public final void osx7Pl0E(cfjx7a8d.AAnYcst aAnYcst) {
        if (aAnYcst.aXYSYCVY() != this) {
            throw new IllegalArgumentException(String.format("Ticks (%s) must be from this Ticker (%s)", aAnYcst, this));
        }
    }

    public abstract Long zDWsfFRp();
}
