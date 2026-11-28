package org.bouncycastle.openpgp;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.Date;
import p754yr.I1KGSb0S;
import p754yr.RNKsLmd;

/* JADX INFO: loaded from: classes5.dex */
public class IMpOqqn {
    public byte dUI84;
    public OutputStream eLbhX59K;
    public Es.RFQ3AA8 ivfTYNl;
    public int osx7Pl0E;
    public Es.LNd998w zDWsfFRp;
    public I1KGSb0S[] eszJ2B0a = new I1KGSb0S[0];
    public I1KGSb0S[] aXYSYCVY = new I1KGSb0S[0];
    public int oZ7qYn = -1;

    public IMpOqqn(Es.LNd998w lNd998w) {
        this.zDWsfFRp = lNd998w;
    }

    public final void aXYSYCVY(byte b10) {
        try {
            this.eLbhX59K.write(b10);
        } catch (IOException e10) {
            throw new Jg4Z0Io9(e10.getMessage(), e10);
        }
    }

    public final boolean dUI84(I1KGSb0S[] i1KGSb0SArr, int i10) {
        for (int i11 = 0; i11 != i1KGSb0SArr.length; i11++) {
            if (i1KGSb0SArr[i11].aXYSYCVY() == i10) {
                return true;
            }
        }
        return false;
    }

