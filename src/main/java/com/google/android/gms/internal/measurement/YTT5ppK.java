package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class YTT5ppK extends LY3N1znH {
    public YTT5ppK() {
        super();
    }

    @Override // com.google.android.gms.internal.measurement.LY3N1znH
    public final void rJCQt16() {
        if (!rtsRj()) {
            if (eszJ2B0a() > 0) {
                android.support.v4.media.MY3jR.eszJ2B0a(zPJpxWz(0).getKey());
                throw null;
            }
            Iterator it2 = qLLw0g().iterator();
            if (it2.hasNext()) {
                android.support.v4.media.MY3jR.eszJ2B0a(((Map.Entry) it2.next()).getKey());
                throw null;
            }
        }
        super.rJCQt16();
    }
}
