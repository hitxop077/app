package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UWNdZ28P implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        QYn9P qYn9P = (QYn9P) obj;
        QYn9P qYn9P2 = (QYn9P) obj2;
        AX5tPR aX5tPR = (AX5tPR) qYn9P.iterator();
        AX5tPR aX5tPR2 = (AX5tPR) qYn9P2.iterator();
        while (aX5tPR.hasNext() && aX5tPR2.hasNext()) {
            int iCompare = Integer.compare(QYn9P.zza(aX5tPR.zza()), QYn9P.zza(aX5tPR2.zza()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(qYn9P.zzb(), qYn9P2.zzb());
    }
}
