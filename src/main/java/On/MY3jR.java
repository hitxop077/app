package On;

import Ac.HicDZW;
import android.content.Context;
import net.one97.paytm.trustlist.TMDbManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static void eszJ2B0a(Context context) {
        try {
            TMDbManager.eszJ2B0a().aXYSYCVY().delete("deductionSmsTable", null, null);
        } catch (Exception e10) {
            e10.toString();
            HicDZW.zDWsfFRp(e10);
        }
    }
}
