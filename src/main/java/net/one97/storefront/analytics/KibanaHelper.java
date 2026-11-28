package net.one97.storefront.analytics;

import com.android.volley.NetworkResponse;
import com.android.volley.VolleyError;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.common.TimeUtils;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.utils.LogUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class KibanaHelper {
    private static final long API_DELAY_TIME = 0;
    private static final int ERROR_CODE_401 = 401;
    private static final int ERROR_CODE_403 = 403;
    private static final int ERROR_CODE_410 = 410;
    private static final String KEY_APP_RESPONSE_TIME = "appNetworkTime";
    private static final String KEY_HTTP_CODE = "httpCode";
    private static final String KEY_RESPONSE = "response";
    private static final String KEY_RESPONSE_CODE = "responseCode";
    private static final String KEY_RESPONSE_TIME = "responseTime";
    private static final String KEY_URI = "uri";
    private static final String KEY_USER_FACING = "userFacing";

    private KibanaHelper() {
    }

    private static String appendQueryParam(String str, String str2, long j10) {
        if (str == null) {
            return str;
        }
        return str + "?" + str2 + SFMiYa.EQUAL_TO + j10;
    }

    private static JSONObject fillCommonData(JSONObject jSONObject, String str, long j10, int i10, long j11, String str2) {
        long jElapsedRealtime = TimeUtils.elapsedRealtime() - j10;
        try {
            jSONObject.put(KEY_HTTP_CODE, i10);
            jSONObject.put(KEY_RESPONSE_CODE, i10);
            jSONObject.put(KEY_URI, appendQueryParam(removeParams(str), KEY_APP_RESPONSE_TIME, jElapsedRealtime));
            jSONObject.put(KEY_RESPONSE_TIME, j11);
            ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
            if (communicationListener != null && communicationListener.isKibanaResponseNeeded()) {
                if (StringUtils.isEmpty(str2)) {
                    str2 = "";
                }
                jSONObject.put(KEY_RESPONSE, str2);
            }
            if (i10 != 401 && i10 != 403 && i10 != 410 && StringUtils.isEmpty(jSONObject.optString(KEY_USER_FACING))) {
                jSONObject.put(KEY_USER_FACING, "None");
                return jSONObject;
            }
        } catch (JSONException e10) {
            LogUtils.printStackTrace(e10);
        }
        return jSONObject;
    }

    private static String getErrorResponse(byte[] bArr) {
        return (bArr == null || bArr.length <= 0) ? "" : new String(bArr);
    }

    private static String getStringyJson(JSONObject jSONObject) {
        return jSONObject.toString();
    }

    private static boolean isDelayResponse(long j10) {
        return j10 > 0;
    }

    public static void logErrorResponse(VolleyError volleyError, String str, long j10) {
        sendErrorAnaltyicsLogs(volleyError, new JSONObject(), str, j10);
    }

    public static void logResponse(NetworkResponse networkResponse, String str, String str2, long j10) {
        if (networkResponse == null || str == null || !isDelayResponse(networkResponse.networkTimeMs)) {
            return;
        }
        sendSuccessAnalyticsLogs(networkResponse, str, new JSONObject(), str2, j10);
    }

    private static String removeParams(String str) {
        int iIndexOf;
        return (str == null || (iIndexOf = str.indexOf("?")) == -1) ? str : str.substring(0, iIndexOf);
    }

    private static void sendErrorAnaltyicsLogs(VolleyError volleyError, JSONObject jSONObject, String str, long j10) {
        if (volleyError == null) {
            return;
        }
        NetworkResponse networkResponse = volleyError.networkResponse;
        if (networkResponse != null) {
            jSONObject = fillCommonData(jSONObject, str, j10, networkResponse.statusCode, networkResponse.networkTimeMs, getErrorResponse(networkResponse.data));
        }
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        if (communicationListener != null) {
            communicationListener.sendErrorAnalyticsLogs(getStringyJson(jSONObject), false);
        }
    }

    private static void sendSuccessAnalyticsLogs(NetworkResponse networkResponse, String str, JSONObject jSONObject, String str2, long j10) {
        JSONObject jSONObjectFillCommonData = fillCommonData(jSONObject, str2, j10, networkResponse.statusCode, networkResponse.networkTimeMs, str);
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        if (communicationListener != null) {
            communicationListener.sendErrorAnalyticsLogs(getStringyJson(jSONObjectFillCommonData), true);
        }
    }
}
