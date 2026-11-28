package q57uv07c;

import com.paytm.network.CellularNetworkHelper;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class UjGBKKw implements ZKBAd.LNd998w {
    public final int aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final int ivfTYNl;
    public final int osx7Pl0E;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public int eszJ2B0a = 250000;
        public int aXYSYCVY = 750000;
        public int eLbhX59K = 4;
        public int zDWsfFRp = 250000;
        public int ivfTYNl = 50000000;
        public int osx7Pl0E = 2;

        public UjGBKKw dUI84() {
            return new UjGBKKw(this);
        }
    }

    public UjGBKKw(MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR.eszJ2B0a;
        this.eLbhX59K = mY3jR.aXYSYCVY;
        this.zDWsfFRp = mY3jR.eLbhX59K;
        this.ivfTYNl = mY3jR.zDWsfFRp;
        this.osx7Pl0E = mY3jR.ivfTYNl;
        this.dUI84 = mY3jR.osx7Pl0E;
    }

    public static int aXYSYCVY(int i10, int i11, int i12) {
        return com.google.common.primitives.LNd998w.zDWsfFRp(((((long) i10) * ((long) i11)) * ((long) i12)) / 1000000);
    }

    public static int zDWsfFRp(int i10) {
        switch (i10) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return SDKConstants.TIMEOUT_40;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return CellularNetworkHelper.DEFAULT_TIMEOUT_MS;
            case 13:
            default:
                throw new IllegalArgumentException();
            case 14:
                return 3062500;
            case 15:
                return 8000;
            case 16:
                return 256000;
            case 17:
                return 336000;
        }
    }

    public int dUI84(int i10, int i11, int i12) {
        return t3jmd7k.YcaGN.mTWLV(i10 * this.zDWsfFRp, aXYSYCVY(this.aXYSYCVY, i11, i12), aXYSYCVY(this.eLbhX59K, i11, i12));
    }

    public int eLbhX59K(int i10, int i11, int i12, int i13, int i14) {
        if (i12 == 0) {
            return dUI84(i10, i14, i13);
        }
        if (i12 == 1) {
            return ivfTYNl(i11);
        }
        if (i12 == 2) {
            return osx7Pl0E(i11);
        }
        throw new IllegalArgumentException();
    }

    @Override // q57uv07c.ZKBAd.LNd998w
    public int eszJ2B0a(int i10, int i11, int i12, int i13, int i14, double d10) {
        return (((Math.max(i10, (int) (((double) eLbhX59K(i10, i11, i12, i13, i14)) * d10)) + i13) - 1) / i13) * i13;
    }

    public int ivfTYNl(int i10) {
        return com.google.common.primitives.LNd998w.zDWsfFRp((((long) this.osx7Pl0E) * ((long) zDWsfFRp(i10))) / 1000000);
    }

    public int osx7Pl0E(int i10) {
        int i11 = this.ivfTYNl;
        if (i10 == 5) {
            i11 *= this.dUI84;
        }
        return com.google.common.primitives.LNd998w.zDWsfFRp((((long) i11) * ((long) zDWsfFRp(i10))) / 1000000);
    }
}
