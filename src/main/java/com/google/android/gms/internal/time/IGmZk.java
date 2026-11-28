package com.google.android.gms.internal.time;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IGmZk extends MkXy0K3 {
    public IGmZk(String str, Class cls, boolean z10) {
        super("tags", cls, false);
    }

    @Override // com.google.android.gms.internal.time.MkXy0K3
    public final /* bridge */ /* synthetic */ void aXYSYCVY(Object obj, CadWAic cadWAic) {
        Kzoay5 kzoay5 = (Kzoay5) obj;
        if (kzoay5 == null) {
            return;
        }
        for (Map.Entry entry : kzoay5.zDWsfFRp().entrySet()) {
            if (((Set) entry.getValue()).isEmpty()) {
                cadWAic.eszJ2B0a((String) entry.getKey(), null);
            } else {
                Iterator it2 = ((Set) entry.getValue()).iterator();
                while (it2.hasNext()) {
                    cadWAic.eszJ2B0a((String) entry.getKey(), it2.next());
                }
            }
        }
    }
}
