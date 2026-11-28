package com.google.android.gms.internal.time;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Y1YjOjK6 extends JWMyM {
    public static final Map zDWsfFRp;
    public final KPH7ZX6 eLbhX59K;

    static {
        EnumMap enumMap = new EnumMap(KPH7ZX6.class);
        for (KPH7ZX6 kph7zx6 : KPH7ZX6.values()) {
            Y1YjOjK6[] y1YjOjK6Arr = new Y1YjOjK6[10];
            for (int i10 = 0; i10 < 10; i10++) {
                y1YjOjK6Arr[i10] = new Y1YjOjK6(i10, kph7zx6, S9Hj6Bxi.osx7Pl0E());
            }
            enumMap.put(kph7zx6, y1YjOjK6Arr);
        }
        zDWsfFRp = Collections.unmodifiableMap(enumMap);
    }

    public Y1YjOjK6(int i10, KPH7ZX6 kph7zx6, S9Hj6Bxi s9Hj6Bxi) {
        super(s9Hj6Bxi, i10);
        C5n1dZn.eszJ2B0a(kph7zx6, "format char");
        this.eLbhX59K = kph7zx6;
        if (s9Hj6Bxi.zPJpxWz()) {
            kph7zx6.zze();
            return;
        }
        int iZza = kph7zx6.zza();
        iZza = s9Hj6Bxi.qLLw0g() ? iZza & 65503 : iZza;
        StringBuilder sb2 = new StringBuilder(Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
        s9Hj6Bxi.oZ7qYn(sb2);
        sb2.append((char) iZza);
    }

    public static Y1YjOjK6 ivfTYNl(int i10, KPH7ZX6 kph7zx6, S9Hj6Bxi s9Hj6Bxi) {
        if (i10 >= 10 || !s9Hj6Bxi.zPJpxWz()) {
            return new Y1YjOjK6(i10, kph7zx6, s9Hj6Bxi);
        }
        Y1YjOjK6[] y1YjOjK6Arr = (Y1YjOjK6[]) zDWsfFRp.get(kph7zx6);
        C5n1dZn.eszJ2B0a(y1YjOjK6Arr, "default parameter");
        return y1YjOjK6Arr[i10];
    }

    @Override // com.google.android.gms.internal.time.JWMyM
    public final void eszJ2B0a(GOAYge gOAYge, Object obj) {
        gOAYge.eszJ2B0a(obj, this.eLbhX59K, eLbhX59K());
    }
}
