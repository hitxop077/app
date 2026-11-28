package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class P79vkN implements Comparable, Map.Entry {
    public final /* synthetic */ LY3N1znH gmzPK;
    public final Comparable njNibPNp;
    public Object vo5p9AUA;

    public P79vkN(LY3N1znH lY3N1znH, Map.Entry entry) {
        this(lY3N1znH, (Comparable) entry.getKey(), entry.getValue());
    }

    public static boolean eszJ2B0a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return ((Comparable) getKey()).compareTo((Comparable) ((P79vkN) obj).getKey());
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return eszJ2B0a(this.njNibPNp, entry.getKey()) && eszJ2B0a(this.vo5p9AUA, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.njNibPNp;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.vo5p9AUA;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.njNibPNp;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.vo5p9AUA;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.gmzPK.bsO5Vo();
        Object obj2 = this.vo5p9AUA;
        this.vo5p9AUA = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.njNibPNp) + p497q7.SFMiYa.EQUAL_TO + String.valueOf(this.vo5p9AUA);
    }

    public P79vkN(LY3N1znH lY3N1znH, Comparable comparable, Object obj) {
        this.gmzPK = lY3N1znH;
        this.njNibPNp = comparable;
        this.vo5p9AUA = obj;
    }
}
