package p032at;

import Ac.RFQ3AA8;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class LNd998w implements XR9Xco {
    public static final Map eLbhX59K;
    public final String aXYSYCVY;
    public final int eszJ2B0a;

    static {
        HashMap map = new HashMap();
        map.put(aXYSYCVY("SHA-256", 32, 16, 67, 20, 2), new LNd998w(1, "XMSSMT_SHA2_20/2_256"));
        map.put(aXYSYCVY("SHA-256", 32, 16, 67, 20, 4), new LNd998w(2, "XMSSMT_SHA2_20/4_256"));
        map.put(aXYSYCVY("SHA-256", 32, 16, 67, 40, 2), new LNd998w(3, "XMSSMT_SHA2_40/2_256"));
        map.put(aXYSYCVY("SHA-256", 32, 16, 67, 40, 4), new LNd998w(4, "XMSSMT_SHA2_40/4_256"));
        map.put(aXYSYCVY("SHA-256", 32, 16, 67, 40, 8), new LNd998w(5, "XMSSMT_SHA2_40/8_256"));
        map.put(aXYSYCVY("SHA-256", 32, 16, 67, 60, 3), new LNd998w(6, "XMSSMT_SHA2_60/3_256"));
        map.put(aXYSYCVY("SHA-256", 32, 16, 67, 60, 6), new LNd998w(7, "XMSSMT_SHA2_60/6_256"));
        map.put(aXYSYCVY("SHA-256", 32, 16, 67, 60, 12), new LNd998w(8, "XMSSMT_SHA2_60/12_256"));
        map.put(aXYSYCVY("SHA-512", 64, 16, 131, 20, 2), new LNd998w(9, "XMSSMT_SHA2_20/2_512"));
        map.put(aXYSYCVY("SHA-512", 64, 16, 131, 20, 4), new LNd998w(10, "XMSSMT_SHA2_20/4_512"));
        map.put(aXYSYCVY("SHA-512", 64, 16, 131, 40, 2), new LNd998w(11, "XMSSMT_SHA2_40/2_512"));
        map.put(aXYSYCVY("SHA-512", 64, 16, 131, 40, 4), new LNd998w(12, "XMSSMT_SHA2_40/4_512"));
        map.put(aXYSYCVY("SHA-512", 64, 16, 131, 40, 8), new LNd998w(13, "XMSSMT_SHA2_40/8_512"));
        map.put(aXYSYCVY("SHA-512", 64, 16, 131, 60, 3), new LNd998w(14, "XMSSMT_SHA2_60/3_512"));
        map.put(aXYSYCVY("SHA-512", 64, 16, 131, 60, 6), new LNd998w(15, "XMSSMT_SHA2_60/6_512"));
        map.put(aXYSYCVY("SHA-512", 64, 16, 131, 60, 12), new LNd998w(16, "XMSSMT_SHA2_60/12_512"));
        map.put(aXYSYCVY("SHAKE128", 32, 16, 67, 20, 2), new LNd998w(17, "XMSSMT_SHAKE_20/2_256"));
        map.put(aXYSYCVY("SHAKE128", 32, 16, 67, 20, 4), new LNd998w(18, "XMSSMT_SHAKE_20/4_256"));
        map.put(aXYSYCVY("SHAKE128", 32, 16, 67, 40, 2), new LNd998w(19, "XMSSMT_SHAKE_40/2_256"));
        map.put(aXYSYCVY("SHAKE128", 32, 16, 67, 40, 4), new LNd998w(20, "XMSSMT_SHAKE_40/4_256"));
        map.put(aXYSYCVY("SHAKE128", 32, 16, 67, 40, 8), new LNd998w(21, "XMSSMT_SHAKE_40/8_256"));
        map.put(aXYSYCVY("SHAKE128", 32, 16, 67, 60, 3), new LNd998w(22, "XMSSMT_SHAKE_60/3_256"));
        map.put(aXYSYCVY("SHAKE128", 32, 16, 67, 60, 6), new LNd998w(23, "XMSSMT_SHAKE_60/6_256"));
        map.put(aXYSYCVY("SHAKE128", 32, 16, 67, 60, 12), new LNd998w(24, "XMSSMT_SHAKE_60/12_256"));
        map.put(aXYSYCVY("SHAKE256", 64, 16, 131, 20, 2), new LNd998w(25, "XMSSMT_SHAKE_20/2_512"));
        map.put(aXYSYCVY("SHAKE256", 64, 16, 131, 20, 4), new LNd998w(26, "XMSSMT_SHAKE_20/4_512"));
        map.put(aXYSYCVY("SHAKE256", 64, 16, 131, 40, 2), new LNd998w(27, "XMSSMT_SHAKE_40/2_512"));
        map.put(aXYSYCVY("SHAKE256", 64, 16, 131, 40, 4), new LNd998w(28, "XMSSMT_SHAKE_40/4_512"));
        map.put(aXYSYCVY("SHAKE256", 64, 16, 131, 40, 8), new LNd998w(29, "XMSSMT_SHAKE_40/8_512"));
        map.put(aXYSYCVY("SHAKE256", 64, 16, 131, 60, 3), new LNd998w(30, "XMSSMT_SHAKE_60/3_512"));
        map.put(aXYSYCVY("SHAKE256", 64, 16, 131, 60, 6), new LNd998w(31, "XMSSMT_SHAKE_60/6_512"));
        map.put(aXYSYCVY("SHAKE256", 64, 16, 131, 60, 12), new LNd998w(32, "XMSSMT_SHAKE_60/12_512"));
        eLbhX59K = Collections.unmodifiableMap(map);
    }

    public LNd998w(int i10, String str) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = str;
    }

    public static String aXYSYCVY(String str, int i10, int i11, int i12, int i13, int i14) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i10 + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i11 + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i12 + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i13 + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i14;
    }

    public static LNd998w eLbhX59K(String str, int i10, int i11, int i12, int i13, int i14) {
        if (str != null) {
            return (LNd998w) eLbhX59K.get(aXYSYCVY(str, i10, i11, i12, i13, i14));
        }
        throw new NullPointerException("algorithmName == null");
    }

    @Override // p032at.XR9Xco
    public int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return this.aXYSYCVY;
    }
}
