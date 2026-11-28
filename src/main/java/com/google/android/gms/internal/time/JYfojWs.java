package com.google.android.gms.internal.time;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JYfojWs extends FjpcyPCD {
    public final String aXYSYCVY;
    public final Level eLbhX59K;
    public final Pjwub ivfTYNl;
    public final int osx7Pl0E;
    public final Set zDWsfFRp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JYfojWs(String str, String str2, boolean z10, int i10, boolean z11, boolean z12) {
        super(str2);
        Level level = Level.ALL;
        Set set = T7aDR.dUI84;
        Pjwub pjwub = T7aDR.oZ7qYn;
        this.aXYSYCVY = "";
        this.osx7Pl0E = 2;
        this.eLbhX59K = level;
        this.zDWsfFRp = set;
        this.ivfTYNl = pjwub;
    }

    @Override // com.google.android.gms.internal.time.O4Wup9pT
    public final void aXYSYCVY(JnxaAci jnxaAci) {
        String strZDWsfFRp = (String) jnxaAci.ivfTYNl().eLbhX59K(LV4CzgpJ.eszJ2B0a);
        if (strZDWsfFRp == null) {
            strZDWsfFRp = zDWsfFRp();
        }
        if (strZDWsfFRp == null) {
            jnxaAci.zDWsfFRp();
            strZDWsfFRp = "<unknown class>";
        }
        String str = this.aXYSYCVY;
        T7aDR.rjljd6i(jnxaAci, NrgHOGN.eszJ2B0a(str, strZDWsfFRp, true), 2, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
    }

    @Override // com.google.android.gms.internal.time.O4Wup9pT
    public final boolean eLbhX59K(Level level) {
        return true;
    }
}
