package net.one97.paytm.oauth.utils;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class XR9Xco {
    public static final XR9Xco eszJ2B0a = new XR9Xco();

    public final List eszJ2B0a(List list, int i10) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (i11 > i10) {
                arrayList.add(obj);
            }
            i11 = i12;
        }
        return arrayList;
    }
}
