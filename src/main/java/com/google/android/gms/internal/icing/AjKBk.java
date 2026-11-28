package com.google.android.gms.internal.icing;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AjKBk extends LinkedHashMap {
    private static final AjKBk zzb;
    private boolean zza;

    static {
        AjKBk ajKBk = new AjKBk();
        zzb = ajKBk;
        ajKBk.zza = false;
    }

    private AjKBk() {
        this.zza = true;
    }

    private static int zze(Object obj) {
        return obj instanceof byte[] ? TPlO3.dUI84((byte[]) obj) : obj.hashCode();
    }

    private final void zzf() {
        if (!this.zza) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzf();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<Object, Object>> entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        Iterator it2 = entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator it2 = entrySet().iterator();
        int iZze = 0;
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            iZze += zze(entry.getValue()) ^ zze(entry.getKey());
        }
        return iZze;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        zzf();
        TPlO3.eszJ2B0a(obj);
        TPlO3.eszJ2B0a(obj2);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map<Object, Object> map) {
        zzf();
        for (Object obj : map.keySet()) {
            TPlO3.eszJ2B0a(obj);
            TPlO3.eszJ2B0a(map.get(obj));
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        zzf();
        return super.remove(obj);
    }

    public final void zza(AjKBk ajKBk) {
        zzf();
        if (ajKBk.isEmpty()) {
            return;
        }
        putAll(ajKBk);
    }

    public final AjKBk zzb() {
        return isEmpty() ? new AjKBk() : new AjKBk(this);
    }

    public final void zzc() {
        this.zza = false;
    }

    public final boolean zzd() {
        return this.zza;
    }

    private AjKBk(Map<Object, Object> map) {
        super(map);
        this.zza = true;
    }
}
