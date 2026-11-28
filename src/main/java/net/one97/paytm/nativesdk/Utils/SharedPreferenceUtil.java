package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.content.SharedPreferences;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.PaytmSDK;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SharedPreferenceUtil {
    private static volatile SharedPreferenceUtil INSTANCE;
    private static Context context;
    private static SharedPreferences.Editor editor;
    private static SharedPreferences preferences;

    public static SharedPreferenceUtil getInstance() {
        if (INSTANCE == null) {
            synchronized (SharedPreferenceUtil.class) {
                try {
                    if (INSTANCE == null) {
                        Context appContext = PaytmSDK.getAppContext();
                        context = appContext;
                        SharedPreferences sharedPreferences = appContext.getSharedPreferences(SDKConstants.APP_SHARED_PREFERENCE, 0);
                        preferences = sharedPreferences;
                        editor = sharedPreferences.edit();
                        INSTANCE = new SharedPreferenceUtil();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return INSTANCE;
    }

    public void clearAll() {
        editor.clear();
        editor.apply();
    }

    public boolean getBoolean(String str, boolean z10) {
        return preferences.contains(str) ? preferences.getBoolean(str, z10) : z10;
    }

    public int getInt(String str, int i10) {
        return preferences.contains(str) ? preferences.getInt(str, i10) : i10;
    }

    public long getLong(String str, long j10) {
        return preferences.contains(str) ? preferences.getLong(str, j10) : j10;
    }

    public String getString(String str, String str2) {
        return preferences.contains(str) ? preferences.getString(str, str2) : str2;
    }

    public void setBoolean(String str, boolean z10) {
        if (str == null || str.isEmpty()) {
            return;
        }
        editor.putBoolean(str, z10);
        editor.apply();
    }

    public void setInt(String str, int i10) {
        if (str == null || str.isEmpty()) {
            return;
        }
        editor.putInt(str, i10);
        editor.apply();
    }

    public void setLong(String str, long j10) {
        if (str == null || str.isEmpty()) {
            return;
        }
        editor.putLong(str, j10);
        editor.apply();
    }

    public void setString(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return;
        }
        editor.putString(str, str2);
        editor.apply();
    }
}
