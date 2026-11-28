package androidx.compose.ui.input.pointer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ {
    public final XbU7b aXYSYCVY;
    public final androidx.compose.ui.node.EY5bX eszJ2B0a;
    public boolean ivfTYNl;
    public final PGzD6265 eLbhX59K = new PGzD6265();
    public final androidx.compose.ui.node.JmXmcSi zDWsfFRp = new androidx.compose.ui.node.JmXmcSi();

    public GMtmhHQ(androidx.compose.ui.node.EY5bX eY5bX) {
        this.eszJ2B0a = eY5bX;
        this.aXYSYCVY = new XbU7b(eY5bX.sMxPLer());
    }

    public final int aXYSYCVY(AliKj1I aliKj1I, QLaNltKD qLaNltKD, boolean z10) {
        int i10;
        boolean z11;
        if (this.ivfTYNl) {
            return ZKBAd.eszJ2B0a(false, false);
        }
        boolean z12 = true;
        try {
            this.ivfTYNl = true;
            W7Cnq5 w7Cnq5AXYSYCVY = this.eLbhX59K.aXYSYCVY(aliKj1I, qLaNltKD);
            int iMTWLV = w7Cnq5AXYSYCVY.aXYSYCVY().mTWLV();
            while (true) {
                if (i10 >= iMTWLV) {
                    z11 = true;
                    break;
                }
                IMpOqqn iMpOqqn = (IMpOqqn) w7Cnq5AXYSYCVY.aXYSYCVY().rJCQt16(i10);
                i10 = (iMpOqqn.rjljd6i() || iMpOqqn.q1ORKN()) ? 0 : i10 + 1;
                z11 = false;
                break;
            }
            int iMTWLV2 = w7Cnq5AXYSYCVY.aXYSYCVY().mTWLV();
            for (int i11 = 0; i11 < iMTWLV2; i11++) {
                IMpOqqn iMpOqqn2 = (IMpOqqn) w7Cnq5AXYSYCVY.aXYSYCVY().rJCQt16(i11);
                if (z11 || VI3TfJlk.aXYSYCVY(iMpOqqn2)) {
                    androidx.compose.ui.node.EY5bX.aB0u11(this.eszJ2B0a, iMpOqqn2.oZ7qYn(), this.zDWsfFRp, O0DWnU.dUI84(iMpOqqn2.uYRSwDm(), O0DWnU.eszJ2B0a.zDWsfFRp()), false, 8, null);
                    if (!this.zDWsfFRp.isEmpty()) {
                        this.aXYSYCVY.eszJ2B0a(iMpOqqn2.osx7Pl0E(), this.zDWsfFRp, VI3TfJlk.aXYSYCVY(iMpOqqn2));
                        this.zDWsfFRp.clear();
                    }
                }
            }
            this.aXYSYCVY.ivfTYNl();
            boolean zELbhX59K = this.aXYSYCVY.eLbhX59K(w7Cnq5AXYSYCVY, z10);
            if (w7Cnq5AXYSYCVY.zDWsfFRp()) {
                z12 = false;
                break;
            }
            int iMTWLV3 = w7Cnq5AXYSYCVY.aXYSYCVY().mTWLV();
            int i12 = 0;
            while (true) {
                if (i12 >= iMTWLV3) {
                    z12 = false;
                    break;
                }
                IMpOqqn iMpOqqn3 = (IMpOqqn) w7Cnq5AXYSYCVY.aXYSYCVY().rJCQt16(i12);
                if (VI3TfJlk.qLLw0g(iMpOqqn3) && iMpOqqn3.mTWLV()) {
                    break;
                }
                i12++;
            }
            return ZKBAd.eszJ2B0a(zELbhX59K, z12);
        } finally {
            this.ivfTYNl = false;
        }
    }

    public final void eLbhX59K() {
        if (this.ivfTYNl) {
            return;
        }
        this.eLbhX59K.eszJ2B0a();
        this.aXYSYCVY.zDWsfFRp();
    }

    public final void eszJ2B0a() {
        this.aXYSYCVY.aXYSYCVY();
    }
}
