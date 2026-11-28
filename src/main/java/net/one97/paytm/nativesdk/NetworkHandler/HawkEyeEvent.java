package net.one97.paytm.nativesdk.NetworkHandler;

import android.content.Context;
import net.one97.paytm.nativesdk.Utils.SDKUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class HawkEyeEvent {
    private static volatile HawkEyeEvent INSTANCE;
    private final Context mContext;

    private HawkEyeEvent(Context context) {
        this.mContext = context;
    }

    public static HawkEyeEvent getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (HawkEyeEvent.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = new HawkEyeEvent(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return INSTANCE;
    }

    public void logApiEvent(String str, String str2, int i10, String str3, String str4) {
        SDKUtility.logHawkEyeEvents("", str, str2, i10, str3, str4, this.mContext);
    }

    public void logApiEvent(String str, String str2, int i10, String str3, String str4, String str5) {
        SDKUtility.logHawkEyeEvents(str5, str, str2, i10, str3, str4, this.mContext);
    }
}
