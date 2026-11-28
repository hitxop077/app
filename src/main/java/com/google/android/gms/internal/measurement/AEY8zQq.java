package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AEY8zQq extends LinkedHashMap {
    private static final AEY8zQq zza;
    private boolean zzb;

    static {
        AEY8zQq aEY8zQq = new AEY8zQq();
        zza = aEY8zQq;
        aEY8zQq.zzb = false;
    }

    private AEY8zQq() {
        this.zzb = true;
    }

    private static int zza(Object obj) {
        if (obj instanceof byte[]) {
            return X7A0Z9c.zDWsfFRp((byte[]) obj);
        }
        if (obj instanceof UWnL2i) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    private final void zze() {
        if (!this.zzb) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        zze();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<Object, Object>> entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        boolean z10;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this == map) {
                z10 = true;
            } else {
                if (size() == map.size()) {
                    Iterator it2 = entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Map.Entry entry = (Map.Entry) it2.next();
                            if (map.containsKey(entry.getKey())) {
                                Object value = entry.getValue();
                                Object obj2 = map.get(entry.getKey());
                                if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                                }
                            }
                        } else {
                            z10 = true;
                        }
                    }
                }
                z10 = false;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator it2 = entrySet().iterator();
        int iZza = 0;
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            iZza += zza(entry.getValue()) ^ zza(entry.getKey());
        }
        return iZza;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        zze();
        X7A0Z9c.ivfTYNl(obj);
        X7A0Z9c.ivfTYNl(obj2);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map<Object, Object> map) {
        zze();
        for (Object obj : map.keySet()) {
            X7A0Z9c.ivfTYNl(obj);
            X7A0Z9c.ivfTYNl(map.get(obj));
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        zze();
        return super.remove(obj);
    }

    public final AEY8zQq zzb() {
        return isEmpty() ? new AEY8zQq() : new AEY8zQq(this);
    }

    public final void zzc() {
        this.zzb = false;
    }

    public final boolean zzd() {
        return this.zzb;
    }

    private AEY8zQq(Map<Object, Object> map) {
        super(map);
        this.zzb = true;
    }

    public static <K, V> AEY8zQq zza() {
        return zza;
    }

    public final void zza(AEY8zQq aEY8zQq) {
        zze();
        if (aEY8zQq.isEmpty()) {
            return;
        }
        putAll(aEY8zQq);
    }
}
