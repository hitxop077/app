package Fs;

import Es.NUIvmoc;
import Es.O5Z56VT6;
import Es.U080F;
import Or.BcXKTU;
import Or.LksRT6;
import Or.ROakya;
import Or.TPlO3;
import Or.VX4rr;
import Or.XR9Xco;
import java.io.IOException;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.FsJiNjAN;
import org.bouncycastle.crypto.PGzD6265;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import p754yr.AliKj1I;

/* JADX INFO: loaded from: classes5.dex */
public class JQAVH extends NUIvmoc {
    public SecureRandom eLbhX59K;
    public GU39Hcg zDWsfFRp;

    public JQAVH(org.bouncycastle.openpgp.NUIvmoc nUIvmoc) {
        super(nUIvmoc);
        this.zDWsfFRp = new GU39Hcg();
    }

    @Override // Es.NUIvmoc
    public byte[] eLbhX59K(org.bouncycastle.openpgp.NUIvmoc nUIvmoc, byte[] bArr) throws org.bouncycastle.openpgp.XbU7b {
        try {
            Or.AAnYcst aAnYcstAXYSYCVY = this.zDWsfFRp.aXYSYCVY(nUIvmoc);
            try {
                if (nUIvmoc.eszJ2B0a() != 18) {
                    org.bouncycastle.crypto.MY3jR mY3jRELbhX59K = MY3jR.eLbhX59K(nUIvmoc.eszJ2B0a());
                    mY3jRELbhX59K.init(true, new TPlO3(aAnYcstAXYSYCVY, this.eLbhX59K));
                    return mY3jRELbhX59K.processBlock(bArr, 0, bArr.length);
                }
                AliKj1I aliKj1IELbhX59K = nUIvmoc.eLbhX59K();
                p754yr.Bv3FS bv3FS = (p754yr.Bv3FS) aliKj1IELbhX59K.zDWsfFRp();
                byte[] bArrEszJ2B0a = O5Z56VT6.eszJ2B0a(aliKj1IELbhX59K, new AAnYcst());
                if (!bv3FS.aXYSYCVY().mTWLV(p303jr.MY3jR.eLbhX59K)) {
                    XR9Xco xR9XcoAXYSYCVY = ((Or.AliKj1I) aAnYcstAXYSYCVY).aXYSYCVY();
                    ECKeyPairGenerator eCKeyPairGenerator = new ECKeyPairGenerator();
                    eCKeyPairGenerator.eszJ2B0a(new LksRT6(xR9XcoAXYSYCVY, this.eLbhX59K));
                    org.bouncycastle.crypto.AAnYcst aAnYcstGenerateKeyPair = eCKeyPairGenerator.generateKeyPair();
                    Br.RFQ3AA8 rfq3aa8 = new Br.RFQ3AA8();
                    rfq3aa8.init(aAnYcstGenerateKeyPair.eszJ2B0a());
                    return osx7Pl0E(bv3FS, bArr, wt.AAnYcst.aXYSYCVY(rfq3aa8.aXYSYCVY(), rfq3aa8.eszJ2B0a(aAnYcstAXYSYCVY)), bArrEszJ2B0a, ((Or.AliKj1I) aAnYcstGenerateKeyPair.aXYSYCVY()).eLbhX59K().q1ORKN(false));
                }
                org.bouncycastle.crypto.generators.XR9Xco xR9Xco = new org.bouncycastle.crypto.generators.XR9Xco();
                xR9Xco.eszJ2B0a(new ROakya(this.eLbhX59K));
                org.bouncycastle.crypto.AAnYcst aAnYcstGenerateKeyPair2 = xR9Xco.generateKeyPair();
                Br.JQAVH jqavh = new Br.JQAVH();
                jqavh.init(aAnYcstGenerateKeyPair2.eszJ2B0a());
                byte[] bArr2 = new byte[jqavh.aXYSYCVY()];
                jqavh.eszJ2B0a(aAnYcstAXYSYCVY, bArr2, 0);
                byte[] bArr3 = new byte[33];
                bArr3[0] = 64;
                ((BcXKTU) aAnYcstGenerateKeyPair2.aXYSYCVY()).aXYSYCVY(bArr3, 1);
                return osx7Pl0E(bv3FS, bArr, bArr2, bArrEszJ2B0a, bArr3);
            } catch (IOException e10) {
                e = e10;
            } catch (PGzD6265 e11) {
                e = e11;
                PGzD6265 pGzD6265 = e;
                throw new org.bouncycastle.openpgp.XbU7b("exception encrypting session info: " + pGzD6265.getMessage(), pGzD6265);
            }
        } catch (IOException e12) {
            e = e12;
        } catch (PGzD6265 e13) {
            e = e13;
        }
        IOException iOException = e;
        throw new org.bouncycastle.openpgp.XbU7b("exception encrypting session info: " + iOException.getMessage(), iOException);
    }

    public final byte[] osx7Pl0E(p754yr.Bv3FS bv3FS, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws org.bouncycastle.openpgp.XbU7b {
        VX4rr vX4rr = new VX4rr(new Bv3FS(new W7Cnq5().get(bv3FS.ivfTYNl()), bv3FS.osx7Pl0E()).aXYSYCVY(bArr2, bArr3));
        byte[] bArrEszJ2B0a = U080F.eszJ2B0a(bArr, this.aXYSYCVY);
        FsJiNjAN fsJiNjANIvfTYNl = MY3jR.ivfTYNl(bv3FS.osx7Pl0E());
        fsJiNjANIvfTYNl.init(true, new TPlO3(vX4rr, this.eLbhX59K));
        byte[] bArrEszJ2B0a2 = fsJiNjANIvfTYNl.eszJ2B0a(bArrEszJ2B0a, 0, bArrEszJ2B0a.length);
        byte[] encoded = new p754yr.XR9Xco(new BigInteger(1, bArr4)).getEncoded();
        byte[] bArr5 = new byte[encoded.length + 1 + bArrEszJ2B0a2.length];
        System.arraycopy(encoded, 0, bArr5, 0, encoded.length);
        bArr5[encoded.length] = (byte) bArrEszJ2B0a2.length;
        System.arraycopy(bArrEszJ2B0a2, 0, bArr5, encoded.length + 1, bArrEszJ2B0a2.length);
        return bArr5;
    }
}
