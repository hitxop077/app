package p499qa;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NUIvmoc implements Map.Entry, KMutableMap.Entry {
    public final Object njNibPNp;
    public Object vo5p9AUA;

    public NUIvmoc(Object obj, Object obj2) {
        this.njNibPNp = obj;
        this.vo5p9AUA = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof Map.Entry)) {
            Map.Entry entry = (Map.Entry) obj;
            if (Intrinsics.areEqual(entry.getKey(), getKey()) && Intrinsics.areEqual(entry.getValue(), getValue())) {
                return true;
            }
        }
        return false;
    }

    public void eszJ2B0a(Object obj) {
        this.vo5p9AUA = obj;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.njNibPNp;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.vo5p9AUA;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        Object key = getKey();
        Intrinsics.checkNotNull(key);
        int iHashCode = key.hashCode() + 527;
        Object value = getValue();
        Intrinsics.checkNotNull(value);
        return iHashCode + value.hashCode();
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        eszJ2B0a(obj);
        return getValue();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getKey());
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}
