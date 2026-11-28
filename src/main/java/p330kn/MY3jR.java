package p330kn;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import net.one97.paytm.smssdk.consent.LNd998w;
import net.one97.paytm.smssdk.consent.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: kn.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1499MY3jR {
        public static boolean eszJ2B0a(MY3jR mY3jR, Context context, LNd998w listener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (SmsSdkUtils.eszJ2B0a.z3luKc(context)) {
                return false;
            }
            JQAVH jqavh = JQAVH.eszJ2B0a;
            if (jqavh.c1pvtY() != null) {
                return true;
            }
            jqavh.egsKh(listener, -4);
            return false;
        }
    }

    void aXYSYCVY(boolean z10, Map map, N1vNRFSd n1vNRFSd);

    void eszJ2B0a(boolean z10, String str, boolean z11, LNd998w lNd998w);
}
