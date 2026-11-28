package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O19iBnVu implements LWoSaCGL {
    @Override // com.google.android.gms.internal.measurement.LWoSaCGL
    public final BCEZ1ax aXYSYCVY(Object obj) {
        android.support.v4.media.MY3jR.eszJ2B0a(obj);
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.LWoSaCGL
    public final Object eLbhX59K(Object obj, Object obj2) {
        AEY8zQq aEY8zQqZzb = (AEY8zQq) obj;
        AEY8zQq aEY8zQq = (AEY8zQq) obj2;
        if (!aEY8zQq.isEmpty()) {
            if (!aEY8zQqZzb.zzd()) {
                aEY8zQqZzb = aEY8zQqZzb.zzb();
            }
            aEY8zQqZzb.zza(aEY8zQq);
        }
        return aEY8zQqZzb;
    }

    @Override // com.google.android.gms.internal.measurement.LWoSaCGL
    public final Object eszJ2B0a(Object obj) {
        return AEY8zQq.zza().zzb();
    }

    @Override // com.google.android.gms.internal.measurement.LWoSaCGL
    public final Map ivfTYNl(Object obj) {
        return (AEY8zQq) obj;
    }

    @Override // com.google.android.gms.internal.measurement.LWoSaCGL
    public final int osx7Pl0E(int i10, Object obj, Object obj2) {
        AEY8zQq aEY8zQq = (AEY8zQq) obj;
        android.support.v4.media.MY3jR.eszJ2B0a(obj2);
        if (aEY8zQq.isEmpty()) {
            return 0;
        }
        Iterator<Map.Entry<Object, Object>> it2 = aEY8zQq.entrySet().iterator();
        if (!it2.hasNext()) {
            return 0;
        }
        Map.Entry<Object, Object> next = it2.next();
        next.getKey();
        next.getValue();
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.measurement.LWoSaCGL
    public final boolean zDWsfFRp(Object obj) {
        return !((AEY8zQq) obj).zzd();
    }

    @Override // com.google.android.gms.internal.measurement.LWoSaCGL
    public final Object zzc(Object obj) {
        ((AEY8zQq) obj).zzc();
        return obj;
    }

    @Override // com.google.android.gms.internal.measurement.LWoSaCGL
    public final Map zze(Object obj) {
        return (AEY8zQq) obj;
    }
}
