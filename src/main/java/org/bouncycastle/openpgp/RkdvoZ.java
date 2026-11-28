package org.bouncycastle.openpgp;

import java.io.IOException;
import java.io.OutputStream;
import p211gr.FjjWA4N;
import p754yr.RNKsLmd;
import p754yr.YcaGN;

/* JADX INFO: loaded from: classes5.dex */
public class RkdvoZ {
    public int aXYSYCVY;
    public YcaGN eLbhX59K;
    public RNKsLmd eszJ2B0a;

    public RkdvoZ(p754yr.RFQ3AA8 rfq3aa8) {
        this(eszJ2B0a(rfq3aa8.dUI84()));
    }

    public static RNKsLmd eszJ2B0a(p754yr.IMpOqqn iMpOqqn) throws IOException {
        if (iMpOqqn instanceof RNKsLmd) {
            return (RNKsLmd) iMpOqqn;
        }
        throw new IOException("unexpected packet in stream: " + iMpOqqn);
    }

    public void aXYSYCVY(OutputStream outputStream) {
        eLbhX59K(outputStream, false);
    }

    public byte[] dUI84() {
        return this.eszJ2B0a.oZ7qYn();
    }

    public void eLbhX59K(OutputStream outputStream, boolean z10) {
        YcaGN ycaGN;
        p754yr.XbU7b xbU7b = outputStream instanceof p754yr.XbU7b ? (p754yr.XbU7b) outputStream : new p754yr.XbU7b(outputStream);
        xbU7b.zPJpxWz(this.eszJ2B0a);
        if (z10 || (ycaGN = this.eLbhX59K) == null) {
            return;
        }
        xbU7b.zPJpxWz(ycaGN);
    }

    public long ivfTYNl() {
        return this.eszJ2B0a.ivfTYNl();
    }

    public byte[] osx7Pl0E() throws XbU7b {
        p754yr.XR9Xco[] xR9XcoArrOsx7Pl0E = this.eszJ2B0a.osx7Pl0E();
        if (xR9XcoArrOsx7Pl0E == null) {
            return this.eszJ2B0a.dUI84();
        }
        if (xR9XcoArrOsx7Pl0E.length == 1) {
            return wt.AAnYcst.eLbhX59K(xR9XcoArrOsx7Pl0E[0].aXYSYCVY());
        }
        if (zDWsfFRp() == 22) {
            byte[] bArr = new byte[64];
            byte[] bArrELbhX59K = wt.AAnYcst.eLbhX59K(xR9XcoArrOsx7Pl0E[0].aXYSYCVY());
            byte[] bArrELbhX59K2 = wt.AAnYcst.eLbhX59K(xR9XcoArrOsx7Pl0E[1].aXYSYCVY());
            System.arraycopy(bArrELbhX59K, 0, bArr, 32 - bArrELbhX59K.length, bArrELbhX59K.length);
            System.arraycopy(bArrELbhX59K2, 0, bArr, 64 - bArrELbhX59K2.length, bArrELbhX59K2.length);
            return bArr;
        }
        try {
            p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
            w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(xR9XcoArrOsx7Pl0E[0].aXYSYCVY()));
            w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(xR9XcoArrOsx7Pl0E[1].aXYSYCVY()));
            return new FjjWA4N(w7Cnq5).getEncoded();
        } catch (IOException e10) {
            throw new XbU7b("exception encoding DSA sig.", e10);
        }
    }

    public int zDWsfFRp() {
        return this.eszJ2B0a.zDWsfFRp();
    }

    public RkdvoZ(RNKsLmd rNKsLmd) {
        this.eszJ2B0a = rNKsLmd;
        this.aXYSYCVY = rNKsLmd.rjljd6i();
        this.eLbhX59K = null;
    }

    public RkdvoZ(RNKsLmd rNKsLmd, YcaGN ycaGN) {
        this(rNKsLmd);
        this.eLbhX59K = ycaGN;
    }
}
