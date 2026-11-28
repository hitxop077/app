package org.bouncycastle.openpgp;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class SFMiYa {
    public int aXYSYCVY;
    public Es.N1vNRFSd eLbhX59K;
    public p754yr.RkdvoZ eszJ2B0a;
    public OutputStream ivfTYNl;
    public byte zDWsfFRp;

    public SFMiYa(p754yr.RFQ3AA8 rfq3aa8) {
        this(eLbhX59K(rfq3aa8.dUI84()));
    }

    public static p754yr.RkdvoZ eLbhX59K(p754yr.IMpOqqn iMpOqqn) throws IOException {
        if (iMpOqqn instanceof p754yr.RkdvoZ) {
            return (p754yr.RkdvoZ) iMpOqqn;
        }
        throw new IOException("unexpected packet in stream: " + iMpOqqn);
    }

    public final void aXYSYCVY(byte b10) {
        try {
            this.ivfTYNl.write(b10);
        } catch (IOException e10) {
            throw new Jg4Z0Io9(e10.getMessage(), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000b  */
    public void dUI84(byte b10) {
        if (this.aXYSYCVY != 1) {
            aXYSYCVY(b10);
            return;
        }
        if (b10 == 13) {
            aXYSYCVY((byte) 13);
            aXYSYCVY((byte) 10);
        } else if (b10 != 10) {
            aXYSYCVY(b10);
        } else if (this.zDWsfFRp != 13) {
            aXYSYCVY((byte) 13);
            aXYSYCVY((byte) 10);
        }
        this.zDWsfFRp = b10;
    }

    public final void eszJ2B0a(byte[] bArr, int i10, int i11) {
        try {
            this.ivfTYNl.write(bArr, i10, i11);
        } catch (IOException e10) {
            throw new Jg4Z0Io9(e10.getMessage(), e10);
        }
    }

    public long ivfTYNl() {
        return this.eszJ2B0a.zDWsfFRp();
    }

    public void oZ7qYn(byte[] bArr) {
        if (this.aXYSYCVY != 1) {
            eszJ2B0a(bArr, 0, bArr.length);
            return;
        }
        for (int i10 = 0; i10 != bArr.length; i10++) {
            dUI84(bArr[i10]);
        }
    }

    public void osx7Pl0E(Es.W7Cnq5 w7Cnq5, NUIvmoc nUIvmoc) {
        Es.N1vNRFSd n1vNRFSdEszJ2B0a = w7Cnq5.eszJ2B0a(this.eszJ2B0a.eLbhX59K(), this.eszJ2B0a.aXYSYCVY()).eszJ2B0a(nUIvmoc);
        this.eLbhX59K = n1vNRFSdEszJ2B0a;
        this.zDWsfFRp = (byte) 0;
        this.ivfTYNl = n1vNRFSdEszJ2B0a.eszJ2B0a();
    }

    public boolean rjljd6i(RkdvoZ rkdvoZ) throws XbU7b {
        try {
            this.ivfTYNl.write(rkdvoZ.dUI84());
            this.ivfTYNl.close();
            return this.eLbhX59K.verify(rkdvoZ.osx7Pl0E());
        } catch (IOException e10) {
            throw new XbU7b("unable to add trailer: " + e10.getMessage(), e10);
        }
    }

    public void zDWsfFRp(OutputStream outputStream) {
        (outputStream instanceof p754yr.XbU7b ? (p754yr.XbU7b) outputStream : new p754yr.XbU7b(outputStream)).zPJpxWz(this.eszJ2B0a);
    }

    public SFMiYa(p754yr.RkdvoZ rkdvoZ) {
        this.eszJ2B0a = rkdvoZ;
        this.aXYSYCVY = rkdvoZ.ivfTYNl();
    }
}
