package net.one97.paytm.travel;

import L9.LNd998w;
import Mn.MY3jR;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.AJROrderSummaryActivity;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.CWlPQz9u;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.YcaGN;
import p563se.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class TrainDependencyProvider implements LNd998w {
    private static final String TAG = "net.one97.paytm.travel.TrainDependencyProvider";
    private static TrainDependencyProvider _instance = new TrainDependencyProvider();
    public static final /* synthetic */ int eszJ2B0a = 0;

    public static TrainDependencyProvider getInstance() {
        return _instance;
    }

    @Override // L9.LNd998w
    public Context attachBaseContext(Context context) {
        return W7Cnq5.osx7Pl0E(context);
    }

    @Override // L9.LNd998w
    public boolean getAppManagerBooleanValue(String str, boolean z10) {
        return GTMLoader.pGHyP().mK94T(str, z10);
    }

    @Override // L9.LNd998w
    public int getAppManagerIntegerValue(String str, int i10) {
        return GTMLoader.pGHyP().pIeOLUO0(str, i10);
    }

    @Override // L9.LNd998w
    public String getAppManagerStringValue(String str, String str2) {
        return GTMLoader.pGHyP().kHUok5hr(str, str2);
    }

    @Override // L9.LNd998w
    public Intent getLauncherIntent(Context context) {
        return YcaGN.eszJ2B0a.eLbhX59K(context);
    }

    @Override // L9.LNd998w
    public void handleCustomError(Activity activity, NetworkCustomError networkCustomError) {
        PGzD6265.rJCQt16(activity, networkCustomError, null, null, false);
    }

    @Override // L9.LNd998w
    public boolean handleDeeplink(Context context, String str, Bundle bundle) {
        return Gyx10a.eszJ2B0a.rjljd6i(context, str, bundle);
    }

    @Override // L9.LNd998w
    public boolean isTravelH5(Context context, String str) {
        return MY3jR.zDWsfFRp().zPJpxWz(context, str);
    }

    @Override // L9.LNd998w
    public void logHawkeyeEvent(Context context, String str, String str2, String str3, String str4, String str5) {
        if (context != null) {
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            n1vNRFSd.vBYu1(str);
            n1vNRFSd.xAepMXB(str2);
            n1vNRFSd.qTUhfZ(str3);
            n1vNRFSd.tV9jQB5(str4);
            n1vNRFSd.pIeOLUO0(str5);
            n1vNRFSd.ksKCnVS(PI2oT3rO.XbU7b.SILENT.toString());
            PI2oT3rO.qLLw0g(n1vNRFSd, str2, context);
        }
    }

    @Override // L9.LNd998w
    public void openItemLevelOrder(Context context, Intent intent) {
        p745yi.MY3jR.aXYSYCVY(context, GTMLoader.pGHyP().oZuW0());
    }

    @Override // L9.LNd998w
    public boolean reportError(Context context, Exception exc, String str) {
        return MY3jR.zDWsfFRp().yxejkub(context, exc, str);
    }

    @Override // L9.LNd998w
    public void sendAppsFlyerEvent(Context context, String str, Map<String, Object> map) {
        CWlPQz9u.eszJ2B0a.uTIfLNK0(context, str, map);
    }

    @Override // L9.LNd998w
    public void sendCustomEventWithMap(String str, HashMap<String, Object> map, Context context) {
        net.one97.paytm.gtm.LNd998w.jwHWK(str, map, context);
    }

    @Override // L9.LNd998w
    public void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        bundle2.putBoolean("close_pop_up", true);
        MY3jR.zDWsfFRp().rtsRj(activity, str, bundle2, exc, z10, z11);
    }

    @Override // L9.LNd998w
    public void startHomeScreen(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        context.startActivity(intent);
    }

    @Override // L9.LNd998w
    public void startLoginActivityForResult(Context context, Intent intent, int i10) {
        intent.setClass(context, AJRAuthActivity.class);
        ((Activity) context).startActivityForResult(intent, i10);
    }

    @Override // L9.LNd998w
    public void startOrderSummary(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        intent.setClass(context, AJROrderSummaryActivity.class);
        context.startActivity(intent);
    }
}
