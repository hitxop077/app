package net.one97.storefront.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class NetworkManagerUtil {
    private static final String FOUR_G_FROM_MEMORY = "4G from Memory";
    private static final String FOUR_G_FROM_REMOTE = "4G from Remote";
    private static final String FOUR_G_FROM_RESOURCE = "4G from Resource";
    private static final String KEY_MSG = "msg";
    private static final String KEY_RESPONSE_CODE = "responseCode";
    private static final String KEY_RESPONSE_TIME = "responseTime";
    private static final String KEY_URI = "uri";
    private static final String MEMORY_CACHE = "MEMORY_CACHE";
    private static final String REMOTE = "REMOTE";
    private static final String RESOURCE_DISK_CACHE = "RESOURCE_DISK_CACHE";

    private NetworkManagerUtil() {
    }

    public static CJRCommonNetworkCallBuilder getNetworkBuilder() {
        return new CJRCommonNetworkCallBuilder();
    }

    private static String getStringyJson(JSONObject jSONObject) {
        return jSONObject.toString();
    }

    public static boolean isConnectedToWIfi(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo networkInfo = connectivityManager != null ? connectivityManager.getNetworkInfo(1) : null;
        return networkInfo != null && networkInfo.isConnected();
    }

    public static boolean isNetworkConnected(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public static void logImageFetchingTime(long j10, String str, int i10, B7.LNd998w lNd998w) {
        if (isNetworkConnected(SFArtifact.getInstance().getContext())) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(KEY_RESPONSE_CODE, i10);
                jSONObject.put(KEY_URI, str);
                jSONObject.put(KEY_RESPONSE_TIME, j10);
            } catch (JSONException e10) {
                LogUtils.printStackTrace(e10);
            }
            ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
            if (communicationListener != null) {
                sendErrorAnalysis(lNd998w, jSONObject, communicationListener);
            }
        }
    }

    private static void sendErrorAnalysis(B7.LNd998w lNd998w, JSONObject jSONObject, ISFCommunicationListener iSFCommunicationListener) {
        if (lNd998w.name().equalsIgnoreCase(MEMORY_CACHE)) {
            try {
                jSONObject.put(KEY_MSG, YXAkFhvmrjl.nVbPGtUc);
                iSFCommunicationListener.sendErrorAnalyticsLogs(getStringyJson(jSONObject), true);
            } catch (JSONException e10) {
                LogUtils.printStackTrace(e10);
            }
        }
        if (lNd998w.name().equalsIgnoreCase(RESOURCE_DISK_CACHE)) {
            try {
                jSONObject.put(KEY_MSG, FOUR_G_FROM_RESOURCE);
                iSFCommunicationListener.sendErrorAnalyticsLogs(getStringyJson(jSONObject), true);
                return;
            } catch (JSONException e11) {
                LogUtils.printStackTrace(e11);
                return;
            }
        }
        if (lNd998w.name().equalsIgnoreCase(REMOTE)) {
            try {
                jSONObject.put(KEY_MSG, FOUR_G_FROM_REMOTE);
                iSFCommunicationListener.sendErrorAnalyticsLogs(getStringyJson(jSONObject), true);
            } catch (JSONException e12) {
                LogUtils.printStackTrace(e12);
            }
        }
    }
}
