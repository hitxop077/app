package com.paytm.network.sse;

import android.content.Context;
import com.paytm.network.NetworkModuleErrorInterface;
import com.paytm.network.utils.NetworkModule;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\bà\u0080\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fJZ\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\r\u001a\u00020\u00052\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\fH&¨\u0006\u0010"}, d2 = {"Lcom/paytm/network/sse/SseAnalyticsReporter;", "", "report", "", "flowName", "", "responseCode", "", "durationMs", "", "errorMsg", p497q7.SFMiYa.EXTRAS, "", "url", "requestHeaders", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SseAnalyticsReporter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String FLOW_BREAK = "SSE-break";
    public static final String FLOW_CLOSE = "SSE-close";
    public static final String FLOW_ERROR = "SSE-error";
    public static final String FLOW_OPEN = "SSE-open";
    public static final String KEY_DOWNTIME_MS = "sseDowntimeMs";
    public static final String KEY_ERROR_CLASS = "sseErrorClass";
    public static final String KEY_OCCURRENCES = "sseOccurrences";
    public static final String KEY_RECONNECT_COUNT = "sseReconnectCount";
    public static final int MAX_DISTINCT_BREAKS = 3;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/paytm/network/sse/SseAnalyticsReporter$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "FLOW_OPEN", "FLOW_CLOSE", "FLOW_ERROR", "FLOW_BREAK", "KEY_RECONNECT_COUNT", "KEY_DOWNTIME_MS", "KEY_ERROR_CLASS", "KEY_OCCURRENCES", "MAX_DISTINCT_BREAKS", "", "classify", "cause", "", "httpCode", "(Ljava/lang/Throwable;Ljava/lang/Integer;)Ljava/lang/String;", p497q7.SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY, "Lcom/paytm/network/sse/SseAnalyticsReporter;", "getDEFAULT", "()Lcom/paytm/network/sse/SseAnalyticsReporter;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final SseAnalyticsReporter DEFAULT = new SseAnalyticsReporter() { // from class: com.paytm.network.sse.MY3jR
            @Override // com.paytm.network.sse.SseAnalyticsReporter
            public final void report(String str, int i10, long j10, String str2, Map map, String str3, Map map2) {
                SseAnalyticsReporter.Companion.DEFAULT$lambda$1(str, i10, j10, str2, map, str3, map2);
            }
        };
        public static final String FLOW_BREAK = "SSE-break";
        public static final String FLOW_CLOSE = "SSE-close";
        public static final String FLOW_ERROR = "SSE-error";
        public static final String FLOW_OPEN = "SSE-open";
        public static final String KEY_DOWNTIME_MS = "sseDowntimeMs";
        public static final String KEY_ERROR_CLASS = "sseErrorClass";
        public static final String KEY_OCCURRENCES = "sseOccurrences";
        public static final String KEY_RECONNECT_COUNT = "sseReconnectCount";
        public static final int MAX_DISTINCT_BREAKS = 3;
        private static final String TAG = "PaytmSSE";

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void DEFAULT$lambda$1(String flowName, int i10, long j10, String str, Map extras, String url, Map requestHeaders) {
            Context context;
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            Intrinsics.checkNotNullParameter(extras, "extras");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
            NetworkModuleErrorInterface errorListner = NetworkModule.getErrorListner();
            if (errorListner == null || (context = NetworkModule.getContext()) == null) {
                return;
            }
            HashMap<String, String> map = new HashMap<>((Map<? extends String, ? extends String>) extras);
            map.put("flowName", flowName);
            try {
                errorListner.onSseEvent(context, flowName, i10, j10, str, map, url, requestHeaders);
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }

        public final String classify(Throwable cause, Integer httpCode) {
            if (httpCode != null && new IntRange(400, 599).contains(httpCode.intValue())) {
                if (httpCode.intValue() == 401) {
                    return "http_401";
                }
                if (httpCode.intValue() == 403) {
                    return "http_403";
                }
                return httpCode.intValue() < 500 ? "http_4xx" : "http_5xx";
            }
            if ((cause instanceof SSLHandshakeException) || (cause instanceof SSLPeerUnverifiedException) || (cause instanceof CertificateException) || (cause instanceof SSLException)) {
                return "tls";
            }
            if (cause instanceof SocketTimeoutException) {
                return "timeout";
            }
            if (cause instanceof UnknownHostException) {
                return p497q7.SFMiYa.CASE_NETWORK_ISSUE;
            }
            if (cause instanceof ConnectException) {
                return "conn_refused";
            }
            if (cause instanceof SocketException) {
                return "conn_reset";
            }
            if (cause instanceof IOException) {
                return "io";
            }
            return cause == null ? SDKConstants.UNKNOWN : StateTabSnapshotBuilder.GROUP_OTHER;
        }

        public final SseAnalyticsReporter getDEFAULT() {
            return DEFAULT;
        }
    }

    void report(String flowName, int responseCode, long durationMs, String errorMsg, Map<String, String> extras, String url, Map<String, String> requestHeaders);
}
