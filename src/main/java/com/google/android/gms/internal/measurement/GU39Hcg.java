package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg implements O5Z56VT6 {
    public final boolean njNibPNp;

    public GU39Hcg(Boolean bool) {
        if (bool == null) {
            this.njNibPNp = false;
        } else {
            this.njNibPNp = bool.booleanValue();
        }
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Boolean aXYSYCVY() {
        return Boolean.valueOf(this.njNibPNp);
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Double eLbhX59K() {
        return Double.valueOf(this.njNibPNp ? 1.0d : 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GU39Hcg) && this.njNibPNp == ((GU39Hcg) obj).njNibPNp;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 eszJ2B0a() {
        return new GU39Hcg(Boolean.valueOf(this.njNibPNp));
    }

    public final int hashCode() {
        return Boolean.valueOf(this.njNibPNp).hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 ivfTYNl(String str, ZSCv5 zSCv5, List list) {
        if ("toString".equals(str)) {
            return new JmXmcSi(Boolean.toString(this.njNibPNp));
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", Boolean.toString(this.njNibPNp), str));
    }

    public final String toString() {
        return String.valueOf(this.njNibPNp);
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final String zDWsfFRp() {
        return Boolean.toString(this.njNibPNp);
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Iterator zzh() {
        return null;
    }
}
