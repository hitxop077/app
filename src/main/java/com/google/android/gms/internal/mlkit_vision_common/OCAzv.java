package com.google.android.gms.internal.mlkit_vision_common;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class OCAzv implements Map, Serializable {
    private transient JM2ea8B zza;
    private transient JM2ea8B zzb;
    private transient D49PXsbM zzc;

    public static OCAzv zzc(Object obj, Object obj2) {
        M5kWDf.eszJ2B0a("optional-module-barcode", "com.google.android.gms.vision.barcode");
        return EAJDrZif.zzg(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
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
        return AAnYcst.eszJ2B0a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        JM2ea8B jM2ea8B = this.zzb;
        if (jM2ea8B != null) {
            return jM2ea8B;
        }
        JM2ea8B jM2ea8BZze = zze();
        this.zzb = jM2ea8BZze;
        return jM2ea8BZze;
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

    public abstract D49PXsbM zza();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final D49PXsbM values() {
        D49PXsbM d49PXsbM = this.zzc;
        if (d49PXsbM != null) {
            return d49PXsbM;
        }
        D49PXsbM d49PXsbMZza = zza();
        this.zzc = d49PXsbMZza;
        return d49PXsbMZza;
    }

    public abstract JM2ea8B zzd();

    public abstract JM2ea8B zze();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final JM2ea8B entrySet() {
        JM2ea8B jM2ea8B = this.zza;
        if (jM2ea8B != null) {
            return jM2ea8B;
        }
        JM2ea8B jM2ea8BZzd = zzd();
        this.zza = jM2ea8BZzd;
        return jM2ea8BZzd;
    }
}
