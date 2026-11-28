package com.google.android.gms.internal.time;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Ncz6mJ extends Pjwub {
    public final Map aXYSYCVY;
    public final Kb9URZ eLbhX59K;
    public final Map eszJ2B0a;
    public final CkUmZ9 zDWsfFRp;

    public /* synthetic */ Ncz6mJ(IWF8xU2q iWF8xU2q, JyjRhy jyjRhy) {
        HashMap map = new HashMap();
        this.eszJ2B0a = map;
        HashMap map2 = new HashMap();
        this.aXYSYCVY = map2;
        map.putAll(iWF8xU2q.eszJ2B0a);
        map2.putAll(iWF8xU2q.aXYSYCVY);
        this.eLbhX59K = iWF8xU2q.eLbhX59K;
        this.zDWsfFRp = iWF8xU2q.zDWsfFRp;
    }

    @Override // com.google.android.gms.internal.time.Pjwub
    public final void aXYSYCVY(MkXy0K3 mkXy0K3, Iterator it2, Object obj) {
        CkUmZ9 ckUmZ9 = (CkUmZ9) this.aXYSYCVY.get(mkXy0K3);
        if (ckUmZ9 != null) {
            ckUmZ9.eszJ2B0a(mkXy0K3, it2, obj);
        } else if (this.zDWsfFRp != null && !this.eszJ2B0a.containsKey(mkXy0K3)) {
            this.zDWsfFRp.eszJ2B0a(mkXy0K3, it2, obj);
        } else {
            while (it2.hasNext()) {
                eszJ2B0a(mkXy0K3, it2.next(), obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.time.Pjwub
    public final void eszJ2B0a(MkXy0K3 mkXy0K3, Object obj, Object obj2) {
        Kb9URZ kb9URZ = (Kb9URZ) this.eszJ2B0a.get(mkXy0K3);
        if (kb9URZ != null) {
            kb9URZ.eszJ2B0a(mkXy0K3, obj, obj2);
        } else {
            this.eLbhX59K.eszJ2B0a(mkXy0K3, obj, obj2);
        }
    }
}
