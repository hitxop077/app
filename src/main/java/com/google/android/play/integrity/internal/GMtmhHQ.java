package com.google.android.play.integrity.internal;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GMtmhHQ {
    public static final void aXYSYCVY(int i10, List list) {
        list.add(EY5bX.eLbhX59K(i10, System.currentTimeMillis()));
    }

    public static final List eszJ2B0a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            EY5bX eY5bX = (EY5bX) it2.next();
            Bundle bundle = new Bundle();
            bundle.putInt(GAUtil.EVENT_TYPE, eY5bX.eszJ2B0a());
            bundle.putLong("event_timestamp", eY5bX.aXYSYCVY());
            arrayList.add(bundle);
        }
        return arrayList;
    }
}
