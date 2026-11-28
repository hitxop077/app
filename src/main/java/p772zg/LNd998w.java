package p772zg;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final String aXYSYCVY(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? SDKConstants.UNKNOWN : "class2";
        }
        return "device_credential";
    }

    public final ArrayList eszJ2B0a(ArrayList labels, String authApi, String authType) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(authApi, "authApi");
        Intrinsics.checkNotNullParameter(authType, "authType");
        labels.add(authApi);
        labels.add(authType);
        return labels;
    }
}
