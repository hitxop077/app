package net.one97.storefront.utils;

import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LogUtils {
    private LogUtils() {
    }

    public static void d(String str, String str2) {
        isLogsEnabled(str);
    }

    public static void e(String str, String str2, Throwable th2) {
        isLogsEnabled(str);
    }

    private static boolean isLogsEnabled(String str) {
        return SFArtifact.isDebug() && SFArtifact.getInstance().getCommunicationListener() != null && SFArtifact.getInstance().getCommunicationListener().isLoggingEnabled();
    }

    private static boolean isTagEnabled(String str) {
        Object verticalData = SFArtifact.getInstance().getSfVerticalCacheManager().getVerticalData("logs_" + str);
        return Boolean.parseBoolean(verticalData != null ? verticalData.toString() : SDKConstants.FALSE);
    }

    public static void printStackTrace(Throwable th2) {
        printStackTrace(th2, "", "");
    }

    public static void w(String str, String str2) {
        isLogsEnabled(str);
    }

    public static void e(String str, String str2) {
        isLogsEnabled(str);
    }

    public static boolean isLogsEnabled() {
        return SFArtifact.isDebug() && SFArtifact.getInstance().getCommunicationListener() != null && SFArtifact.getInstance().getCommunicationListener().isLoggingEnabled();
    }

    public static void printStackTrace(Throwable th2, String str, String str2) {
        if (SFArtifact.isDebug()) {
            StringUtils.isEmpty(str);
            if (StringUtils.isEmpty(str2)) {
                StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                if (stackTrace.length > 3) {
                    stackTrace[3].getClassName();
                }
                th2.getMessage();
            }
        }
    }
}
