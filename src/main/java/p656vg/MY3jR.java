package p656vg;

import android.content.Context;
import net.one97.paytm.oauth.OauthModule;
import p261ig.N1vNRFSd;
import p565sg.GU39Hcg;
import p565sg.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final String eszJ2B0a(Context context) {
        if (context == null) {
            N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
            context = n1vNRFSdUTIfLNK0 != null ? n1vNRFSdUTIfLNK0.getApplicationContext() : null;
            if (context == null) {
                throw new IllegalStateException("OauthModule not initialized");
            }
        }
        String strEszJ2B0a = RFQ3AA8.eszJ2B0a.eszJ2B0a(context);
        return strEszJ2B0a != null ? strEszJ2B0a : GU39Hcg.eszJ2B0a.aXYSYCVY(context, "lbl_change_language");
    }
}
