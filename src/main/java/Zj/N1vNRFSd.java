package Zj;

import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static StringBuilder aXYSYCVY = new StringBuilder();
    public static final int eLbhX59K = 8;

    public final String aXYSYCVY() {
        try {
            return aXYSYCVY.toString();
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return null;
        }
    }

    public final void eLbhX59K() {
        StringsKt.clear(aXYSYCVY);
    }

    public final void eszJ2B0a(String str) {
        try {
            StringBuilder sb2 = aXYSYCVY;
            sb2.append(str);
            sb2.append("\n");
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }
}
