package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.AliKj1I;
import org.bouncycastle.crypto.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI {
    public AliKj1I aXYSYCVY;
    public org.bouncycastle.crypto.RFQ3AA8 eszJ2B0a;

    public Lx1jI(org.bouncycastle.crypto.RFQ3AA8 rfq3aa8, AliKj1I aliKj1I) {
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = aliKj1I;
    }

    public RkdvoZ eszJ2B0a() {
        return new RkdvoZ(this.eszJ2B0a.generateKeyPair(), this.aXYSYCVY);
    }
}
