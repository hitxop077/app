package org.bouncycastle.openpgp;

import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import kotlin.UByte;
import net.one97.storefront.customviews.PriceRangeSeekBar;

/* JADX INFO: loaded from: classes5.dex */
public class XR9Xco {
    public NUIvmoc aXYSYCVY;
    public p754yr.Qq2TyU2J eszJ2B0a;

    public XR9Xco(p754yr.Qq2TyU2J qq2TyU2J, NUIvmoc nUIvmoc) {
        this.eszJ2B0a = qq2TyU2J;
        this.aXYSYCVY = nUIvmoc;
    }

    public static byte[] eszJ2B0a(Es.Bv3FS bv3FS, byte[] bArr, int i10) throws XbU7b {
        if (bv3FS == null) {
            int i11 = 0;
            for (int i12 = 0; i12 != i10; i12++) {
                i11 += bArr[i12] & UByte.MAX_VALUE;
            }
            return new byte[]{(byte) (i11 >> 8), (byte) i11};
        }
        OutputStream outputStreamEszJ2B0a = bv3FS.eszJ2B0a();
        try {
            outputStreamEszJ2B0a.write(bArr, 0, i10);
            outputStreamEszJ2B0a.close();
            return bv3FS.aXYSYCVY();
        } catch (Exception e10) {
            throw new XbU7b("checksum digest calculation failed: " + e10.getMessage(), e10);
        }
    }

