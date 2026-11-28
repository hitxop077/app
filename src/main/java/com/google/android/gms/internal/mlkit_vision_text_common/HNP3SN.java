package com.google.android.gms.internal.mlkit_vision_text_common;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HNP3SN implements LiQxZ8 {
    public final List eszJ2B0a;

    public HNP3SN(Context context, W7ePUN w7ePUN) {
        ArrayList arrayList = new ArrayList();
        this.eszJ2B0a = arrayList;
        if (w7ePUN.eLbhX59K()) {
            arrayList.add(new Qhv76(context, w7ePUN));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.LiQxZ8
    public final void eszJ2B0a(R2PfpT r2PfpT) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((LiQxZ8) it2.next()).eszJ2B0a(r2PfpT);
        }
    }
}
