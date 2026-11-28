package q57uv07c;

import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class QLaNltKD {
    public static final String[] eszJ2B0a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
    public static final int[] aXYSYCVY = {44100, 48000, 32000};
    public static final int[] eLbhX59K = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] zDWsfFRp = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};
    public static final int[] ivfTYNl = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] osx7Pl0E = {32000, SDKConstants.TIMEOUT_40, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] dUI84 = {8000, 16000, 24000, 32000, SDKConstants.TIMEOUT_40, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public String aXYSYCVY;
        public int dUI84;
        public int eLbhX59K;
        public int eszJ2B0a;
        public int ivfTYNl;
        public int osx7Pl0E;
        public int zDWsfFRp;

        public boolean eszJ2B0a(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            if (!QLaNltKD.q1ORKN(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.eszJ2B0a = i11;
            this.aXYSYCVY = QLaNltKD.eszJ2B0a[3 - i12];
            int i15 = QLaNltKD.aXYSYCVY[i14];
            this.zDWsfFRp = i15;
            if (i11 == 2) {
                this.zDWsfFRp = i15 / 2;
            } else if (i11 == 0) {
                this.zDWsfFRp = i15 / 4;
            }
            int i16 = (i10 >>> 9) & 1;
            this.dUI84 = QLaNltKD.qLLw0g(i11, i12);
            if (i12 == 3) {
                int i17 = i11 == 3 ? QLaNltKD.eLbhX59K[i13 - 1] : QLaNltKD.zDWsfFRp[i13 - 1];
                this.osx7Pl0E = i17;
                this.eLbhX59K = (((i17 * 12) / this.zDWsfFRp) + i16) * 4;
            } else {
                if (i11 == 3) {
                    int i18 = i12 == 2 ? QLaNltKD.ivfTYNl[i13 - 1] : QLaNltKD.osx7Pl0E[i13 - 1];
                    this.osx7Pl0E = i18;
                    this.eLbhX59K = ((i18 * 144) / this.zDWsfFRp) + i16;
                } else {
                    int i19 = QLaNltKD.dUI84[i13 - 1];
                    this.osx7Pl0E = i19;
                    this.eLbhX59K = (((i12 == 1 ? 72 : 144) * i19) / this.zDWsfFRp) + i16;
                }
            }
            this.ivfTYNl = ((i10 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    public static boolean q1ORKN(int i10) {
        return (i10 & (-2097152)) == -2097152;
    }

    public static int qLLw0g(int i10, int i11) {
        if (i11 == 1) {
            return i10 == 3 ? 1152 : 576;
        }
        if (i11 == 2) {
            return 1152;
        }
        if (i11 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    public static int uTIfLNK0(int i10) {
        int i11;
        int i12;
        if (!q1ORKN(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = (i10 >>> 12) & 15;
        int i14 = (i10 >>> 10) & 3;
        if (i13 == 0 || i13 == 15 || i14 == 3) {
            return -1;
        }
        return qLLw0g(i11, i12);
    }

    public static int zPJpxWz(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (!q1ORKN(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i16 = aXYSYCVY[i14];
        if (i11 == 2) {
            i16 /= 2;
        } else if (i11 == 0) {
            i16 /= 4;
        }
        int i17 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            return ((((i11 == 3 ? eLbhX59K[i13 - 1] : zDWsfFRp[i13 - 1]) * 12) / i16) + i17) * 4;
        }
        if (i11 == 3) {
            i15 = i12 == 2 ? ivfTYNl[i13 - 1] : osx7Pl0E[i13 - 1];
        } else {
            i15 = dUI84[i13 - 1];
        }
        if (i11 == 3) {
            return ((i15 * 144) / i16) + i17;
        }
        return (((i12 == 1 ? 72 : 144) * i15) / i16) + i17;
    }
}
