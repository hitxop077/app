package Sr;

import Gr.O0DWnU;
import Or.TPlO3;
import java.io.IOException;
import java.util.Hashtable;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.QLaNltKD;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.ROakya;
import p696wr.AL02fFI;

/* JADX INFO: loaded from: classes5.dex */
public class Gyx10a implements QLaNltKD {
    public static final Hashtable qLLw0g;
    public final org.bouncycastle.crypto.MY3jR dUI84;
    public final p696wr.AAnYcst oZ7qYn;
    public final LksRT6 rjljd6i;
    public boolean zPJpxWz;

    static {
        Hashtable hashtable = new Hashtable();
        qLLw0g = hashtable;
        hashtable.put("RIPEMD128", p546rr.AAnYcst.eLbhX59K);
        hashtable.put("RIPEMD160", p546rr.AAnYcst.aXYSYCVY);
        hashtable.put("RIPEMD256", p546rr.AAnYcst.zDWsfFRp);
        hashtable.put("SHA-1", AL02fFI.yFlnvGrD);
        hashtable.put("SHA-224", p427nr.AAnYcst.osx7Pl0E);
        hashtable.put("SHA-256", p427nr.AAnYcst.eLbhX59K);
        hashtable.put("SHA-384", p427nr.AAnYcst.zDWsfFRp);
        hashtable.put("SHA-512", p427nr.AAnYcst.ivfTYNl);
        hashtable.put("SHA-512/224", p427nr.AAnYcst.dUI84);
        hashtable.put("SHA-512/256", p427nr.AAnYcst.oZ7qYn);
        hashtable.put("SHA3-224", p427nr.AAnYcst.rjljd6i);
        hashtable.put("SHA3-256", p427nr.AAnYcst.zPJpxWz);
        hashtable.put("SHA3-384", p427nr.AAnYcst.qLLw0g);
        hashtable.put("SHA3-512", p427nr.AAnYcst.q1ORKN);
        hashtable.put("MD2", p486pr.SFMiYa.qCP0O);
        hashtable.put("MD4", p486pr.SFMiYa.e13FQ6);
        hashtable.put("MD5", p486pr.SFMiYa.ajI4U);
    }

    public Gyx10a(LksRT6 lksRT6) {
        this(lksRT6, (p211gr.JmXmcSi) qLLw0g.get(lksRT6.getAlgorithmName()));
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public byte[] aXYSYCVY() throws org.bouncycastle.crypto.Lx1jI {
        if (!this.zPJpxWz) {
            throw new IllegalStateException("RSADigestSigner not initialised for signature generation.");
        }
        byte[] bArr = new byte[this.rjljd6i.getDigestSize()];
        this.rjljd6i.doFinal(bArr, 0);
        try {
            byte[] bArrELbhX59K = eLbhX59K(bArr);
            return this.dUI84.processBlock(bArrELbhX59K, 0, bArrELbhX59K.length);
        } catch (IOException e10) {
            throw new org.bouncycastle.crypto.Lx1jI("unable to encode signature: " + e10.getMessage(), e10);
        }
    }

    public final byte[] eLbhX59K(byte[] bArr) throws IOException {
        p696wr.AAnYcst aAnYcst = this.oZ7qYn;
        if (aAnYcst != null) {
            return new p696wr.NUIvmoc(aAnYcst, bArr).eLbhX59K(ASN1Encoding.DER);
        }
        try {
            p696wr.NUIvmoc.dUI84(bArr);
            return bArr;
        } catch (IllegalArgumentException e10) {
            throw new IOException("malformed DigestInfo for NONEwithRSA hash: " + e10.getMessage());
        }
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public boolean eszJ2B0a(byte[] bArr) {
        if (this.zPJpxWz) {
            throw new IllegalStateException("RSADigestSigner not initialised for verification");
        }
        int digestSize = this.rjljd6i.getDigestSize();
        byte[] bArr2 = new byte[digestSize];
        this.rjljd6i.doFinal(bArr2, 0);
        try {
            byte[] bArrProcessBlock = this.dUI84.processBlock(bArr, 0, bArr.length);
            byte[] bArrELbhX59K = eLbhX59K(bArr2);
            if (bArrProcessBlock.length == bArrELbhX59K.length) {
                return wt.MY3jR.n84TFkA9(bArrProcessBlock, bArrELbhX59K);
            }
            if (bArrProcessBlock.length != bArrELbhX59K.length - 2) {
                wt.MY3jR.n84TFkA9(bArrELbhX59K, bArrELbhX59K);
                return false;
            }
            int length = (bArrProcessBlock.length - digestSize) - 2;
            int length2 = (bArrELbhX59K.length - digestSize) - 2;
            bArrELbhX59K[1] = (byte) (bArrELbhX59K[1] - 2);
            bArrELbhX59K[3] = (byte) (bArrELbhX59K[3] - 2);
            int i10 = 0;
            for (int i11 = 0; i11 < digestSize; i11++) {
                i10 |= bArrProcessBlock[length + i11] ^ bArrELbhX59K[length2 + i11];
            }
            for (int i12 = 0; i12 < length; i12++) {
                i10 |= bArrProcessBlock[i12] ^ bArrELbhX59K[i12];
            }
            return i10 == 0;
        } catch (Exception unused) {
        }
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        this.zPJpxWz = z10;
        Or.AAnYcst aAnYcst = jqavh instanceof TPlO3 ? (Or.AAnYcst) ((TPlO3) jqavh).eszJ2B0a() : (Or.AAnYcst) jqavh;
        if (z10 && !aAnYcst.eszJ2B0a()) {
            throw new IllegalArgumentException("signing requires private key");
        }
        if (!z10 && aAnYcst.eszJ2B0a()) {
            throw new IllegalArgumentException("verification requires public key");
        }
        zDWsfFRp();
        this.dUI84.init(z10, jqavh);
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void update(byte b10) {
        this.rjljd6i.update(b10);
    }

    public void zDWsfFRp() {
        this.rjljd6i.reset();
    }

    public Gyx10a(LksRT6 lksRT6, p211gr.JmXmcSi jmXmcSi) {
        this.dUI84 = new Fr.RFQ3AA8(new O0DWnU());
        this.rjljd6i = lksRT6;
        this.oZ7qYn = jmXmcSi != null ? new p696wr.AAnYcst(jmXmcSi, ROakya.vo5p9AUA) : null;
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void update(byte[] bArr, int i10, int i11) {
        this.rjljd6i.update(bArr, i10, i11);
    }
}
