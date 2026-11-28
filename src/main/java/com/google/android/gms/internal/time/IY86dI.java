package com.google.android.gms.internal.time;

import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IY86dI implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ZCSXESq zCSXESqZza = ZCSXESq.zza(obj);
        ZCSXESq zCSXESqZza2 = ZCSXESq.zza(obj2);
        if (zCSXESqZza != zCSXESqZza2) {
            return zCSXESqZza.compareTo(zCSXESqZza2);
        }
        int iOrdinal = zCSXESqZza.ordinal();
        if (iOrdinal == 0) {
            return ((Boolean) obj).compareTo((Boolean) obj2);
        }
        if (iOrdinal == 1) {
            return ((String) obj).compareTo((String) obj2);
        }
        if (iOrdinal == 2) {
            return ((Long) obj).compareTo((Long) obj2);
        }
        if (iOrdinal == 3) {
            return ((Double) obj).compareTo((Double) obj2);
        }
        throw null;
    }
}