    public RkdvoZ eLbhX59K() throws XbU7b {
        p754yr.XR9Xco[] xR9XcoArrEszJ2B0a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        I1KGSb0S[] i1KGSb0SArrOsx7Pl0E = !dUI84(this.aXYSYCVY, 2) ? osx7Pl0E(this.aXYSYCVY, new Ar.SFMiYa(false, new Date())) : this.aXYSYCVY;
        I1KGSb0S[] i1KGSb0SArrOsx7Pl0E2 = (dUI84(this.aXYSYCVY, 16) || dUI84(this.eszJ2B0a, 16)) ? this.eszJ2B0a : osx7Pl0E(this.eszJ2B0a, new Ar.XbU7b(false, this.ivfTYNl.ivfTYNl()));
        byte b10 = (byte) 4;
        try {
            byteArrayOutputStream.write(b10);
            byteArrayOutputStream.write((byte) this.osx7Pl0E);
            byteArrayOutputStream.write((byte) this.ivfTYNl.zDWsfFRp());
            byteArrayOutputStream.write((byte) this.ivfTYNl.eLbhX59K());
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            for (int i10 = 0; i10 != i1KGSb0SArrOsx7Pl0E.length; i10++) {
                i1KGSb0SArrOsx7Pl0E[i10].eszJ2B0a(byteArrayOutputStream2);
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            byteArrayOutputStream.write((byte) (byteArray.length >> 8));
            byteArrayOutputStream.write((byte) byteArray.length);
            byteArrayOutputStream.write(byteArray);
            byte[] byteArray2 = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.write(b10);
            byteArrayOutputStream.write(-1);
            byteArrayOutputStream.write((byte) (byteArray2.length >> 24));
            byteArrayOutputStream.write((byte) (byteArray2.length >> 16));
            byteArrayOutputStream.write((byte) (byteArray2.length >> 8));
            byteArrayOutputStream.write((byte) byteArray2.length);
            byte[] byteArray3 = byteArrayOutputStream.toByteArray();
            eszJ2B0a(byteArray3, 0, byteArray3.length);
            if (this.ivfTYNl.zDWsfFRp() == 3 || this.ivfTYNl.zDWsfFRp() == 1) {
                xR9XcoArrEszJ2B0a = new p754yr.XR9Xco[]{new p754yr.XR9Xco(new BigInteger(1, this.ivfTYNl.osx7Pl0E()))};
            } else if (this.ivfTYNl.zDWsfFRp() == 22) {
                byte[] bArrOsx7Pl0E = this.ivfTYNl.osx7Pl0E();
                xR9XcoArrEszJ2B0a = new p754yr.XR9Xco[]{new p754yr.XR9Xco(new BigInteger(1, wt.MY3jR.c1pvtY(bArrOsx7Pl0E, 0, bArrOsx7Pl0E.length / 2))), new p754yr.XR9Xco(new BigInteger(1, wt.MY3jR.c1pvtY(bArrOsx7Pl0E, bArrOsx7Pl0E.length / 2, bArrOsx7Pl0E.length)))};
            } else {
                xR9XcoArrEszJ2B0a = ZKBAd.eszJ2B0a(this.ivfTYNl.osx7Pl0E());
            }
            p754yr.XR9Xco[] xR9XcoArr = xR9XcoArrEszJ2B0a;
            byte[] bArrAXYSYCVY = this.ivfTYNl.aXYSYCVY();
            return new RkdvoZ(new RNKsLmd(this.osx7Pl0E, this.ivfTYNl.ivfTYNl(), this.ivfTYNl.zDWsfFRp(), this.ivfTYNl.eLbhX59K(), i1KGSb0SArrOsx7Pl0E, i1KGSb0SArrOsx7Pl0E2, new byte[]{bArrAXYSYCVY[0], bArrAXYSYCVY[1]}, xR9XcoArr));
        } catch (IOException e10) {
            throw new XbU7b("exception encoding hashed data.", e10);
        }
    }

    public final void eszJ2B0a(byte[] bArr, int i10, int i11) {
        try {
            this.eLbhX59K.write(bArr, i10, i11);
        } catch (IOException e10) {
            throw new Jg4Z0Io9(e10.getMessage(), e10);
        }
    }

    public void ivfTYNl(int i10, Gyx10a gyx10a) {
        Es.RFQ3AA8 rfq3aa8EszJ2B0a = this.zDWsfFRp.eszJ2B0a(i10, gyx10a);
        this.ivfTYNl = rfq3aa8EszJ2B0a;
        this.eLbhX59K = rfq3aa8EszJ2B0a.eszJ2B0a();
        this.osx7Pl0E = this.ivfTYNl.getType();
        this.dUI84 = (byte) 0;
        int i11 = this.oZ7qYn;
        if (i11 >= 0 && i11 != this.ivfTYNl.zDWsfFRp()) {
            throw new XbU7b("key algorithm mismatch");
        }
    }

    public void oZ7qYn(ItX6BnZf itX6BnZf) {
        if (itX6BnZf == null) {
            this.aXYSYCVY = new I1KGSb0S[0];
        } else {
            this.aXYSYCVY = itX6BnZf.eszJ2B0a();
        }
    }

    public final I1KGSb0S[] osx7Pl0E(I1KGSb0S[] i1KGSb0SArr, I1KGSb0S i1KGSb0S) {
        I1KGSb0S[] i1KGSb0SArr2 = new I1KGSb0S[i1KGSb0SArr.length + 1];
        i1KGSb0SArr2[0] = i1KGSb0S;
        System.arraycopy(i1KGSb0SArr, 0, i1KGSb0SArr2, 1, i1KGSb0SArr.length);
        return i1KGSb0SArr2;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000b  */
    public void rjljd6i(byte b10) {
        if (this.osx7Pl0E != 1) {
            aXYSYCVY(b10);
            return;
        }
        if (b10 == 13) {
            aXYSYCVY((byte) 13);
            aXYSYCVY((byte) 10);
        } else if (b10 != 10) {
            aXYSYCVY(b10);
        } else if (this.dUI84 != 13) {
            aXYSYCVY((byte) 13);
            aXYSYCVY((byte) 10);
        }
        this.dUI84 = b10;
    }

    public SFMiYa zDWsfFRp(boolean z10) {
        return new SFMiYa(new p754yr.RkdvoZ(this.osx7Pl0E, this.ivfTYNl.eLbhX59K(), this.ivfTYNl.zDWsfFRp(), this.ivfTYNl.ivfTYNl(), z10));
    }

    public void zPJpxWz(byte[] bArr, int i10, int i11) {
        if (this.osx7Pl0E != 1) {
            eszJ2B0a(bArr, i10, i11);
            return;
        }
        int i12 = i11 + i10;
        while (i10 != i12) {
            rjljd6i(bArr[i10]);
            i10++;
        }
    }
}
