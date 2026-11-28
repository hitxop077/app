package com.paytmmoney.lite.mod.helper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface IMoneyListener {
    String getAppVersion();

    String getAuthValue();

    String getBuildType();

    String getClientId();

    Object getGtmValue(Context context, String str);

    String getSSOToken(Context context);

    String getUserId(Context context);

    String getUserPancard(Context context);

    boolean isUserSignedIn(Context context);

    void loadPage(Activity activity, String str, String str2, String str3, String str4, Bundle bundle);

    String loadh5Deeplink(Activity activity, String str);

    void openHomePage(Activity activity);

    void openPaytmAuth(Activity activity);

    void sendAnalytics(Context context, String str, String str2, String str3, String str4, String str5, String str6);
}
