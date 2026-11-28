package com.google.android.gms.internal.icing;

import java.util.Comparator;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZKBAd implements Comparator {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        UvR31Td uvR31Td = (UvR31Td) obj;
        UvR31Td uvR31Td2 = (UvR31Td) obj2;
        GMtmhHQ gMtmhHQ = new GMtmhHQ(uvR31Td);
        GMtmhHQ gMtmhHQ2 = new GMtmhHQ(uvR31Td2);
        while (gMtmhHQ.hasNext() && gMtmhHQ2.hasNext()) {
            int iCompare = Integer.compare(gMtmhHQ.zza() & UByte.MAX_VALUE, gMtmhHQ2.zza() & UByte.MAX_VALUE);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(uvR31Td.zzc(), uvR31Td2.zzc());
    }
}
