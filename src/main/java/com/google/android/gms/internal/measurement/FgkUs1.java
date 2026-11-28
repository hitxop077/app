package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FgkUs1 {
    public final ZSCv5 aXYSYCVY;
    public final ZSCv5 eLbhX59K;
    public final GMtmhHQ eszJ2B0a;
    public final S2Bdu zDWsfFRp;

    public FgkUs1() {
        GMtmhHQ gMtmhHQ = new GMtmhHQ();
        this.eszJ2B0a = gMtmhHQ;
        ZSCv5 zSCv5 = new ZSCv5(null, gMtmhHQ);
        this.eLbhX59K = zSCv5;
        this.aXYSYCVY = zSCv5.zDWsfFRp();
        S2Bdu s2Bdu = new S2Bdu();
        this.zDWsfFRp = s2Bdu;
        zSCv5.oZ7qYn("require", new YPTPpCF(s2Bdu));
        s2Bdu.aXYSYCVY("internal.platform", new Callable() { // from class: com.google.android.gms.internal.measurement.EzDLb
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new Ox2Gu9O();
            }
        });
        zSCv5.oZ7qYn("runtime.counter", new Lx1jI(Double.valueOf(0.0d)));
    }

    public final void aXYSYCVY(String str, Callable callable) {
        this.zDWsfFRp.aXYSYCVY(str, callable);
    }

    public final O5Z56VT6 eszJ2B0a(ZSCv5 zSCv5, QxefRTf2... qxefRTf2Arr) {
        O5Z56VT6 o5z56vt6EszJ2B0a = O5Z56VT6.mTWLV;
        for (QxefRTf2 qxefRTf2 : qxefRTf2Arr) {
            o5z56vt6EszJ2B0a = GSI43m.eszJ2B0a(qxefRTf2);
            NkLCk.aXYSYCVY(this.eLbhX59K);
            if ((o5z56vt6EszJ2B0a instanceof Jg4Z0Io9) || (o5z56vt6EszJ2B0a instanceof AXWzg4r)) {
                o5z56vt6EszJ2B0a = this.eszJ2B0a.eszJ2B0a(zSCv5, o5z56vt6EszJ2B0a);
            }
        }
        return o5z56vt6EszJ2B0a;
    }
}
