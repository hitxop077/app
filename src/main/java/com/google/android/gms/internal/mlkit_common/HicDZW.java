package com.google.android.gms.internal.mlkit_common;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HicDZW implements Map, Serializable {
    private transient JQAVH zza;
    private transient JQAVH zzb;
    private transient RFQ3AA8 zzc;

    public static HicDZW zzc(Object obj, Object obj2) {
        ZTkvew3.eszJ2B0a("optional-module-barcode", "com.google.android.gms.vision.barcode");
        return Gyx10a.zzg(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return NUIvmoc.eszJ2B0a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        JQAVH jqavh = this.zzb;
        if (jqavh != null) {
            return jqavh;
        }
        JQAVH jqavhZze = zze();
        this.zzb = jqavhZze;
        return jqavhZze;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        if (size < 0) {
            throw new IllegalArgumentException("size cannot be negative but was: " + size);
        }
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    public abstract RFQ3AA8 zza();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final RFQ3AA8 values() {
        RFQ3AA8 rfq3aa8 = this.zzc;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        RFQ3AA8 rfq3aa8Zza = zza();
        this.zzc = rfq3aa8Zza;
        return rfq3aa8Zza;
    }

    public abstract JQAVH zzd();

    public abstract JQAVH zze();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final JQAVH entrySet() {
        JQAVH jqavh = this.zza;
        if (jqavh != null) {
            return jqavh;
        }
        JQAVH jqavhZzd = zzd();
        this.zza = jqavhZzd;
        return jqavhZzd;
    }
}
