package net.one97.paytm.nativesdk.app;

import android.content.Context;
import android.os.Bundle;
import java.util.Map;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface PaytmSDKCallbackListener {
    Context getBaseContext(Context context);

    void logCrashAnalytics(String str, String str2);

    void logException(String str, String str2, Throwable th2);

    void logHawkEyeEvents(String str, String str2, String str3, int i10, String str4, String str5, String str6, Context context);

    void networkError();

    void onBackPressedCancelTransaction();

    void onBackPressedFinish();

    void onSessionExpire(CustomVolleyError customVolleyError);

    void onTransactionCancel(String str);

    void onTransactionResponse(Bundle bundle);

    void openScreenViaDeeplink(Context context, String str);

    void performGAOperation(Map<String, Object> map);
}
