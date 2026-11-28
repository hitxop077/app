package q57uv07c;

import com.google.android.exoplayer2.IGWlX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static final int[] eszJ2B0a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] aXYSYCVY = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final int aXYSYCVY;
        public final String eLbhX59K;
        public final int eszJ2B0a;

        public AAnYcst(int i10, int i11, String str) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = str;
        }
    }

    public static int aXYSYCVY(t3jmd7k.GMtmhHQ gMtmhHQ) {
        int iOZ7qYn = gMtmhHQ.oZ7qYn(5);
        return iOZ7qYn == 31 ? gMtmhHQ.oZ7qYn(6) + 32 : iOZ7qYn;
    }

    public static int eLbhX59K(t3jmd7k.GMtmhHQ gMtmhHQ) throws IGWlX {
        int iOZ7qYn = gMtmhHQ.oZ7qYn(4);
        if (iOZ7qYn == 15) {
            return gMtmhHQ.oZ7qYn(24);
        }
        if (iOZ7qYn < 13) {
            return eszJ2B0a[iOZ7qYn];
        }
        throw IGWlX.createForMalformedContainer(null, null);
    }

    public static byte[] eszJ2B0a(int i10, int i11, int i12) {
        return new byte[]{(byte) (((i10 << 3) & 248) | ((i11 >> 1) & 7)), (byte) (((i11 << 7) & 128) | ((i12 << 3) & 120))};
    }

    public static AAnYcst ivfTYNl(byte[] bArr) {
        return zDWsfFRp(new t3jmd7k.GMtmhHQ(bArr), false);
    }

    public static void osx7Pl0E(t3jmd7k.GMtmhHQ gMtmhHQ, int i10, int i11) {
        if (gMtmhHQ.dUI84()) {
            t3jmd7k.O5Z56VT6.rjljd6i("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (gMtmhHQ.dUI84()) {
            gMtmhHQ.jAM6dcNA(14);
        }
        boolean zDUI84 = gMtmhHQ.dUI84();
        if (i11 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i10 == 6 || i10 == 20) {
            gMtmhHQ.jAM6dcNA(3);
        }
        if (zDUI84) {
            if (i10 == 22) {
                gMtmhHQ.jAM6dcNA(16);
            }
            if (i10 == 17 || i10 == 19 || i10 == 20 || i10 == 23) {
                gMtmhHQ.jAM6dcNA(3);
            }
            gMtmhHQ.jAM6dcNA(1);
        }
    }

    public static AAnYcst zDWsfFRp(t3jmd7k.GMtmhHQ gMtmhHQ, boolean z10) throws IGWlX {
        int iAXYSYCVY = aXYSYCVY(gMtmhHQ);
        int iELbhX59K = eLbhX59K(gMtmhHQ);
        int iOZ7qYn = gMtmhHQ.oZ7qYn(4);
        StringBuilder sb2 = new StringBuilder(19);
        sb2.append("mp4a.40.");
        sb2.append(iAXYSYCVY);
        String string = sb2.toString();
        if (iAXYSYCVY == 5 || iAXYSYCVY == 29) {
            iELbhX59K = eLbhX59K(gMtmhHQ);
            iAXYSYCVY = aXYSYCVY(gMtmhHQ);
            if (iAXYSYCVY == 22) {
                iOZ7qYn = gMtmhHQ.oZ7qYn(4);
            }
        }
        if (z10) {
            if (iAXYSYCVY != 1 && iAXYSYCVY != 2 && iAXYSYCVY != 3 && iAXYSYCVY != 4 && iAXYSYCVY != 6 && iAXYSYCVY != 7 && iAXYSYCVY != 17) {
                switch (iAXYSYCVY) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb3 = new StringBuilder(42);
                        sb3.append("Unsupported audio object type: ");
                        sb3.append(iAXYSYCVY);
                        throw IGWlX.createForUnsupportedContainerFeature(sb3.toString());
                }
            }
            osx7Pl0E(gMtmhHQ, iAXYSYCVY, iOZ7qYn);
            switch (iAXYSYCVY) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iOZ7qYn2 = gMtmhHQ.oZ7qYn(2);
                    if (iOZ7qYn2 == 2 || iOZ7qYn2 == 3) {
                        StringBuilder sb4 = new StringBuilder(33);
                        sb4.append("Unsupported epConfig: ");
                        sb4.append(iOZ7qYn2);
                        throw IGWlX.createForUnsupportedContainerFeature(sb4.toString());
                    }
                    break;
            }
        }
        int i10 = aXYSYCVY[iOZ7qYn];
        if (i10 != -1) {
            return new AAnYcst(iELbhX59K, i10, string);
        }
        throw IGWlX.createForMalformedContainer(null, null);
    }
}
