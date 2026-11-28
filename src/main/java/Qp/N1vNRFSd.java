package Qp;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd implements Sp.N1vNRFSd {
    public final Context eszJ2B0a;

    public N1vNRFSd(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.eszJ2B0a = appContext;
    }

    @Override // Sp.N1vNRFSd
    public void aXYSYCVY(String tag, String message) {
        String str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        String buildType = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getBuildType();
        if (buildType != null) {
            int iHashCode = buildType.hashCode();
            if (iHashCode == -1897523141) {
                str = SDKConstants.KEY_STAGING_API;
            } else if (iHashCode == 95458899) {
                str = "debug";
            } else if (iHashCode != 547382528) {
                return;
            } else {
                str = "launchtime";
            }
            buildType.equals(str);
        }
    }

    @Override // Sp.N1vNRFSd
    public long eszJ2B0a() {
        return ZQB7k.eszJ2B0a.ivfTYNl();
    }
}
