package com.google.android.gms.internal.mlkit_vision_common;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BKEAPb implements GUko5pr {
    public final List eszJ2B0a;

    public BKEAPb(Context context, RnbdIhH rnbdIhH) {
        ArrayList arrayList = new ArrayList();
        this.eszJ2B0a = arrayList;
        if (rnbdIhH.eLbhX59K()) {
            arrayList.add(new S8B65(context, rnbdIhH));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.GUko5pr
    public final void eszJ2B0a(UqxrpY uqxrpY) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((GUko5pr) it2.next()).eszJ2B0a(uqxrpY);
        }
    }
}
