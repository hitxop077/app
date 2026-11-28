package Qr;

import Jr.W7Cnq5;
import java.security.SecureRandom;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.ZKBAd;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b {
    public final RFQ3AA8 aXYSYCVY;
    public byte[] eLbhX59K;
    public int zDWsfFRp = 256;
    public int ivfTYNl = 256;
    public final SecureRandom eszJ2B0a = null;

    public static class AAnYcst implements Qr.MY3jR {
        public final byte[] aXYSYCVY;
        public final byte[] eLbhX59K;
        public final LksRT6 eszJ2B0a;
        public final int zDWsfFRp;

        public AAnYcst(LksRT6 lksRT6, byte[] bArr, byte[] bArr2, int i10) {
            this.eszJ2B0a = lksRT6;
            this.aXYSYCVY = bArr;
            this.eLbhX59K = bArr2;
            this.zDWsfFRp = i10;
        }

        @Override // Qr.MY3jR
        public Rr.RFQ3AA8 eszJ2B0a(Qr.AAnYcst aAnYcst) {
            return new Rr.AAnYcst(this.eszJ2B0a, this.zDWsfFRp, aAnYcst, this.eLbhX59K, this.aXYSYCVY);
        }

        @Override // Qr.MY3jR
        public String getAlgorithm() {
            return "HASH-DRBG-" + XbU7b.zDWsfFRp(this.eszJ2B0a);
        }
    }

    public static class MY3jR implements Qr.MY3jR {
        public final byte[] aXYSYCVY;
        public final byte[] eLbhX59K;
        public final ZKBAd eszJ2B0a;
        public final int zDWsfFRp;

        public MY3jR(ZKBAd zKBAd, byte[] bArr, byte[] bArr2, int i10) {
            this.eszJ2B0a = zKBAd;
            this.aXYSYCVY = bArr;
            this.eLbhX59K = bArr2;
            this.zDWsfFRp = i10;
        }

        @Override // Qr.MY3jR
        public Rr.RFQ3AA8 eszJ2B0a(Qr.AAnYcst aAnYcst) {
            return new Rr.MY3jR(this.eszJ2B0a, this.zDWsfFRp, aAnYcst, this.eLbhX59K, this.aXYSYCVY);
        }

        @Override // Qr.MY3jR
        public String getAlgorithm() {
            StringBuilder sb2;
            String algorithmName;
            if (this.eszJ2B0a instanceof W7Cnq5) {
                sb2 = new StringBuilder();
                sb2.append("HMAC-DRBG-");
                algorithmName = XbU7b.zDWsfFRp(((W7Cnq5) this.eszJ2B0a).aXYSYCVY());
            } else {
                sb2 = new StringBuilder();
                sb2.append("HMAC-DRBG-");
                algorithmName = this.eszJ2B0a.getAlgorithmName();
            }
            sb2.append(algorithmName);
            return sb2.toString();
        }
    }

    public XbU7b(RFQ3AA8 rfq3aa8) {
        this.aXYSYCVY = rfq3aa8;
    }

    public static String zDWsfFRp(LksRT6 lksRT6) {
        String algorithmName = lksRT6.getAlgorithmName();
        int iIndexOf = algorithmName.indexOf(45);
        if (iIndexOf <= 0 || algorithmName.startsWith("SHA3")) {
            return algorithmName;
        }
        return algorithmName.substring(0, iIndexOf) + algorithmName.substring(iIndexOf + 1);
    }

    public N1vNRFSd aXYSYCVY(ZKBAd zKBAd, byte[] bArr, boolean z10) {
        return new N1vNRFSd(this.eszJ2B0a, this.aXYSYCVY.get(this.ivfTYNl), new MY3jR(zKBAd, bArr, this.eLbhX59K, this.zDWsfFRp), z10);
    }

    public N1vNRFSd eLbhX59K(LksRT6 lksRT6, byte[] bArr, boolean z10) {
        return new N1vNRFSd(this.eszJ2B0a, this.aXYSYCVY.get(this.ivfTYNl), new AAnYcst(lksRT6, bArr, this.eLbhX59K, this.zDWsfFRp), z10);
    }

    public XbU7b ivfTYNl(byte[] bArr) {
        this.eLbhX59K = wt.MY3jR.oZ7qYn(bArr);
        return this;
    }
}
