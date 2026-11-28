package com.google.android.gms.internal.time;

import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class PI2oT3rO extends MkXy0K3 {
    public PI2oT3rO(String str, Class cls, boolean z10) {
        super("group_by", cls, true);
    }

    @Override // com.google.android.gms.internal.time.MkXy0K3
    public final void eszJ2B0a(Iterator it2, CadWAic cadWAic) {
        if (it2.hasNext()) {
            Object next = it2.next();
            if (!it2.hasNext()) {
                cadWAic.eszJ2B0a(osx7Pl0E(), next);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            sb2.append(next);
            do {
                sb2.append(',');
                sb2.append(it2.next());
            } while (it2.hasNext());
            String strOsx7Pl0E = osx7Pl0E();
            sb2.append(']');
            cadWAic.eszJ2B0a(strOsx7Pl0E, sb2.toString());
        }
    }
}
