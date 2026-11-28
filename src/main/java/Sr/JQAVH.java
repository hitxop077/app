package Sr;

import Or.AfGFIA;
import Or.Qq2TyU2J;
import Or.TPlO3;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.crypto.QLaNltKD;

/* JADX INFO: loaded from: classes5.dex */
public class JQAVH implements QLaNltKD {
    public final AAnYcst dUI84 = new AAnYcst();
    public final byte[] oZ7qYn;
    public AfGFIA qLLw0g;
    public boolean rjljd6i;
    public Qq2TyU2J zPJpxWz;

    public static final class AAnYcst extends ByteArrayOutputStream {
        public AAnYcst() {
        }

        public synchronized byte[] eszJ2B0a(Qq2TyU2J qq2TyU2J, byte[] bArr) {
            byte[] bArr2;
            bArr2 = new byte[114];
            qq2TyU2J.eLbhX59K(0, bArr, ((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count, bArr2, 0);
            reset();
            return bArr2;
        }

        public synchronized boolean ivfTYNl(AfGFIA afGFIA, byte[] bArr, byte[] bArr2) {
            if (114 != bArr2.length) {
                reset();
                return false;
            }
            boolean zIvfTYNl = afGFIA.ivfTYNl(0, bArr, ((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count, bArr2, 0);
            reset();
            return zIvfTYNl;
        }

        @Override // java.io.ByteArrayOutputStream
        public synchronized void reset() {
            wt.MY3jR.eTQUrp(((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count, (byte) 0);
            ((ByteArrayOutputStream) this).count = 0;
        }
    }

    public JQAVH(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'context' cannot be null");
        }
        this.oZ7qYn = wt.MY3jR.oZ7qYn(bArr);
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public byte[] aXYSYCVY() {
        Qq2TyU2J qq2TyU2J;
        if (!this.rjljd6i || (qq2TyU2J = this.zPJpxWz) == null) {
            throw new IllegalStateException("Ed448Signer not initialised for signature generation.");
        }
        return this.dUI84.eszJ2B0a(qq2TyU2J, this.oZ7qYn);
    }

    public void eLbhX59K() {
        this.dUI84.reset();
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public boolean eszJ2B0a(byte[] bArr) {
        AfGFIA afGFIA;
        if (this.rjljd6i || (afGFIA = this.qLLw0g) == null) {
            throw new IllegalStateException("Ed448Signer not initialised for verification");
        }
        return this.dUI84.ivfTYNl(afGFIA, this.oZ7qYn, bArr);
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        this.rjljd6i = z10;
        if (jqavh instanceof TPlO3) {
            jqavh = ((TPlO3) jqavh).eszJ2B0a();
        }
        AfGFIA afGFIA = null;
        if (z10) {
            this.zPJpxWz = (Qq2TyU2J) jqavh;
        } else {
            this.zPJpxWz = null;
            afGFIA = (AfGFIA) jqavh;
        }
        this.qLLw0g = afGFIA;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(JmXmcSi.eszJ2B0a("Ed448", 224, jqavh, z10));
        eLbhX59K();
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void update(byte b10) throws IOException {
        this.dUI84.write(b10);
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void update(byte[] bArr, int i10, int i11) throws IOException {
        this.dUI84.write(bArr, i10, i11);
    }
}
