package com.google.android.gms.internal.mlkit_vision_text_common;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class O0DWnU implements Map, Serializable {
    private transient QLaNltKD zza;
    private transient QLaNltKD zzb;
    private transient Qq2TyU2J zzc;

    public static O0DWnU zzc(Object obj, Object obj2) {
        NUIvmoc.aXYSYCVY("optional-module-barcode", "com.google.android.gms.vision.barcode");
        return PNhZ1c.zzg(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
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
        return ROakya.eszJ2B0a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        QLaNltKD qLaNltKD = this.zzb;
        if (qLaNltKD != null) {
            return qLaNltKD;
        }
        QLaNltKD qLaNltKDZze = zze();
        this.zzb = qLaNltKDZze;
        return qLaNltKDZze;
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
        NUIvmoc.eszJ2B0a(size, "size");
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

    public abstract Qq2TyU2J zza();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final Qq2TyU2J values() {
        Qq2TyU2J qq2TyU2J = this.zzc;
        if (qq2TyU2J != null) {
            return qq2TyU2J;
        }
        Qq2TyU2J qq2TyU2JZza = zza();
        this.zzc = qq2TyU2JZza;
        return qq2TyU2JZza;
    }

    public abstract QLaNltKD zzd();

    public abstract QLaNltKD zze();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final QLaNltKD entrySet() {
        QLaNltKD qLaNltKD = this.zza;
        if (qLaNltKD != null) {
            return qLaNltKD;
        }
        QLaNltKD qLaNltKDZzd = zzd();
        this.zza = qLaNltKDZzd;
        return qLaNltKDZzd;
    }
}
