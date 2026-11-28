package Ea;

import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JmXmcSi {
    public final RkdvoZ eszJ2B0a;

    public JmXmcSi(RkdvoZ rkdvoZ) {
        this.eszJ2B0a = (RkdvoZ) p269io.netty.util.internal.VVpVRy.eLbhX59K(rkdvoZ, "recordEncoder");
    }

    public static void aXYSYCVY(AXWzg4r aXWzg4r, Aa.Bv3FS bv3FS) {
        bv3FS.writeShort(aXWzg4r.id());
        int iEszJ2B0a = (aXWzg4r.wtGiK9b().eszJ2B0a() & UByte.MAX_VALUE) << 14;
        if (aXWzg4r.ceTXybVl()) {
            iEszJ2B0a |= 256;
        }
        bv3FS.writeShort(iEszJ2B0a);
        bv3FS.writeShort(aXWzg4r.fIz14cTt(GMtmhHQ.QUESTION));
        bv3FS.writeShort(0);
        bv3FS.writeShort(0);
        bv3FS.writeShort(aXWzg4r.fIz14cTt(GMtmhHQ.ADDITIONAL));
    }

    public final void eLbhX59K(AXWzg4r aXWzg4r, Aa.Bv3FS bv3FS) {
        int iFIz14cTt = aXWzg4r.fIz14cTt(GMtmhHQ.QUESTION);
        for (int i10 = 0; i10 < iFIz14cTt; i10++) {
            this.eszJ2B0a.aXYSYCVY((Jg4Z0Io9) aXWzg4r.egsKh(GMtmhHQ.QUESTION, i10), bv3FS);
        }
    }

    public void eszJ2B0a(AXWzg4r aXWzg4r, Aa.Bv3FS bv3FS) {
        aXYSYCVY(aXWzg4r, bv3FS);
        eLbhX59K(aXWzg4r, bv3FS);
        zDWsfFRp(aXWzg4r, GMtmhHQ.ADDITIONAL, bv3FS);
    }

    public final void zDWsfFRp(AXWzg4r aXWzg4r, GMtmhHQ gMtmhHQ, Aa.Bv3FS bv3FS) {
        int iFIz14cTt = aXWzg4r.fIz14cTt(gMtmhHQ);
        for (int i10 = 0; i10 < iFIz14cTt; i10++) {
            this.eszJ2B0a.eszJ2B0a(aXWzg4r.egsKh(gMtmhHQ, i10), bv3FS);
        }
    }
}
