package Sr;

import Or.TPlO3;
import java.math.BigInteger;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.QLaNltKD;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements QLaNltKD {
    public final org.bouncycastle.crypto.NUIvmoc dUI84;
    public final LksRT6 oZ7qYn;
    public final AAnYcst rjljd6i = AXWzg4r.eszJ2B0a;
    public boolean zPJpxWz;

    public MY3jR(org.bouncycastle.crypto.NUIvmoc nUIvmoc, LksRT6 lksRT6) {
        this.dUI84 = nUIvmoc;
        this.oZ7qYn = lksRT6;
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public byte[] aXYSYCVY() {
        if (!this.zPJpxWz) {
            throw new IllegalStateException("DSADigestSigner not initialised for signature generation.");
        }
        byte[] bArr = new byte[this.oZ7qYn.getDigestSize()];
        this.oZ7qYn.doFinal(bArr, 0);
        BigInteger[] bigIntegerArrEszJ2B0a = this.dUI84.eszJ2B0a(bArr);
        try {
            return this.rjljd6i.aXYSYCVY(eLbhX59K(), bigIntegerArrEszJ2B0a[0], bigIntegerArrEszJ2B0a[1]);
        } catch (Exception unused) {
            throw new IllegalStateException("unable to encode signature");
        }
    }

    public BigInteger eLbhX59K() {
        org.bouncycastle.crypto.NUIvmoc nUIvmoc = this.dUI84;
        if (nUIvmoc instanceof org.bouncycastle.crypto.O5Z56VT6) {
            return ((org.bouncycastle.crypto.O5Z56VT6) nUIvmoc).getOrder();
        }
        return null;
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public boolean eszJ2B0a(byte[] bArr) {
        if (this.zPJpxWz) {
            throw new IllegalStateException("DSADigestSigner not initialised for verification");
        }
        byte[] bArr2 = new byte[this.oZ7qYn.getDigestSize()];
        this.oZ7qYn.doFinal(bArr2, 0);
        try {
            BigInteger[] bigIntegerArrEszJ2B0a = this.rjljd6i.eszJ2B0a(eLbhX59K(), bArr);
            return this.dUI84.aXYSYCVY(bArr2, bigIntegerArrEszJ2B0a[0], bigIntegerArrEszJ2B0a[1]);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        this.zPJpxWz = z10;
        Or.AAnYcst aAnYcst = jqavh instanceof TPlO3 ? (Or.AAnYcst) ((TPlO3) jqavh).eszJ2B0a() : (Or.AAnYcst) jqavh;
        if (z10 && !aAnYcst.eszJ2B0a()) {
            throw new IllegalArgumentException("Signing Requires Private Key.");
        }
        if (!z10 && aAnYcst.eszJ2B0a()) {
            throw new IllegalArgumentException("Verification Requires Public Key.");
        }
        zDWsfFRp();
        this.dUI84.init(z10, jqavh);
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void update(byte b10) {
        this.oZ7qYn.update(b10);
    }

    public void zDWsfFRp() {
        this.oZ7qYn.reset();
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void update(byte[] bArr, int i10, int i11) {
        this.oZ7qYn.update(bArr, i10, i11);
    }
}
