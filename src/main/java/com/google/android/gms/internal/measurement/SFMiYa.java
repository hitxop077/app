package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SFMiYa implements VVpVRy, O5Z56VT6 {
    public final String njNibPNp;
    public final Map vo5p9AUA = new HashMap();

    public SFMiYa(String str) {
        this.njNibPNp = str;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Boolean aXYSYCVY() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.VVpVRy
    public final O5Z56VT6 dUI84(String str) {
        return this.vo5p9AUA.containsKey(str) ? (O5Z56VT6) this.vo5p9AUA.get(str) : O5Z56VT6.mTWLV;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Double eLbhX59K() {
        return Double.valueOf(Double.NaN);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SFMiYa)) {
            return false;
        }
        SFMiYa sFMiYa = (SFMiYa) obj;
        String str = this.njNibPNp;
        if (str != null) {
            return str.equals(sFMiYa.njNibPNp);
        }
        return false;
    }

    public int hashCode() {
        String str = this.njNibPNp;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 ivfTYNl(String str, ZSCv5 zSCv5, List list) {
        return "toString".equals(str) ? new JmXmcSi(this.njNibPNp) : VI3TfJlk.eszJ2B0a(this, new JmXmcSi(str), zSCv5, list);
    }

    public final String oZ7qYn() {
        return this.njNibPNp;
    }

    public abstract O5Z56VT6 osx7Pl0E(ZSCv5 zSCv5, List list);

    @Override // com.google.android.gms.internal.measurement.VVpVRy
    public final void q1ORKN(String str, O5Z56VT6 o5z56vt6) {
        if (o5z56vt6 == null) {
            this.vo5p9AUA.remove(str);
        } else {
            this.vo5p9AUA.put(str, o5z56vt6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.VVpVRy
    public final boolean qLLw0g(String str) {
        return this.vo5p9AUA.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final String zDWsfFRp() {
        return this.njNibPNp;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Iterator zzh() {
        return VI3TfJlk.aXYSYCVY(this.vo5p9AUA);
    }

    public O5Z56VT6 eszJ2B0a() {
        return this;
    }
}
