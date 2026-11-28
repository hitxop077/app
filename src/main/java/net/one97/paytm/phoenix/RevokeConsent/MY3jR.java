package net.one97.paytm.phoenix.RevokeConsent;

import Fi.JQAVH;
import Yi.O5Z56VT6;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import java.util.Arrays;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.phoenix.XR9Xco;
import net.one97.paytm.phoenix.provider.PhoenixRevokeConsentProvider;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public static Timer aXYSYCVY;
    public static boolean zDWsfFRp;
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static Handler eLbhX59K = new Handler();
    public static final int ivfTYNl = 8;

    public final boolean aXYSYCVY() {
        return zDWsfFRp;
    }

    public final void eLbhX59K(long j10, TimerTask timerTask) {
        Intrinsics.checkNotNullParameter(timerTask, "timerTask");
        if (aXYSYCVY == null) {
            aXYSYCVY = new Timer();
        }
        YcaGN.eszJ2B0a.eszJ2B0a("RevokeConsentFlow", "schedule timer");
        Timer timer = aXYSYCVY;
        if (timer != null) {
            timer.schedule(timerTask, j10);
        }
        zDWsfFRp = true;
    }

    public final void eszJ2B0a(FragmentActivity activity, net.one97.paytm.phoenix.domainLayer.MY3jR mY3jR) {
        String string;
        O5Z56VT6.MY3jR mY3jRQ1ORKN;
        String strSgXstV;
        O5Z56VT6.MY3jR mY3jRQ1ORKN2;
        O5Z56VT6.MY3jR mY3jRQ1ORKN3;
        O5Z56VT6.MY3jR mY3jRQ1ORKN4;
        String strFk0tr;
        Intrinsics.checkNotNullParameter(activity, "activity");
        JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixRevokeConsentProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixRevokeConsentProvider phoenixRevokeConsentProvider = (PhoenixRevokeConsentProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixRevokeConsentProvider == null) {
            YcaGN.eszJ2B0a.eszJ2B0a("EventPubSubManager", "getConsentDataForMerchant: revokeConsentProvider is null");
            return;
        }
        String strWtGiK9b = null;
        if (mY3jR != null && (mY3jRQ1ORKN4 = mY3jR.q1ORKN()) != null && (strFk0tr = mY3jRQ1ORKN4.fk0tr()) != null) {
            phoenixRevokeConsentProvider.clearCacheForMiniApp(strFk0tr, activity != null ? activity : null);
        }
        if (TextUtils.isEmpty((mY3jR == null || (mY3jRQ1ORKN3 = mY3jR.q1ORKN()) == null) ? null : mY3jRQ1ORKN3.wtGiK9b())) {
            string = activity.getResources().getString(XR9Xco.jr_mini_apps_this_app);
            Intrinsics.checkNotNull(string);
        } else {
            if (mY3jR != null && (mY3jRQ1ORKN2 = mY3jR.q1ORKN()) != null) {
                strWtGiK9b = mY3jRQ1ORKN2.wtGiK9b();
            }
            string = String.valueOf(strWtGiK9b);
        }
        if (mY3jR != null && (mY3jRQ1ORKN = mY3jR.q1ORKN()) != null && (strSgXstV = mY3jRQ1ORKN.sgXstV()) != null) {
            mY3jR.sgXstV(strSgXstV);
        }
        String string2 = activity.getResources().getString(XR9Xco.jr_mini_apps_logged_out_of_app);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Toast.makeText(activity, str, 1).show();
    }

    public final void zDWsfFRp() {
        Timer timer = aXYSYCVY;
        if (timer != null) {
            timer.cancel();
        }
        aXYSYCVY = null;
        zDWsfFRp = false;
    }
}
