package pswdyn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VVpVRy {
    public static final VVpVRy dUI84;
    public static final VVpVRy ivfTYNl;
    public static final wtq3v5k.GU39Hcg oZ7qYn;
    public static final VVpVRy osx7Pl0E;
    public static final boolean rjljd6i;
    public static final VVpVRy eszJ2B0a = new MY3jR();
    public static final VVpVRy aXYSYCVY = new AAnYcst();
    public static final VVpVRy eLbhX59K = new N1vNRFSd();
    public static final VVpVRy zDWsfFRp = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends VVpVRy {
        @Override // pswdyn.VVpVRy
        public float aXYSYCVY(int i10, int i11, int i12, int i13) {
            int iCeil = (int) Math.ceil(Math.max(i11 / i13, i10 / i12));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }

        @Override // pswdyn.VVpVRy
        public W7Cnq5 eszJ2B0a(int i10, int i11, int i12, int i13) {
            return W7Cnq5.MEMORY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends VVpVRy {
        @Override // pswdyn.VVpVRy
        public float aXYSYCVY(int i10, int i11, int i12, int i13) {
            return Math.max(i12 / i10, i13 / i11);
        }

        @Override // pswdyn.VVpVRy
        public W7Cnq5 eszJ2B0a(int i10, int i11, int i12, int i13) {
            return W7Cnq5.QUALITY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends VVpVRy {
        @Override // pswdyn.VVpVRy
        public float aXYSYCVY(int i10, int i11, int i12, int i13) {
            int iMin = Math.min(i11 / i13, i10 / i12);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }

        @Override // pswdyn.VVpVRy
        public W7Cnq5 eszJ2B0a(int i10, int i11, int i12, int i13) {
            return W7Cnq5.QUALITY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends VVpVRy {
        @Override // pswdyn.VVpVRy
        public float aXYSYCVY(int i10, int i11, int i12, int i13) {
            if (VVpVRy.rjljd6i) {
                return Math.min(i12 / i10, i13 / i11);
            }
            int iMax = Math.max(i11 / i13, i10 / i12);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }

        @Override // pswdyn.VVpVRy
        public W7Cnq5 eszJ2B0a(int i10, int i11, int i12, int i13) {
            return VVpVRy.rjljd6i ? W7Cnq5.QUALITY : W7Cnq5.MEMORY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends VVpVRy {
        @Override // pswdyn.VVpVRy
        public float aXYSYCVY(int i10, int i11, int i12, int i13) {
            return Math.min(1.0f, VVpVRy.eLbhX59K.aXYSYCVY(i10, i11, i12, i13));
        }

        @Override // pswdyn.VVpVRy
        public W7Cnq5 eszJ2B0a(int i10, int i11, int i12, int i13) {
            return aXYSYCVY(i10, i11, i12, i13) == 1.0f ? W7Cnq5.QUALITY : VVpVRy.eLbhX59K.eszJ2B0a(i10, i11, i12, i13);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum W7Cnq5 {
        MEMORY,
        QUALITY
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends VVpVRy {
        @Override // pswdyn.VVpVRy
        public float aXYSYCVY(int i10, int i11, int i12, int i13) {
            return 1.0f;
        }

        @Override // pswdyn.VVpVRy
        public W7Cnq5 eszJ2B0a(int i10, int i11, int i12, int i13) {
            return W7Cnq5.QUALITY;
        }
    }

    static {
        LNd998w lNd998w = new LNd998w();
        ivfTYNl = lNd998w;
        osx7Pl0E = new XbU7b();
        dUI84 = lNd998w;
        oZ7qYn = wtq3v5k.GU39Hcg.osx7Pl0E("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", lNd998w);
        rjljd6i = true;
    }

    public abstract float aXYSYCVY(int i10, int i11, int i12, int i13);

    public abstract W7Cnq5 eszJ2B0a(int i10, int i11, int i12, int i13);
}
