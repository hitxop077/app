package easypay.utils;

import android.text.TextUtils;
import easypay.manager.AssistMerchantDetails;
import easypay.manager.Constants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AssistLogs {
    private static boolean isLoggingEnabled() {
        try {
            AssistMerchantDetails assistMerchantDetails = AssistMerchantDetails.getInstance();
            return assistMerchantDetails != null && assistMerchantDetails.isEnableLogging();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void printError(String str, Object obj, Throwable th2) {
        if (isLoggingEnabled()) {
            TextUtils.isEmpty(str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(obj != null ? obj.getClass().getSimpleName() : Constants.ASSIST_LOG_CONSTANT);
            sb2.append(SFMiYa.COLON);
        }
    }

    public static void printLog(String str, Object obj) {
        if (isLoggingEnabled()) {
            TextUtils.isEmpty(str);
            obj.getClass();
        }
    }
}
