package net.one97.storefront.utils;

import android.app.Activity;
import android.content.res.Resources;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Iterator;
import java.util.Map;
import net.one97.storefront.common.SFArtifact;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class Utils {
    public static final String KEY_KYC_NAME = "bank_kyc_name";
    public static final String TAG = "Utils";
    private static Handler handler = new Handler(Looper.getMainLooper());

    private Utils() {
    }

    public static void assertBackgroundThread() {
        if (isOnMainThread()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
    }

    public static boolean checkForNonEmptyKey(Map<String, Object> map, String str) {
        return map.get(str) != null;
    }

    public static float dp2px(float f10) {
        int i10;
        try {
            i10 = (int) (f10 * Resources.getSystem().getDisplayMetrics().density);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            i10 = 0;
        }
        return i10;
    }

    public static String getCSVValue(Iterable<String> iterable) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it2 = iterable.iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next() + ",");
        }
        return sb2.toString().substring(0, sb2.length() > 0 ? sb2.length() - 1 : 0);
    }

    public static String getImageUrlWithScalingParameter(String str, int i10) {
        try {
            return Uri.parse(str).buildUpon().appendQueryParameter("imwidth", String.valueOf(Math.abs(i10))).build().toString();
        } catch (Exception e10) {
            LogUtils.e(TAG, e10.getMessage(), e10);
            return str;
        }
    }

    public static String getKYCName() {
        return C6.AAnYcst.yxejkub(SFArtifact.getInstance().getContext().getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME).bsO5Vo(KEY_KYC_NAME, "", true);
    }

    public static boolean isOnMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static boolean isValidConfigOfSfCacheManager(Map<String, Object> map) {
        if (checkForNonEmptyKey(map, "method")) {
            return (SFConstants.SF_REMINDER.equals(map.get("method")) || SFConstants.SF_CACHE_ITEM.equals(map.get("method"))) && checkForNonEmptyKey(map, "type") && checkForNonEmptyKey(map, "source_field") && checkForNonEmptyKey(map, SFConstants.DESTINATION_FIELD);
        }
        return false;
    }

    public static void removeHandlerTask() {
        handler.removeCallbacksAndMessages(null);
    }

    public static boolean runBGTask(Runnable runnable) {
        AsyncTask.SERIAL_EXECUTOR.execute(runnable);
        return true;
    }

    public static void runOnMainThread(Runnable runnable) {
        new Handler(Looper.getMainLooper()).post(runnable);
    }

    public static void runOnMainThreadWithDelay(Runnable runnable, long j10) {
        handler.postDelayed(runnable, j10);
    }

    public static void setStatusBarColor(Activity activity, int i10) {
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        activity.getWindow().setStatusBarColor(i10);
    }
}
