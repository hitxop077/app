package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W9gcuLk extends NUIvmoc {
    public final LNd998w vo5p9AUA;

    public W9gcuLk(LNd998w lNd998w) {
        this.vo5p9AUA = lNd998w;
    }

    @Override // com.google.android.gms.internal.measurement.NUIvmoc, com.google.android.gms.internal.measurement.O5Z56VT6
    public final O5Z56VT6 ivfTYNl(String str, ZSCv5 zSCv5, List list) {
        str.getClass();
        switch (str) {
            case "getEventName":
                NkLCk.dUI84("getEventName", 0, list);
                return new JmXmcSi(this.vo5p9AUA.zDWsfFRp().ivfTYNl());
            case "getTimestamp":
                NkLCk.dUI84("getTimestamp", 0, list);
                return new Lx1jI(Double.valueOf(this.vo5p9AUA.zDWsfFRp().eszJ2B0a()));
            case "getParamValue":
                NkLCk.dUI84("getParamValue", 1, list);
                return GSI43m.aXYSYCVY(this.vo5p9AUA.zDWsfFRp().aXYSYCVY(zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).zDWsfFRp()));
            case "getParams":
                NkLCk.dUI84("getParams", 0, list);
                Map mapDUI84 = this.vo5p9AUA.zDWsfFRp().dUI84();
                NUIvmoc nUIvmoc = new NUIvmoc();
                for (String str2 : mapDUI84.keySet()) {
                    nUIvmoc.q1ORKN(str2, GSI43m.aXYSYCVY(mapDUI84.get(str2)));
                }
                return nUIvmoc;
            case "setParamValue":
                NkLCk.dUI84("setParamValue", 2, list);
                String strZDWsfFRp = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0)).zDWsfFRp();
                O5Z56VT6 o5z56vt6AXYSYCVY = zSCv5.aXYSYCVY((O5Z56VT6) list.get(1));
                this.vo5p9AUA.zDWsfFRp().zDWsfFRp(strZDWsfFRp, NkLCk.zDWsfFRp(o5z56vt6AXYSYCVY));
                return o5z56vt6AXYSYCVY;
            case "setEventName":
                NkLCk.dUI84("setEventName", 1, list);
                O5Z56VT6 o5z56vt6AXYSYCVY2 = zSCv5.aXYSYCVY((O5Z56VT6) list.get(0));
                if (O5Z56VT6.mTWLV.equals(o5z56vt6AXYSYCVY2) || O5Z56VT6.rJCQt16.equals(o5z56vt6AXYSYCVY2)) {
                    throw new IllegalArgumentException("Illegal event name");
                }
                this.vo5p9AUA.zDWsfFRp().osx7Pl0E(o5z56vt6AXYSYCVY2.zDWsfFRp());
                return new JmXmcSi(o5z56vt6AXYSYCVY2.zDWsfFRp());
            default:
                return super.ivfTYNl(str, zSCv5, list);
        }
    }
}
