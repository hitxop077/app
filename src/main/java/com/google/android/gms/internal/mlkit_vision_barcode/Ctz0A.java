package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Ctz0A implements Map, Serializable {
    private transient OhhnIqrf zza;
    private transient OhhnIqrf zzb;
    private transient ROakya zzc;

    public static Ctz0A zzc(Object obj, Object obj2) {
        ZQB7k.aXYSYCVY("optional-module-barcode", "com.google.android.gms.vision.barcode");
        return CadWAic.zzg(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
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
        return B7jyquGm.eszJ2B0a(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        OhhnIqrf ohhnIqrf = this.zzb;
        if (ohhnIqrf != null) {
            return ohhnIqrf;
        }
        OhhnIqrf ohhnIqrfZze = zze();
        this.zzb = ohhnIqrfZze;
        return ohhnIqrfZze;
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
        ZQB7k.eszJ2B0a(size, "size");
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

    public abstract ROakya zza();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final ROakya values() {
        ROakya rOakya = this.zzc;
        if (rOakya != null) {
            return rOakya;
        }
        ROakya rOakyaZza = zza();
        this.zzc = rOakyaZza;
        return rOakyaZza;
    }

    public abstract OhhnIqrf zzd();

    public abstract OhhnIqrf zze();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final OhhnIqrf entrySet() {
        OhhnIqrf ohhnIqrf = this.zza;
        if (ohhnIqrf != null) {
            return ohhnIqrf;
        }
        OhhnIqrf ohhnIqrfZzd = zzd();
        this.zza = ohhnIqrfZzd;
        return ohhnIqrfZzd;
    }
}
