package Fs;

import Kr.PGzD6265;
import Or.Db8eU7XV;
import Or.VX4rr;
import java.io.InputStream;
import java.math.BigInteger;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import p211gr.JmXmcSi;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Lx1jI {

    public static class MY3jR implements Es.GU39Hcg {
        public final /* synthetic */ org.bouncycastle.crypto.W7Cnq5 eszJ2B0a;

        public MY3jR(org.bouncycastle.crypto.W7Cnq5 w7Cnq5) {
            this.eszJ2B0a = w7Cnq5;
        }

        @Override // Es.GU39Hcg
        public Es.Bv3FS aXYSYCVY() {
            return new VVpVRy();
        }

        @Override // Es.GU39Hcg
        public InputStream eLbhX59K(InputStream inputStream) {
            return new Ir.AAnYcst(inputStream, this.eszJ2B0a);
        }

        @Override // Es.GU39Hcg
        public int eszJ2B0a() {
            return this.eszJ2B0a.aXYSYCVY();
        }
    }

    public static org.bouncycastle.crypto.W7Cnq5 aXYSYCVY(boolean z10, org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, boolean z11, byte[] bArr) {
        org.bouncycastle.crypto.W7Cnq5 w7Cnq5 = z11 ? new org.bouncycastle.crypto.W7Cnq5(new Kr.W7Cnq5(n1vNRFSd, n1vNRFSd.eszJ2B0a() * 8)) : new org.bouncycastle.crypto.W7Cnq5(new PGzD6265(n1vNRFSd));
        VX4rr vX4rr = new VX4rr(bArr);
        if (z11) {
            w7Cnq5.osx7Pl0E(z10, new Db8eU7XV(vX4rr, new byte[n1vNRFSd.eszJ2B0a()]));
            return w7Cnq5;
        }
        w7Cnq5.osx7Pl0E(z10, vX4rr);
        return w7Cnq5;
    }

    public static org.bouncycastle.crypto.W7Cnq5 eLbhX59K(boolean z10, org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, byte[] bArr, byte[] bArr2) {
        org.bouncycastle.crypto.W7Cnq5 w7Cnq5 = new org.bouncycastle.crypto.W7Cnq5(new Kr.W7Cnq5(n1vNRFSd, n1vNRFSd.eszJ2B0a() * 8));
        w7Cnq5.osx7Pl0E(z10, new Db8eU7XV(new VX4rr(bArr), bArr2));
        return w7Cnq5;
    }

    public static Es.GU39Hcg eszJ2B0a(boolean z10, org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, byte[] bArr) {
        return new MY3jR(aXYSYCVY(false, n1vNRFSd, z10, bArr));
    }

    public static p725xr.GU39Hcg ivfTYNl(JmXmcSi jmXmcSi) {
        p725xr.GU39Hcg byOID = CustomNamedCurves.getByOID(jmXmcSi);
        return byOID == null ? p725xr.RFQ3AA8.zDWsfFRp(jmXmcSi) : byOID;
    }

    public static p638us.HicDZW zDWsfFRp(BigInteger bigInteger, p638us.N1vNRFSd n1vNRFSd) {
        return n1vNRFSd.qLLw0g(wt.AAnYcst.eLbhX59K(bigInteger));
    }
}
