package tf9n8a5;

import android.net.ConnectivityManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZQB7k extends Lambda implements Function0 {
    public static final ZQB7k ihueSqAL = new ZQB7k();

    public ZQB7k() {
        super(0);
    }

    public static void ihueSqAL() {
        if (O5Z56VT6.osx7Pl0E) {
            O5Z56VT6.osx7Pl0E = false;
            if (O5Z56VT6.dUI84) {
                try {
                    ((ConnectivityManager) O5Z56VT6.eLbhX59K.getValue()).unregisterNetworkCallback(O5Z56VT6.c1pvtY);
                    O5Z56VT6.dUI84 = false;
                } catch (Exception e10) {
                    LogUtil.INSTANCE.error("InternetChecker", "unregisterNetworkCallback failed: " + e10, e10);
                }
            }
            kotlinx.coroutines.IDClkQ0 iDClkQ0 = O5Z56VT6.bsO5Vo;
            if (iDClkQ0 != null) {
                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            kotlinx.coroutines.IDClkQ0 iDClkQ1 = O5Z56VT6.sMxPLer;
            if (iDClkQ1 != null) {
                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
            }
            kotlinx.coroutines.HUx1xD.zPJpxWz(O5Z56VT6.aXYSYCVY.getCoroutineContext(), null, 1, null);
            O5Z56VT6.rtsRj = false;
            O5Z56VT6.oZ7qYn = null;
            O5Z56VT6.zPJpxWz = null;
            O5Z56VT6.qLLw0g = false;
            O5Z56VT6.uTIfLNK0 = null;
            O5Z56VT6.uYRSwDm = null;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        ihueSqAL();
        return Unit.INSTANCE;
    }
}
