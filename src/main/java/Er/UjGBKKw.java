package Er;

/* JADX INFO: loaded from: classes5.dex */
public abstract class UjGBKKw {

    public static class AAnYcst implements org.bouncycastle.crypto.VVpVRy {
        public final int aXYSYCVY;
        public final String eLbhX59K;
        public final int eszJ2B0a;
        public final org.bouncycastle.crypto.SFMiYa zDWsfFRp;

        public AAnYcst(int i10, int i11, String str, org.bouncycastle.crypto.SFMiYa sFMiYa) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = str;
            this.zDWsfFRp = sFMiYa;
        }

        @Override // org.bouncycastle.crypto.VVpVRy
        public String getServiceName() {
            return this.eLbhX59K;
        }
    }

    public static class MY3jR implements org.bouncycastle.crypto.VVpVRy {
        public final String aXYSYCVY;
        public final org.bouncycastle.crypto.SFMiYa eLbhX59K;
        public final int eszJ2B0a;

        public MY3jR(int i10, String str, org.bouncycastle.crypto.SFMiYa sFMiYa) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = str;
            this.eLbhX59K = sFMiYa;
        }

        @Override // org.bouncycastle.crypto.VVpVRy
        public String getServiceName() {
            return this.aXYSYCVY;
        }
    }

    public static org.bouncycastle.crypto.VVpVRy aXYSYCVY(org.bouncycastle.crypto.LksRT6 lksRT6, org.bouncycastle.crypto.SFMiYa sFMiYa) {
        return new MY3jR(lksRT6.getDigestSize() * 4, lksRT6.getAlgorithmName(), sFMiYa);
    }

    public static org.bouncycastle.crypto.VVpVRy eszJ2B0a(org.bouncycastle.crypto.LksRT6 lksRT6, int i10, org.bouncycastle.crypto.SFMiYa sFMiYa) {
        return new AAnYcst(lksRT6.getDigestSize() * 4, i10, lksRT6.getAlgorithmName(), sFMiYa);
    }
}
