package L9;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface LNd998w {
    Context attachBaseContext(Context context);

    boolean getAppManagerBooleanValue(String str, boolean z10);

    int getAppManagerIntegerValue(String str, int i10);

    String getAppManagerStringValue(String str, String str2);

    Intent getLauncherIntent(Context context);

    void handleCustomError(Activity activity, NetworkCustomError networkCustomError);

    boolean handleDeeplink(Context context, String str, Bundle bundle);

    boolean isTravelH5(Context context, String str);

    void logHawkeyeEvent(Context context, String str, String str2, String str3, String str4, String str5);

    void openItemLevelOrder(Context context, Intent intent);

    boolean reportError(Context context, Exception exc, String str);

    void sendAppsFlyerEvent(Context context, String str, Map map);

    void sendCustomEventWithMap(String str, HashMap map, Context context);

    void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, Exception exc, boolean z10, boolean z11);

    void startHomeScreen(Context context, Intent intent);

    void startLoginActivityForResult(Context context, Intent intent, int i10);

    void startOrderSummary(Context context, Intent intent);
}
