package Gr;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class FsJiNjAN {
    public final AAnYcst aXYSYCVY;
    public SecureRandom dUI84;
    public boolean eLbhX59K;
    public final org.bouncycastle.crypto.LksRT6 eszJ2B0a;
    public Or.XR9Xco ivfTYNl;
    public int osx7Pl0E;
    public Or.RkdvoZ zDWsfFRp;

    public enum AAnYcst {
        C1C2C3,
        C1C3C2
    }

    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[AAnYcst.C1C3C2.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public FsJiNjAN() {
        this(new Er.EY5bX());
    }

    public p638us.GU39Hcg aXYSYCVY() {
        return new p638us.Lx1jI();
    }

    public final void dUI84(org.bouncycastle.crypto.LksRT6 lksRT6, p638us.HicDZW hicDZW, byte[] bArr) {
        wt.Lx1jI lx1jI;
        wt.Lx1jI lx1jICopy;
        int digestSize = lksRT6.getDigestSize();
        byte[] bArr2 = new byte[Math.max(4, digestSize)];
        if (lksRT6 instanceof wt.Lx1jI) {
            eszJ2B0a(lksRT6, hicDZW.osx7Pl0E());
            eszJ2B0a(lksRT6, hicDZW.dUI84());
            lx1jI = (wt.Lx1jI) lksRT6;
            lx1jICopy = lx1jI.copy();
        } else {
            lx1jI = null;
            lx1jICopy = null;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < bArr.length) {
            if (lx1jI != null) {
                lx1jI.eszJ2B0a(lx1jICopy);
            } else {
                eszJ2B0a(lksRT6, hicDZW.osx7Pl0E());
                eszJ2B0a(lksRT6, hicDZW.dUI84());
            }
            i11++;
            wt.SFMiYa.dUI84(i11, bArr2, 0);
            lksRT6.update(bArr2, 0, 4);
            lksRT6.doFinal(bArr2, 0);
            int iMin = Math.min(digestSize, bArr.length - i10);
            wt.RFQ3AA8.aXYSYCVY(iMin, bArr2, 0, bArr, i10);
            i10 += iMin;
        }
    }

    public final byte[] eLbhX59K(byte[] bArr, int i10, int i11) throws org.bouncycastle.crypto.PGzD6265 {
        int i12;
        int i13 = (this.osx7Pl0E * 2) + 1;
        byte[] bArr2 = new byte[i13];
        System.arraycopy(bArr, i10, bArr2, 0, i13);
        p638us.HicDZW hicDZWQLLw0g = this.ivfTYNl.eszJ2B0a().qLLw0g(bArr2);
        if (hicDZWQLLw0g.eImdmIyv(this.ivfTYNl.eLbhX59K()).n84TFkA9()) {
            throw new org.bouncycastle.crypto.PGzD6265("[h]C1 at infinity");
        }
        p638us.HicDZW hicDZWETQUrp = hicDZWQLLw0g.eImdmIyv(((Or.PGzD6265) this.zDWsfFRp).eLbhX59K()).eTQUrp();
        int digestSize = this.eszJ2B0a.getDigestSize();
        int i14 = (i11 - i13) - digestSize;
        byte[] bArr3 = new byte[i14];
        AAnYcst aAnYcst = this.aXYSYCVY;
        AAnYcst aAnYcst2 = AAnYcst.C1C3C2;
        if (aAnYcst == aAnYcst2) {
            System.arraycopy(bArr, i10 + i13 + digestSize, bArr3, 0, i14);
        } else {
            System.arraycopy(bArr, i10 + i13, bArr3, 0, i14);
        }
        dUI84(this.eszJ2B0a, hicDZWETQUrp, bArr3);
        int digestSize2 = this.eszJ2B0a.getDigestSize();
        byte[] bArr4 = new byte[digestSize2];
        eszJ2B0a(this.eszJ2B0a, hicDZWETQUrp.osx7Pl0E());
        this.eszJ2B0a.update(bArr3, 0, i14);
        eszJ2B0a(this.eszJ2B0a, hicDZWETQUrp.dUI84());
        this.eszJ2B0a.doFinal(bArr4, 0);
        if (this.aXYSYCVY == aAnYcst2) {
            i12 = 0;
            for (int i15 = 0; i15 != digestSize2; i15++) {
                i12 |= bArr4[i15] ^ bArr[(i10 + i13) + i15];
            }
        } else {
            i12 = 0;
            for (int i16 = 0; i16 != digestSize2; i16++) {
                i12 |= bArr4[i16] ^ bArr[((i10 + i13) + i14) + i16];
            }
        }
        wt.MY3jR.mK94T(bArr2, (byte) 0);
        wt.MY3jR.mK94T(bArr4, (byte) 0);
        if (i12 == 0) {
            return bArr3;
        }
        wt.MY3jR.mK94T(bArr3, (byte) 0);
        throw new org.bouncycastle.crypto.PGzD6265("invalid cipher text");
    }

    public final void eszJ2B0a(org.bouncycastle.crypto.LksRT6 lksRT6, p638us.XbU7b xbU7b) {
        byte[] bArrAXYSYCVY = wt.AAnYcst.aXYSYCVY(this.osx7Pl0E, xbU7b.oyaOvpOs());
        lksRT6.update(bArrAXYSYCVY, 0, bArrAXYSYCVY.length);
    }

    public int ivfTYNl(int i10) {
        return (this.osx7Pl0E * 2) + 1 + i10 + this.eszJ2B0a.getDigestSize();
    }

    public final BigInteger oZ7qYn() {
        int iBitLength = this.ivfTYNl.ivfTYNl().bitLength();
        while (true) {
            BigInteger bigIntegerIvfTYNl = wt.AAnYcst.ivfTYNl(iBitLength, this.dUI84);
            if (!bigIntegerIvfTYNl.equals(wt.AAnYcst.eszJ2B0a) && bigIntegerIvfTYNl.compareTo(this.ivfTYNl.ivfTYNl()) < 0) {
                return bigIntegerIvfTYNl;
            }
        }
    }

    public void osx7Pl0E(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        this.eLbhX59K = z10;
        if (z10) {
            Or.TPlO3 tPlO3 = (Or.TPlO3) jqavh;
            Or.RkdvoZ rkdvoZ = (Or.RkdvoZ) tPlO3.eszJ2B0a();
            this.zDWsfFRp = rkdvoZ;
            this.ivfTYNl = rkdvoZ.aXYSYCVY();
            if (((Or.AliKj1I) this.zDWsfFRp).eLbhX59K().eImdmIyv(this.ivfTYNl.eLbhX59K()).n84TFkA9()) {
                throw new IllegalArgumentException("invalid key: [h]Q at infinity");
            }
            this.dUI84 = tPlO3.aXYSYCVY();
        } else {
            Or.RkdvoZ rkdvoZ2 = (Or.RkdvoZ) jqavh;
            this.zDWsfFRp = rkdvoZ2;
            this.ivfTYNl = rkdvoZ2.aXYSYCVY();
        }
        this.osx7Pl0E = (this.ivfTYNl.eszJ2B0a().n84TFkA9() + 7) / 8;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst("SM2", Dr.MY3jR.aXYSYCVY(this.ivfTYNl.eszJ2B0a()), this.zDWsfFRp, TPlO3.eszJ2B0a(z10)));
    }

    public final boolean rjljd6i(byte[] bArr, byte[] bArr2, int i10) {
        for (int i11 = 0; i11 != bArr.length; i11++) {
            if (bArr[i11] != bArr2[i10 + i11]) {
                return false;
            }
        }
        return true;
    }

    public final byte[] zDWsfFRp(byte[] bArr, int i10, int i11) {
        byte[] bArrQ1ORKN;
        p638us.HicDZW hicDZWETQUrp;
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        p638us.GU39Hcg gU39HcgAXYSYCVY = aXYSYCVY();
        do {
            BigInteger bigIntegerOZ7qYn = oZ7qYn();
            bArrQ1ORKN = gU39HcgAXYSYCVY.eszJ2B0a(this.ivfTYNl.aXYSYCVY(), bigIntegerOZ7qYn).eTQUrp().q1ORKN(false);
            hicDZWETQUrp = ((Or.AliKj1I) this.zDWsfFRp).eLbhX59K().eImdmIyv(bigIntegerOZ7qYn).eTQUrp();
            dUI84(this.eszJ2B0a, hicDZWETQUrp, bArr2);
        } while (rjljd6i(bArr2, bArr, i10));
        byte[] bArr3 = new byte[this.eszJ2B0a.getDigestSize()];
        eszJ2B0a(this.eszJ2B0a, hicDZWETQUrp.osx7Pl0E());
        this.eszJ2B0a.update(bArr, i10, i11);
        eszJ2B0a(this.eszJ2B0a, hicDZWETQUrp.dUI84());
        this.eszJ2B0a.doFinal(bArr3, 0);
        return MY3jR.eszJ2B0a[this.aXYSYCVY.ordinal()] != 1 ? wt.MY3jR.rJCQt16(bArrQ1ORKN, bArr2, bArr3) : wt.MY3jR.rJCQt16(bArrQ1ORKN, bArr3, bArr2);
    }

    public byte[] zPJpxWz(byte[] bArr, int i10, int i11) {
        if (i10 + i11 > bArr.length || i11 == 0) {
            throw new org.bouncycastle.crypto.AXWzg4r("input buffer too short");
        }
        return this.eLbhX59K ? zDWsfFRp(bArr, i10, i11) : eLbhX59K(bArr, i10, i11);
    }

    public FsJiNjAN(org.bouncycastle.crypto.LksRT6 lksRT6) {
        this(lksRT6, AAnYcst.C1C2C3);
    }

    public FsJiNjAN(org.bouncycastle.crypto.LksRT6 lksRT6, AAnYcst aAnYcst) {
        if (aAnYcst == null) {
            throw new IllegalArgumentException("mode cannot be NULL");
        }
        this.eszJ2B0a = lksRT6;
        this.aXYSYCVY = aAnYcst;
    }
}
