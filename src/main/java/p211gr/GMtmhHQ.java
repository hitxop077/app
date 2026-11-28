package p211gr;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class GMtmhHQ {
    public final int aXYSYCVY;
    public final byte[][] eLbhX59K;
    public final InputStream eszJ2B0a;

    public GMtmhHQ(InputStream inputStream, int i10, byte[][] bArr) {
        this.eszJ2B0a = inputStream;
        this.aXYSYCVY = i10;
        this.eLbhX59K = bArr;
    }

    public RkdvoZ aXYSYCVY(int i10, int i11, boolean z10) {
        return !z10 ? AfGFIA.d3penA(i10, i11, ((MNBnd) this.eszJ2B0a).oZ7qYn()) : AfGFIA.egsKh(i10, i11, oZ7qYn());
    }

    public XbU7b dUI84() throws IOException {
        int i10 = this.eszJ2B0a.read();
        if (i10 < 0) {
            return null;
        }
        return eszJ2B0a(i10);
    }

    public RkdvoZ eLbhX59K(int i10, int i11) {
        return AfGFIA.ceTXybVl(i10, i11, oZ7qYn());
    }

    public XbU7b eszJ2B0a(int i10) throws IOException {
        rjljd6i(false);
        int iUYRSwDm = U080F.uYRSwDm(this.eszJ2B0a, i10);
        int iQ1ORKN = U080F.q1ORKN(this.eszJ2B0a, this.aXYSYCVY, iUYRSwDm == 3 || iUYRSwDm == 4 || iUYRSwDm == 16 || iUYRSwDm == 17 || iUYRSwDm == 8);
        if (iQ1ORKN < 0) {
            if ((i10 & 32) == 0) {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
            GMtmhHQ gMtmhHQ = new GMtmhHQ(new F2eIDhA8(this.eszJ2B0a, this.aXYSYCVY), this.aXYSYCVY, this.eLbhX59K);
            int i11 = i10 & 192;
            return i11 != 0 ? new B7egvu(i11, iUYRSwDm, gMtmhHQ) : gMtmhHQ.ivfTYNl(iUYRSwDm);
        }
        MNBnd mNBnd = new MNBnd(this.eszJ2B0a, iQ1ORKN, this.aXYSYCVY);
        if ((i10 & 224) == 0) {
            return osx7Pl0E(iUYRSwDm, mNBnd);
        }
        GMtmhHQ gMtmhHQ2 = new GMtmhHQ(mNBnd, mNBnd.eszJ2B0a(), this.eLbhX59K);
        int i12 = i10 & 192;
        if (i12 != 0) {
            return new C7hy1o(i12, iUYRSwDm, (i10 & 32) != 0, gMtmhHQ2);
        }
        return gMtmhHQ2.zDWsfFRp(iUYRSwDm);
    }

    public XbU7b ivfTYNl(int i10) throws HicDZW {
        if (i10 == 3) {
            return new FsJiNjAN(this);
        }
        if (i10 == 4) {
            return new ZTkvew3(this);
        }
        if (i10 == 8) {
            return new D4KLUvX(this);
        }
        if (i10 == 16) {
            return new AL02fFI(this);
        }
        if (i10 == 17) {
            return new ZnYtB8l(this);
        }
        throw new HicDZW("unknown BER object encountered: 0x" + Integer.toHexString(i10));
    }

    public W7Cnq5 oZ7qYn() throws IOException {
        int i10 = this.eszJ2B0a.read();
        if (i10 < 0) {
            return new W7Cnq5(0);
        }
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        do {
            XbU7b xbU7bEszJ2B0a = eszJ2B0a(i10);
            w7Cnq5.eszJ2B0a(xbU7bEszJ2B0a instanceof XaeRKn ? ((XaeRKn) xbU7bEszJ2B0a).getLoadedObject() : xbU7bEszJ2B0a.toASN1Primitive());
            i10 = this.eszJ2B0a.read();
        } while (i10 >= 0);
        return w7Cnq5;
    }

    public XbU7b osx7Pl0E(int i10, MNBnd mNBnd) throws HicDZW {
        if (i10 == 3) {
            return new IDClkQ0(mNBnd);
        }
        if (i10 == 4) {
            return new AjKBk(mNBnd);
        }
        if (i10 == 8) {
            throw new HicDZW("externals must use constructed encoding (see X.690 8.18)");
        }
        if (i10 == 16) {
            throw new HicDZW("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
        }
        if (i10 == 17) {
            throw new HicDZW("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
        }
        try {
            return U080F.dUI84(i10, mNBnd, this.eLbhX59K);
        } catch (IllegalArgumentException e10) {
            throw new HicDZW("corrupted stream detected", e10);
        }
    }

    public final void rjljd6i(boolean z10) {
        InputStream inputStream = this.eszJ2B0a;
        if (inputStream instanceof F2eIDhA8) {
            ((F2eIDhA8) inputStream).dUI84(z10);
        }
    }

    public XbU7b zDWsfFRp(int i10) throws HicDZW {
        if (i10 == 3) {
            return new FsJiNjAN(this);
        }
        if (i10 == 4) {
            return new ZTkvew3(this);
        }
        if (i10 == 8) {
            return new D4KLUvX(this);
        }
        if (i10 == 16) {
            return new HTDmd(this);
        }
        if (i10 == 17) {
            return new EfnyevO(this);
        }
        throw new HicDZW("unknown DL object encountered: 0x" + Integer.toHexString(i10));
    }
}
