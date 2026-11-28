package Fs;

import Es.Gyx10a;
import Es.O5Z56VT6;
import Es.U080F;
import Or.AliKj1I;
import Or.BcXKTU;
import Or.PGzD6265;
import Or.QChIE25g;
import Or.VX4rr;
import Or.XR9Xco;
import java.io.IOException;
import org.bouncycastle.crypto.FsJiNjAN;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW implements Gyx10a {
    public static final GU39Hcg aXYSYCVY = new GU39Hcg();
    public final org.bouncycastle.openpgp.Gyx10a eszJ2B0a;

    public HicDZW(org.bouncycastle.openpgp.Gyx10a gyx10a) {
        this.eszJ2B0a = gyx10a;
    }

    @Override // Es.Gyx10a
    public byte[] aXYSYCVY(int i10, byte[][] bArr) throws org.bouncycastle.openpgp.XbU7b {
        byte[] bArrAXYSYCVY;
        try {
            Or.AAnYcst aAnYcstEszJ2B0a = aXYSYCVY.eszJ2B0a(this.eszJ2B0a);
            if (i10 != 18) {
                org.bouncycastle.crypto.XbU7b xbU7b = new org.bouncycastle.crypto.XbU7b(MY3jR.eLbhX59K(i10));
                xbU7b.aXYSYCVY(false, aAnYcstEszJ2B0a);
                if (i10 == 2 || i10 == 1) {
                    byte[] bArr2 = bArr[0];
                    xbU7b.eLbhX59K(bArr2, 2, bArr2.length - 2);
                } else {
                    int iBitLength = (((QChIE25g) aAnYcstEszJ2B0a).aXYSYCVY().eLbhX59K().bitLength() + 7) / 8;
                    byte[] bArr3 = new byte[iBitLength];
                    byte[] bArr4 = bArr[0];
                    if (bArr4.length - 2 > iBitLength) {
                        xbU7b.eLbhX59K(bArr4, 3, bArr4.length - 3);
                    } else {
                        System.arraycopy(bArr4, 2, bArr3, iBitLength - (bArr4.length - 2), bArr4.length - 2);
                        xbU7b.eLbhX59K(bArr3, 0, iBitLength);
                    }
                    byte[] bArr5 = bArr[1];
                    for (int i11 = 0; i11 != iBitLength; i11++) {
                        bArr3[i11] = 0;
                    }
                    if (bArr5.length - 2 > iBitLength) {
                        xbU7b.eLbhX59K(bArr5, 3, bArr5.length - 3);
                    } else {
                        System.arraycopy(bArr5, 2, bArr3, iBitLength - (bArr5.length - 2), bArr5.length - 2);
                        xbU7b.eLbhX59K(bArr3, 0, iBitLength);
                    }
                }
                return xbU7b.eszJ2B0a();
            }
            p754yr.Bv3FS bv3FS = (p754yr.Bv3FS) this.eszJ2B0a.eLbhX59K().zDWsfFRp();
            byte[] bArr6 = bArr[0];
            int i12 = ((((bArr6[0] & 255) << 8) + (bArr6[1] & 255)) + 7) / 8;
            int i13 = i12 + 2;
            int i14 = i12 + 3;
            if (i14 > bArr6.length) {
                throw new org.bouncycastle.openpgp.XbU7b("encoded length out of range");
            }
            byte[] bArr7 = new byte[i12];
            System.arraycopy(bArr6, 2, bArr7, 0, i12);
            int i15 = bArr6[i13] & 255;
            if (i14 + i15 > bArr6.length) {
                throw new org.bouncycastle.openpgp.XbU7b("encoded length out of range");
            }
            byte[] bArr8 = new byte[i15];
            System.arraycopy(bArr6, i14, bArr8, 0, i15);
            if (!bv3FS.aXYSYCVY().mTWLV(p303jr.MY3jR.eLbhX59K)) {
                XR9Xco xR9XcoAXYSYCVY = ((PGzD6265) aAnYcstEszJ2B0a).aXYSYCVY();
                AliKj1I aliKj1I = new AliKj1I(xR9XcoAXYSYCVY.eszJ2B0a().qLLw0g(bArr7), xR9XcoAXYSYCVY);
                Br.RFQ3AA8 rfq3aa8 = new Br.RFQ3AA8();
                rfq3aa8.init(aAnYcstEszJ2B0a);
                bArrAXYSYCVY = wt.AAnYcst.aXYSYCVY(rfq3aa8.aXYSYCVY(), rfq3aa8.eszJ2B0a(aliKj1I));
            } else {
                if (i12 != 33 || 64 != bArr7[0]) {
                    throw new IllegalArgumentException("Invalid Curve25519 public key");
                }
                BcXKTU bcXKTU = new BcXKTU(bArr7, 1);
                Br.JQAVH jqavh = new Br.JQAVH();
                jqavh.init(aAnYcstEszJ2B0a);
                bArrAXYSYCVY = new byte[jqavh.aXYSYCVY()];
                jqavh.eszJ2B0a(bcXKTU, bArrAXYSYCVY, 0);
            }
            VX4rr vX4rr = new VX4rr(new Bv3FS(new W7Cnq5().get(bv3FS.ivfTYNl()), bv3FS.osx7Pl0E()).aXYSYCVY(bArrAXYSYCVY, O5Z56VT6.eszJ2B0a(this.eszJ2B0a.eLbhX59K(), new AAnYcst())));
            FsJiNjAN fsJiNjANIvfTYNl = MY3jR.ivfTYNl(bv3FS.osx7Pl0E());
            fsJiNjANIvfTYNl.init(false, vX4rr);
            return U080F.aXYSYCVY(fsJiNjANIvfTYNl.aXYSYCVY(bArr8, 0, i15));
        } catch (IOException e10) {
            throw new org.bouncycastle.openpgp.XbU7b("exception creating user keying material: " + e10.getMessage(), e10);
        } catch (org.bouncycastle.crypto.PGzD6265 e11) {
            throw new org.bouncycastle.openpgp.XbU7b("exception decrypting session info: " + e11.getMessage(), e11);
        }
    }

    @Override // Es.HicDZW
    public Es.GU39Hcg eszJ2B0a(boolean z10, int i10, byte[] bArr) {
        return Lx1jI.eszJ2B0a(z10, MY3jR.eszJ2B0a(i10), bArr);
    }
}
