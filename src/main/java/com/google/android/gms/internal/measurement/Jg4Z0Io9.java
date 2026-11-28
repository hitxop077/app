package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Jg4Z0Io9 implements O5Z56VT6 {
    public final String njNibPNp;
    public final ArrayList vo5p9AUA;

    public Jg4Z0Io9(String str, List list) {
        this.njNibPNp = str;
        ArrayList arrayList = new ArrayList();
        this.vo5p9AUA = arrayList;
        arrayList.addAll(list);
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Boolean aXYSYCVY() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    public final ArrayList dUI84() {
        return this.vo5p9AUA;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Double eLbhX59K() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jg4Z0Io9)) {
            return false;
        }
        Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) obj;
        String str = this.njNibPNp;
        if (str == null ? jg4Z0Io9.njNibPNp != null : !str.equals(jg4Z0Io9.njNibPNp)) {
            return false;
        }
        ArrayList arrayList = this.vo5p9AUA;
        ArrayList arrayList2 = jg4Z0Io9.vo5p9AUA;
        if (arrayList != null) {
            return arrayList.equals(arrayList2);
        }
        return arrayList2 == null;
    }

    public final int hashCode() {
        String str = this.njNibPNp;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ArrayList arrayList = this.vo5p9AUA;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 ivfTYNl(String str, ZSCv5 zSCv5, List list) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    public final String osx7Pl0E() {
        return this.njNibPNp;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final String zDWsfFRp() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Iterator zzh() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 eszJ2B0a() {
        return this;
    }
}
