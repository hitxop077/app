package p032at;

import Ac.RFQ3AA8;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class N1vNRFSd implements XR9Xco {
    public static final Map eLbhX59K;
    public final String aXYSYCVY;
    public final int eszJ2B0a;

    static {
        HashMap map = new HashMap();
        map.put(aXYSYCVY("SHA-256", 32, 16, 67, 10), new N1vNRFSd(1, "XMSS_SHA2_10_256"));
        map.put(aXYSYCVY("SHA-256", 32, 16, 67, 16), new N1vNRFSd(2, "XMSS_SHA2_16_256"));
        map.put(aXYSYCVY("SHA-256", 32, 16, 67, 20), new N1vNRFSd(3, "XMSS_SHA2_20_256"));
        map.put(aXYSYCVY("SHA-512", 64, 16, 131, 10), new N1vNRFSd(4, "XMSS_SHA2_10_512"));
        map.put(aXYSYCVY("SHA-512", 64, 16, 131, 16), new N1vNRFSd(5, "XMSS_SHA2_16_512"));
        map.put(aXYSYCVY("SHA-512", 64, 16, 131, 20), new N1vNRFSd(6, "XMSS_SHA2_20_512"));
        map.put(aXYSYCVY("SHAKE128", 32, 16, 67, 10), new N1vNRFSd(7, "XMSS_SHAKE_10_256"));
        map.put(aXYSYCVY("SHAKE128", 32, 16, 67, 16), new N1vNRFSd(8, "XMSS_SHAKE_16_256"));
        map.put(aXYSYCVY("SHAKE128", 32, 16, 67, 20), new N1vNRFSd(9, "XMSS_SHAKE_20_256"));
        map.put(aXYSYCVY("SHAKE256", 64, 16, 131, 10), new N1vNRFSd(10, "XMSS_SHAKE_10_512"));
        map.put(aXYSYCVY("SHAKE256", 64, 16, 131, 16), new N1vNRFSd(11, "XMSS_SHAKE_16_512"));
        map.put(aXYSYCVY("SHAKE256", 64, 16, 131, 20), new N1vNRFSd(12, "XMSS_SHAKE_20_512"));
        eLbhX59K = Collections.unmodifiableMap(map);
    }

    public N1vNRFSd(int i10, String str) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = str;
    }

    public static String aXYSYCVY(String str, int i10, int i11, int i12, int i13) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i10 + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i11 + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i12 + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i13;
    }

    public static N1vNRFSd eLbhX59K(String str, int i10, int i11, int i12, int i13) {
        if (str != null) {
            return (N1vNRFSd) eLbhX59K.get(aXYSYCVY(str, i10, i11, i12, i13));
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
