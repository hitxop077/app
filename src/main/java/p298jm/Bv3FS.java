package p298jm;

import android.content.Context;
import java.util.HashMap;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public interface Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ void eszJ2B0a(Bv3FS bv3FS, String str, String str2, String str3, String str4, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendPostOrderEvent");
            }
            if ((i10 & 1) != 0) {
                str = null;
            }
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            if ((i10 & 4) != 0) {
                str3 = null;
            }
            if ((i10 & 8) != 0) {
                str4 = null;
            }
            bv3FS.qCP0O(str, str2, str3, str4);
        }
    }

    String fJF5ikJ(String str, String str2);

    String getScreenName();

    void mK94T(String str);

    void myMyVU(CJROrderSummary cJROrderSummary);

    void qCP0O(String str, String str2, String str3, String str4);

    void sVizei(String str, HashMap map);

    void sendOpenScreenEvent(Context context, String str);

    void sgCXktTD(String str);

    String yiLiUsMh(String str, String str2);
}
