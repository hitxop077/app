package Qs;

import Er.IMpOqqn;
import Er.ZKBAd;
import org.bouncycastle.crypto.LksRT6;
import p211gr.JmXmcSi;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {

    public static class MY3jR implements LksRT6 {
        public final int aXYSYCVY;
        public final LksRT6 eszJ2B0a;

        public MY3jR(LksRT6 lksRT6, int i10) {
            this.eszJ2B0a = lksRT6;
            this.aXYSYCVY = i10;
        }

        @Override // org.bouncycastle.crypto.LksRT6
        public int doFinal(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[this.eszJ2B0a.getDigestSize()];
            this.eszJ2B0a.doFinal(bArr2, 0);
            System.arraycopy(bArr2, 0, bArr, i10, this.aXYSYCVY);
            return this.aXYSYCVY;
        }

        @Override // org.bouncycastle.crypto.LksRT6
        public String getAlgorithmName() {
            return this.eszJ2B0a.getAlgorithmName() + "/" + (this.aXYSYCVY * 8);
        }

        @Override // org.bouncycastle.crypto.LksRT6
        public int getDigestSize() {
            return this.aXYSYCVY;
        }

        @Override // org.bouncycastle.crypto.LksRT6
        public void reset() {
            this.eszJ2B0a.reset();
        }

        @Override // org.bouncycastle.crypto.LksRT6
        public void update(byte b10) {
            this.eszJ2B0a.update(b10);
        }

        @Override // org.bouncycastle.crypto.LksRT6
        public void update(byte[] bArr, int i10, int i11) {
            this.eszJ2B0a.update(bArr, i10, i11);
        }
    }

    public static LksRT6 aXYSYCVY(JmXmcSi jmXmcSi, int i10) {
        LksRT6 lksRT6EszJ2B0a = eszJ2B0a(jmXmcSi);
        return (p427nr.AAnYcst.oyaOvpOs.mTWLV(jmXmcSi) || lksRT6EszJ2B0a.getDigestSize() != i10) ? new MY3jR(lksRT6EszJ2B0a, i10) : lksRT6EszJ2B0a;
    }

    public static LksRT6 eLbhX59K(N1vNRFSd n1vNRFSd) {
        return aXYSYCVY(n1vNRFSd.aXYSYCVY(), n1vNRFSd.zDWsfFRp());
    }

    public static LksRT6 eszJ2B0a(JmXmcSi jmXmcSi) {
        if (jmXmcSi.mTWLV(p427nr.AAnYcst.eLbhX59K)) {
            return new IMpOqqn();
        }
        if (jmXmcSi.mTWLV(p427nr.AAnYcst.oyaOvpOs)) {
            return new ZKBAd(256);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + jmXmcSi);
    }

    public static LksRT6 zDWsfFRp(SFMiYa sFMiYa) {
        return aXYSYCVY(sFMiYa.aXYSYCVY(), sFMiYa.zDWsfFRp());
    }
}
