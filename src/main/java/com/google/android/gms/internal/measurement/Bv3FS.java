package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS implements O5Z56VT6 {
    public final O5Z56VT6 njNibPNp;
    public final String vo5p9AUA;

    public Bv3FS(String str) {
        this.njNibPNp = O5Z56VT6.mTWLV;
        this.vo5p9AUA = str;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Boolean aXYSYCVY() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final String dUI84() {
        return this.vo5p9AUA;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Double eLbhX59K() {
        throw new IllegalStateException("Control is not a double");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Bv3FS)) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        return this.vo5p9AUA.equals(bv3FS.vo5p9AUA) && this.njNibPNp.equals(bv3FS.njNibPNp);
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 eszJ2B0a() {
        return new Bv3FS(this.vo5p9AUA, this.njNibPNp.eszJ2B0a());
    }

    public final int hashCode() {
        return (this.vo5p9AUA.hashCode() * 31) + this.njNibPNp.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 ivfTYNl(String str, ZSCv5 zSCv5, List list) {
        throw new IllegalStateException("Control does not have functions");
    }

    public final O5Z56VT6 osx7Pl0E() {
        return this.njNibPNp;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final String zDWsfFRp() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Iterator zzh() {
        return null;
    }

    public Bv3FS(String str, O5Z56VT6 o5z56vt6) {
        this.njNibPNp = o5z56vt6;
        this.vo5p9AUA = str;
    }
}
