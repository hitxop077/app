package tf9n8a5;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.SystemClock;
import com.paytm.sprint.sdk.SprintConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class I8loLBkM extends Lambda implements Function0 {
    public final /* synthetic */ Bu.CWlPQz9u ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I8loLBkM(Bu.CWlPQz9u cWlPQz9u) {
        super(0);
        kotlinx.coroutines.QLaNltKD qLaNltKD = O5Z56VT6.eszJ2B0a;
        this.ihueSqAL = cWlPQz9u;
    }

    public final void ihueSqAL() {
        Network activeNetwork;
        Bu.CWlPQz9u cWlPQz9u = this.ihueSqAL;
        if (cWlPQz9u != null) {
            O5Z56VT6.ivfTYNl = cWlPQz9u;
        }
        if (O5Z56VT6.osx7Pl0E) {
            return;
        }
        O5Z56VT6.osx7Pl0E = true;
        if (O5Z56VT6.dUI84) {
            try {
                activeNetwork = ((ConnectivityManager) O5Z56VT6.eLbhX59K.getValue()).getActiveNetwork();
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("InternetChecker", "activeNetwork read failed: " + e10, e10);
                activeNetwork = null;
            }
            if (activeNetwork != null && O5Z56VT6.osx7Pl0E) {
                O5Z56VT6.oZ7qYn = activeNetwork;
                O5Z56VT6.rjljd6i = SystemClock.elapsedRealtime();
                O5Z56VT6.zPJpxWz = null;
                O5Z56VT6.qLLw0g = false;
                O5Z56VT6.q1ORKN = false;
                kotlinx.coroutines.IDClkQ0 iDClkQ0 = O5Z56VT6.bsO5Vo;
                if (iDClkQ0 != null) {
                    kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                O5Z56VT6.bsO5Vo = kotlinx.coroutines.Lx1jI.zDWsfFRp(O5Z56VT6.eszJ2B0a, null, null, new OKFkKs(null), 3, null);
            }
        } else {
            O5Z56VT6.dUI84 = O5Z56VT6.rjljd6i();
        }
        if (O5Z56VT6.mTWLV) {
            return;
        }
        O5Z56VT6.rJCQt16 = SystemClock.elapsedRealtime();
        O5Z56VT6.zDWsfFRp(SprintConfig.DEFAULT_CACHE_TIMEOUT);
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        ihueSqAL();
        return Unit.INSTANCE;
    }
}
