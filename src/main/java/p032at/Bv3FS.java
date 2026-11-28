package p032at;

import Ac.RFQ3AA8;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class Bv3FS implements XR9Xco {
    public static final Map eLbhX59K;
    public final String aXYSYCVY;
    public final int eszJ2B0a;

    static {
        HashMap map = new HashMap();
        map.put(aXYSYCVY("SHA-256", 32, 16, 67), new Bv3FS(16777217, "WOTSP_SHA2-256_W16"));
        map.put(aXYSYCVY("SHA-512", 64, 16, 131), new Bv3FS(33554434, "WOTSP_SHA2-512_W16"));
        map.put(aXYSYCVY("SHAKE128", 32, 16, 67), new Bv3FS(50331651, "WOTSP_SHAKE128_W16"));
        map.put(aXYSYCVY("SHAKE256", 64, 16, 131), new Bv3FS(67108868, "WOTSP_SHAKE256_W16"));
        eLbhX59K = Collections.unmodifiableMap(map);
    }

    public Bv3FS(int i10, String str) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = str;
    }

    public static String aXYSYCVY(String str, int i10, int i11, int i12) {
        if (str == null) {
            throw new NullPointerException("algorithmName == null");
        }
        return str + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i10 + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i11 + RFQ3AA8.GTM_CONSTANTS_SEPERATER + i12;
    }

    public static Bv3FS eLbhX59K(String str, int i10, int i11, int i12) {
        if (str != null) {
            return (Bv3FS) eLbhX59K.get(aXYSYCVY(str, i10, i11, i12));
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
