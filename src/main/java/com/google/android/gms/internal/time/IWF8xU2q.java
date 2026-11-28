package com.google.android.gms.internal.time;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IWF8xU2q {
    public static final Kb9URZ ivfTYNl = new FgkUs1();
    public static final CkUmZ9 osx7Pl0E = new TEyEX();
    public final Kb9URZ eLbhX59K;
    public final Map eszJ2B0a = new HashMap();
    public final Map aXYSYCVY = new HashMap();
    public CkUmZ9 zDWsfFRp = null;

    public final void dUI84(MkXy0K3 mkXy0K3) {
        C5n1dZn.eszJ2B0a(mkXy0K3, "key");
        if (!mkXy0K3.rjljd6i()) {
            Kb9URZ kb9URZ = ivfTYNl;
            C5n1dZn.eszJ2B0a(mkXy0K3, "key");
            this.aXYSYCVY.remove(mkXy0K3);
            this.eszJ2B0a.put(mkXy0K3, kb9URZ);
            return;
        }
        CkUmZ9 ckUmZ9 = osx7Pl0E;
        C5n1dZn.eszJ2B0a(mkXy0K3, "key");
        C5n1dZn.eLbhX59K(mkXy0K3.rjljd6i(), "key must be repeating");
        this.eszJ2B0a.remove(mkXy0K3);
        this.aXYSYCVY.put(mkXy0K3, ckUmZ9);
    }

    public final IWF8xU2q eszJ2B0a(CkUmZ9 ckUmZ9) {
        this.zDWsfFRp = ckUmZ9;
        return this;
    }

    public final Pjwub zDWsfFRp() {
        return new Ncz6mJ(this, null);
    }
}
