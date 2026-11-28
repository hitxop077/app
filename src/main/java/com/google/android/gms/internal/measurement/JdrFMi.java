package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JdrFMi extends SFMiYa {
    public final LNd998w gmzPK;

    public JdrFMi(LNd998w lNd998w) {
        super("internal.eventLogger");
        this.gmzPK = lNd998w;
    }

    @Override // com.google.android.gms.internal.measurement.SFMiYa
    public final O5Z56VT6 osx7Pl0E(ZSCv5 zSCv5, List list) {
        NkLCk.dUI84(this.njNibPNp, 3, list);
        String strZDWsfFRp = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).zDWsfFRp();
        long jEszJ2B0a = (long) NkLCk.eszJ2B0a(zSCv5.aXYSYCVY((O5Z56VT6) list.get(1)).eLbhX59K().doubleValue());
        O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5.aXYSYCVY((O5Z56VT6) list.get(2));
        this.gmzPK.eLbhX59K(strZDWsfFRp, jEszJ2B0a, o5z56vt6AXYSYCVY instanceof NUIvmoc ? NkLCk.ivfTYNl((NUIvmoc) o5z56vt6AXYSYCVY) : new HashMap());
        return O5Z56VT6.mTWLV;
    }
}
