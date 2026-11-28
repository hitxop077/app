package com.google.android.gms.internal.mlkit_vision_barcode;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class EhjnFU implements OnA77TW {
    public final List eszJ2B0a;

    public EhjnFU(Context context, U29Z6dm u29Z6dm) {
        ArrayList arrayList = new ArrayList();
        this.eszJ2B0a = arrayList;
        if (u29Z6dm.eLbhX59K()) {
            arrayList.add(new CVnFt34(context, u29Z6dm));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.OnA77TW
    public final void eszJ2B0a(PRSqf pRSqf) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((OnA77TW) it2.next()).eszJ2B0a(pRSqf);
        }
    }
}
