package Ea;

import java.net.SocketAddress;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class ItX6BnZf {
    public final LksRT6 eszJ2B0a;

    public ItX6BnZf(LksRT6 lksRT6) {
        this.eszJ2B0a = (LksRT6) p269io.netty.util.internal.VVpVRy.eLbhX59K(lksRT6, "recordDecoder");
    }

    public final void aXYSYCVY(PGzD6265 pGzD6265, Aa.Bv3FS bv3FS, int i10) {
        while (i10 > 0) {
            pGzD6265.yxejkub(GMtmhHQ.QUESTION, this.eszJ2B0a.aXYSYCVY(bv3FS));
            i10--;
        }
    }

    public final boolean eLbhX59K(PGzD6265 pGzD6265, GMtmhHQ gMtmhHQ, Aa.Bv3FS bv3FS, int i10) {
        while (i10 > 0) {
            H8UuVVi h8UuVViEszJ2B0a = this.eszJ2B0a.eszJ2B0a(bv3FS);
            if (h8UuVViEszJ2B0a == null) {
                return false;
            }
            pGzD6265.yxejkub(gMtmhHQ, h8UuVViEszJ2B0a);
            i10--;
        }
        return true;
    }

    public final PGzD6265 eszJ2B0a(SocketAddress socketAddress, SocketAddress socketAddress2, Aa.Bv3FS bv3FS) {
        int unsignedShort = bv3FS.readUnsignedShort();
        int unsignedShort2 = bv3FS.readUnsignedShort();
        if ((unsignedShort2 >> 15) == 0) {
            throw new Da.RFQ3AA8("not a response");
        }
        PGzD6265 pGzD6265ZDWsfFRp = zDWsfFRp(socketAddress, socketAddress2, unsignedShort, VI3TfJlk.dUI84((byte) ((unsignedShort2 >> 11) & 15)), AliKj1I.dUI84((byte) (unsignedShort2 & 15)));
        pGzD6265ZDWsfFRp.dUI84(((unsignedShort2 >> 8) & 1) == 1);
        pGzD6265ZDWsfFRp.hOK23P5(((unsignedShort2 >> 10) & 1) == 1);
        pGzD6265ZDWsfFRp.d3penA(((unsignedShort2 >> 9) & 1) == 1);
        pGzD6265ZDWsfFRp.ydGaB1bU(((unsignedShort2 >> 7) & 1) == 1);
        pGzD6265ZDWsfFRp.nyeBEo((unsignedShort2 >> 4) & 7);
        try {
            int unsignedShort3 = bv3FS.readUnsignedShort();
            int unsignedShort4 = bv3FS.readUnsignedShort();
            int unsignedShort5 = bv3FS.readUnsignedShort();
            int unsignedShort6 = bv3FS.readUnsignedShort();
            aXYSYCVY(pGzD6265ZDWsfFRp, bv3FS, unsignedShort3);
            if (!eLbhX59K(pGzD6265ZDWsfFRp, GMtmhHQ.ANSWER, bv3FS, unsignedShort4) || !eLbhX59K(pGzD6265ZDWsfFRp, GMtmhHQ.AUTHORITY, bv3FS, unsignedShort5)) {
                return pGzD6265ZDWsfFRp;
            }
            eLbhX59K(pGzD6265ZDWsfFRp, GMtmhHQ.ADDITIONAL, bv3FS, unsignedShort6);
            return pGzD6265ZDWsfFRp;
        } catch (Throwable th2) {
            pGzD6265ZDWsfFRp.release();
            throw th2;
        }
    }

    public abstract PGzD6265 zDWsfFRp(SocketAddress socketAddress, SocketAddress socketAddress2, int i10, VI3TfJlk vI3TfJlk, AliKj1I aliKj1I);
}
