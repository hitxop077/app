package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class YPTPpCF extends SFMiYa {
    public final S2Bdu gmzPK;
    public final Map zYD7SXW6;

    public YPTPpCF(S2Bdu s2Bdu) {
        super("require");
        this.zYD7SXW6 = new HashMap();
        this.gmzPK = s2Bdu;
    }

    @Override // com.google.android.gms.internal.measurement.SFMiYa
    public final O5Z56VT6 osx7Pl0E(ZSCv5 zSCv5, List list) {
        NkLCk.dUI84("require", 1, list);
        String strZDWsfFRp = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).zDWsfFRp();
        if (this.zYD7SXW6.containsKey(strZDWsfFRp)) {
            return (O5Z56VT6) this.zYD7SXW6.get(strZDWsfFRp);
        }
        O5Z56VT6 o5z56vt6EszJ2B0a = this.gmzPK.eszJ2B0a(strZDWsfFRp);
        if (o5z56vt6EszJ2B0a instanceof SFMiYa) {
            this.zYD7SXW6.put(strZDWsfFRp, (SFMiYa) o5z56vt6EszJ2B0a);
        }
        return o5z56vt6EszJ2B0a;
    }
}
