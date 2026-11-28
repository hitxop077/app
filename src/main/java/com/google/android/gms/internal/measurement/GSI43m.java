package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GSI43m {
    public static O5Z56VT6 aXYSYCVY(Object obj) {
        if (obj == null) {
            return O5Z56VT6.rJCQt16;
        }
        if (obj instanceof String) {
            return new JmXmcSi((String) obj);
        }
        if (obj instanceof Double) {
            return new Lx1jI((Double) obj);
        }
        if (obj instanceof Long) {
            return new Lx1jI(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new Lx1jI(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new GU39Hcg((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            W7Cnq5 w7Cnq5 = new W7Cnq5();
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                w7Cnq5.c1pvtY(aXYSYCVY(it2.next()));
            }
            return w7Cnq5;
        }
        NUIvmoc nUIvmoc = new NUIvmoc();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            O5Z56VT6 o5z56vt6AXYSYCVY = aXYSYCVY(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                nUIvmoc.q1ORKN((String) string, o5z56vt6AXYSYCVY);
            }
        }
        return nUIvmoc;
    }

    public static O5Z56VT6 eszJ2B0a(QxefRTf2 qxefRTf2) {
        if (qxefRTf2 == null) {
            return O5Z56VT6.mTWLV;
        }
        int i10 = UpCEL.eszJ2B0a[qxefRTf2.gA0EO().ordinal()];
        if (i10 == 1) {
            return qxefRTf2.ydGaB1bU() ? new JmXmcSi(qxefRTf2.ceTXybVl()) : O5Z56VT6.sMxPLer;
        }
        if (i10 == 2) {
            return qxefRTf2.sgXstV() ? new Lx1jI(Double.valueOf(qxefRTf2.jdF33N())) : new Lx1jI(null);
        }
        if (i10 == 3) {
            return qxefRTf2.myMyVU() ? new GU39Hcg(Boolean.valueOf(qxefRTf2.f4bPf())) : new GU39Hcg(null);
        }
        if (i10 != 4) {
            if (i10 == 5) {
                throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
            }
            throw new IllegalStateException("Invalid entity: " + String.valueOf(qxefRTf2));
        }
        List listD3penA = qxefRTf2.d3penA();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listD3penA.iterator();
        while (it2.hasNext()) {
            arrayList.add(eszJ2B0a((QxefRTf2) it2.next()));
        }
        return new Jg4Z0Io9(qxefRTf2.z3luKc(), arrayList);
    }
}