    public final byte[] aXYSYCVY(Es.AAnYcst aAnYcst) throws XbU7b {
        Es.AAnYcst aAnYcst2 = aAnYcst;
        byte[] bArrOZ7qYn = this.eszJ2B0a.oZ7qYn();
        if (this.eszJ2B0a.aXYSYCVY() == 0) {
            return bArrOZ7qYn;
        }
        try {
            int i10 = 0;
            if (this.eszJ2B0a.ivfTYNl().ivfTYNl() == 4) {
                byte[] bArrELbhX59K = aAnYcst2.eLbhX59K(this.eszJ2B0a.aXYSYCVY(), aAnYcst2.aXYSYCVY(this.eszJ2B0a.aXYSYCVY(), this.eszJ2B0a.osx7Pl0E()), this.eszJ2B0a.zDWsfFRp(), bArrOZ7qYn, 0, bArrOZ7qYn.length);
                boolean z10 = this.eszJ2B0a.dUI84() == 254;
                byte[] bArrEszJ2B0a = eszJ2B0a(z10 ? aAnYcst2.eszJ2B0a(2) : null, bArrELbhX59K, z10 ? bArrELbhX59K.length - 20 : bArrELbhX59K.length - 2);
                while (i10 != bArrEszJ2B0a.length) {
                    if (bArrEszJ2B0a[i10] != bArrELbhX59K[(bArrELbhX59K.length - bArrEszJ2B0a.length) + i10]) {
                        throw new XbU7b("checksum mismatch at " + i10 + " of " + bArrEszJ2B0a.length);
                    }
                    i10++;
                }
                return bArrELbhX59K;
            }
            byte[] bArrAXYSYCVY = aAnYcst2.aXYSYCVY(this.eszJ2B0a.aXYSYCVY(), this.eszJ2B0a.osx7Pl0E());
            int length = bArrOZ7qYn.length;
            byte[] bArr = new byte[length];
            int length2 = this.eszJ2B0a.zDWsfFRp().length;
            byte[] bArr2 = new byte[length2];
            System.arraycopy(this.eszJ2B0a.zDWsfFRp(), 0, bArr2, 0, length2);
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 4; i11 != i13; i13 = 4) {
                byte b10 = bArrOZ7qYn[i12];
                int i14 = i12 + 1;
                int i15 = ((((b10 & UByte.MAX_VALUE) << 8) | (bArrOZ7qYn[i14] & UByte.MAX_VALUE)) + 7) / 8;
                bArr[i12] = b10;
                bArr[i14] = bArrOZ7qYn[i14];
                int i16 = i12 + 2;
                if (i15 > bArrOZ7qYn.length - i16) {
                    throw new XbU7b("out of range encLen found in encData");
                }
                byte[] bArrELbhX59K2 = aAnYcst2.eLbhX59K(this.eszJ2B0a.aXYSYCVY(), bArrAXYSYCVY, bArr2, bArrOZ7qYn, i16, i15);
                System.arraycopy(bArrELbhX59K2, 0, bArr, i16, bArrELbhX59K2.length);
                i12 += i15 + 2;
                if (i11 != 3) {
                    System.arraycopy(bArrOZ7qYn, i12 - length2, bArr2, 0, length2);
                }
                i11++;
                aAnYcst2 = aAnYcst;
            }
            bArr[i12] = bArrOZ7qYn[i12];
            int i17 = i12 + 1;
            bArr[i17] = bArrOZ7qYn[i17];
            int i18 = (bArrOZ7qYn[i17] & UByte.MAX_VALUE) | ((bArrOZ7qYn[i12] << 8) & PriceRangeSeekBar.ACTION_POINTER_INDEX_MASK);
            int i19 = 0;
            while (i10 < length - 2) {
                i19 += bArr[i10] & UByte.MAX_VALUE;
                i10++;
            }
            int i20 = 65535 & i19;
            if (i20 == i18) {
                return bArr;
            }
            throw new XbU7b("checksum mismatch: passphrase wrong, expected " + Integer.toHexString(i18) + " found " + Integer.toHexString(i20));
        } catch (XbU7b e10) {
            throw e10;
        } catch (Exception e11) {
            throw new XbU7b("Exception decrypting key", e11);
        }
    }

    public Gyx10a eLbhX59K(Es.AAnYcst aAnYcst) throws XbU7b {
        if (osx7Pl0E()) {
            return null;
        }
        p754yr.AliKj1I aliKj1IIvfTYNl = this.eszJ2B0a.ivfTYNl();
        try {
            p754yr.RFQ3AA8 rfq3aa8 = new p754yr.RFQ3AA8(new ByteArrayInputStream(aXYSYCVY(aAnYcst)));
            int iAXYSYCVY = aliKj1IIvfTYNl.aXYSYCVY();
            if (iAXYSYCVY == 1 || iAXYSYCVY == 2 || iAXYSYCVY == 3) {
                return new Gyx10a(zDWsfFRp(), aliKj1IIvfTYNl, new p754yr.ZKBAd(rfq3aa8));
            }
            if (iAXYSYCVY == 22) {
                return new Gyx10a(zDWsfFRp(), aliKj1IIvfTYNl, new p754yr.Gyx10a(rfq3aa8));
            }
            switch (iAXYSYCVY) {
                case 16:
                case 20:
                    return new Gyx10a(zDWsfFRp(), aliKj1IIvfTYNl, new p754yr.O5Z56VT6(rfq3aa8));
                case 17:
                    return new Gyx10a(zDWsfFRp(), aliKj1IIvfTYNl, new p754yr.Lx1jI(rfq3aa8));
                case 18:
                case 19:
                    return new Gyx10a(zDWsfFRp(), aliKj1IIvfTYNl, new p754yr.U080F(rfq3aa8));
                default:
                    throw new XbU7b("unknown public key algorithm encountered");
            }
        } catch (XbU7b e10) {
            throw e10;
        } catch (Exception e11) {
            throw new XbU7b("Exception constructing key", e11);
        }
    }

    public NUIvmoc ivfTYNl() {
        return this.aXYSYCVY;
    }

    public boolean osx7Pl0E() {
        byte[] bArrOZ7qYn = this.eszJ2B0a.oZ7qYn();
        return bArrOZ7qYn == null || bArrOZ7qYn.length < 1;
    }

    public long zDWsfFRp() {
        return this.aXYSYCVY.aXYSYCVY();
    }
}
