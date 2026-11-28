package Sr;

import Or.GMtmhHQ;
import Or.TPlO3;
import Or.ZKBAd;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.crypto.QLaNltKD;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW implements QLaNltKD {
    public final AAnYcst dUI84 = new AAnYcst();
    public boolean oZ7qYn;
    public GMtmhHQ rjljd6i;
    public ZKBAd zPJpxWz;

    public static final class AAnYcst extends ByteArrayOutputStream {
        public AAnYcst() {
        }

        public synchronized byte[] eszJ2B0a(GMtmhHQ gMtmhHQ) {
            byte[] bArr;
            bArr = new byte[64];
            gMtmhHQ.eLbhX59K(0, null, ((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count, bArr, 0);
            reset();
            return bArr;
        }

        public synchronized boolean ivfTYNl(ZKBAd zKBAd, byte[] bArr) {
            if (64 != bArr.length) {
                reset();
                return false;
            }
            boolean zIvfTYNl = zKBAd.ivfTYNl(0, null, ((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count, bArr, 0);
            reset();
            return zIvfTYNl;
        }

        @Override // java.io.ByteArrayOutputStream
        public synchronized void reset() {
            wt.MY3jR.eTQUrp(((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count, (byte) 0);
            ((ByteArrayOutputStream) this).count = 0;
        }
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public byte[] aXYSYCVY() {
        GMtmhHQ gMtmhHQ;
        if (!this.oZ7qYn || (gMtmhHQ = this.rjljd6i) == null) {
            throw new IllegalStateException("Ed25519Signer not initialised for signature generation.");
        }
        return this.dUI84.eszJ2B0a(gMtmhHQ);
    }

    public void eLbhX59K() {
        this.dUI84.reset();
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public boolean eszJ2B0a(byte[] bArr) {
        ZKBAd zKBAd;
        if (this.oZ7qYn || (zKBAd = this.zPJpxWz) == null) {
            throw new IllegalStateException("Ed25519Signer not initialised for verification");
        }
        return this.dUI84.ivfTYNl(zKBAd, bArr);
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        this.oZ7qYn = z10;
        if (jqavh instanceof TPlO3) {
            jqavh = ((TPlO3) jqavh).eszJ2B0a();
        }
        ZKBAd zKBAd = null;
        if (z10) {
            this.rjljd6i = (GMtmhHQ) jqavh;
        } else {
            this.rjljd6i = null;
            zKBAd = (ZKBAd) jqavh;
        }
        this.zPJpxWz = zKBAd;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(JmXmcSi.eszJ2B0a("Ed25519", 128, jqavh, z10));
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
