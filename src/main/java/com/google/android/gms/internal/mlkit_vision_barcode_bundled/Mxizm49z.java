package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Mxizm49z implements Map.Entry, Comparable {
    public final /* synthetic */ WK4bFH gmzPK;
    public final Comparable njNibPNp;
    public Object vo5p9AUA;

    public Mxizm49z(WK4bFH wK4bFH, Comparable comparable, Object obj) {
        this.gmzPK = wK4bFH;
        this.njNibPNp = comparable;
        this.vo5p9AUA = obj;
    }

    public static final boolean osx7Pl0E(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.njNibPNp.compareTo(((Mxizm49z) obj).njNibPNp);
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
        return osx7Pl0E(this.njNibPNp, entry.getKey()) && osx7Pl0E(this.vo5p9AUA, entry.getValue());
    }

    public final Comparable eszJ2B0a() {
        return this.njNibPNp;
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
        this.gmzPK.oyaOvpOs();
        Object obj2 = this.vo5p9AUA;
        this.vo5p9AUA = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.njNibPNp) + p497q7.SFMiYa.EQUAL_TO + String.valueOf(this.vo5p9AUA);
    }
}
