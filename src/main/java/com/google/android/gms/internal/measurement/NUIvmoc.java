package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class NUIvmoc implements VVpVRy, O5Z56VT6 {
    public final Map njNibPNp = new HashMap();

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Boolean aXYSYCVY() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.VVpVRy
    public final O5Z56VT6 dUI84(String str) {
        return this.njNibPNp.containsKey(str) ? (O5Z56VT6) this.njNibPNp.get(str) : O5Z56VT6.mTWLV;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Double eLbhX59K() {
        return Double.valueOf(Double.NaN);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NUIvmoc) {
            return this.njNibPNp.equals(((NUIvmoc) obj).njNibPNp);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 eszJ2B0a() {
        NUIvmoc nUIvmoc = new NUIvmoc();
        for (Map.Entry entry : this.njNibPNp.entrySet()) {
            if (entry.getValue() instanceof VVpVRy) {
                nUIvmoc.njNibPNp.put((String) entry.getKey(), (O5Z56VT6) entry.getValue());
            } else {
                nUIvmoc.njNibPNp.put((String) entry.getKey(), ((O5Z56VT6) entry.getValue()).eszJ2B0a());
            }
        }
        return nUIvmoc;
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public O5Z56VT6 ivfTYNl(String str, ZSCv5 zSCv5, List list) {
        return "toString".equals(str) ? new JmXmcSi(toString()) : VI3TfJlk.eszJ2B0a(this, new JmXmcSi(str), zSCv5, list);
    }

    public final List osx7Pl0E() {
        return new ArrayList(this.njNibPNp.keySet());
    }

    @Override // com.google.android.gms.internal.measurement.VVpVRy
    public final void q1ORKN(String str, O5Z56VT6 o5z56vt6) {
        if (o5z56vt6 == null) {
            this.njNibPNp.remove(str);
        } else {
            this.njNibPNp.put(str, o5z56vt6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.VVpVRy
    public final boolean qLLw0g(String str) {
        return this.njNibPNp.containsKey(str);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        if (!this.njNibPNp.isEmpty()) {
            for (String str : this.njNibPNp.keySet()) {
                sb2.append(String.format("%s: %s,", str, this.njNibPNp.get(str)));
            }
            sb2.deleteCharAt(sb2.lastIndexOf(","));
        }
        sb2.append("}");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final String zDWsfFRp() {
        return "[object Object]";
    }

    @Override // com.google.android.gms.internal.measurement.O5Z56VT6
    public final Iterator zzh() {
        return VI3TfJlk.aXYSYCVY(this.njNibPNp);
    }
}
