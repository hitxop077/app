package com.paytm.network;

import android.content.Context;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0019\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\u000f\u001a\u00020\tH&J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u001e\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\u0015\u001a\u00020\u0003H&J3\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\u001cJ8\u0010\u001d\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00132\u001e\u0010\u001f\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130!\u0012\u0004\u0012\u00020\u00030 H&J4\u0010\"\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020%2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00030 H\u0016J8\u0010'\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00132\u001e\u0010(\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130!\u0012\u0004\u0012\u00020\u00030 H&Jl\u0010)\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00132\u0006\u0010$\u001a\u00020%2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u00132\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130!2\u001e\u0010.\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130!\u0012\u0004\u0012\u00020\u00030 H\u0016J*\u0010/\u001a\u0004\u0018\u0001002\u0006\u0010\n\u001a\u00020\u000b2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u0010#\u001a\u00020\u0013H\u0016J2\u00105\u001a\u0004\u0018\u00010\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u00106\u001a\u00020%2\u0006\u00107\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u00132\u0006\u00109\u001a\u00020\u0013H\u0016J\u0010\u0010:\u001a\u00020\u00032\u0006\u00106\u001a\u00020%H\u0016J\b\u0010;\u001a\u00020%H\u0016J\u0018\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u0006H\u0016J\u0010\u0010?\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000bH&J\u001a\u0010@\u001a\u0004\u0018\u00010\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010A\u001a\u000204H\u0016J\"\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00120C2\u0006\u0010\n\u001a\u00020\u000bH&Jj\u0010D\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010E\u001a\u00020\u00132\b\b\u0002\u0010F\u001a\u00020\u00132\b\b\u0002\u0010G\u001a\u00020\u00132\b\b\u0002\u0010H\u001a\u00020\u00132\b\b\u0002\u0010I\u001a\u00020\u00132\b\b\u0002\u0010J\u001a\u00020\u00132\b\b\u0002\u0010K\u001a\u00020\u00132\b\b\u0002\u0010L\u001a\u00020\u00132\b\b\u0002\u0010M\u001a\u00020\u0013H&J\u009d\u0001\u0010N\u001a\u00020\u00032\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010%H&¢\u0006\u0002\u0010[¨\u0006\\"}, d2 = {"Lcom/paytm/network/NetworkModuleProvider;", "", "updateSSLPins", "", "networkQueueInitialised", "getDeviceBindingStatus", "", "()Ljava/lang/Boolean;", "getIntegrityLevel", "", "context", "Landroid/content/Context;", "isCallActive", "getAppTemperVerdict", "getCloneEnvironmentVerdict", "getMinCoresReqForBrotli", "getIntegritySource", "getLocation", "Lkotlin/Pair;", "", "getInstallSourceValue", "resetUserAgent", "sendFileDownloadEvent", "eventType", "Lnet/one97/paytm/eventflux/EventType;", "url", "msg", "responseCode", "(Lnet/one97/paytm/eventflux/EventType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getAppIntegrityHeaders", "reqBodyHash", "integrityHeader", "Lkotlin/Function1;", "", "getAtsHeader", E2EEnvelopeEncryptor.INNER_NONCE_KEY, "timestamp", "", "onAtsToken", "getZrtHeaders", "zrtHeaders", "signIt", "bodyHash", "httpMethod", "servicePath", "headersToSign", "onSignedHeaders", "encryptE2EBody", "Lcom/paytm/network/E2EWire;", "audience", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "innerBytes", "", "decryptE2EResponse", "sessionId", "ct", "iv", "at", "releaseE2ESession", "getTrueTimeMillis", "getGTMBool", "key", "default", "getDeviceFingerPrint", "getSealedDeviceFingerprint", "requestBody", "getAuthIntegrityData", "", "logSignalEvent", "category", "action", "label", "label2", "label3", "transactionId", "value", "screenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "logHawkEyeEvent", "uri", "flowName", SDKConstants.GA_KEY_RESULT_CODE, "customMessage", "customMessage1", "customMessage2", "requestSize", "customValue", "customValue1", "errorMsg", "errorCode", "responseTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)V", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface NetworkModuleProvider {
    String decryptE2EResponse(Context context, long sessionId, String ct2, String iv, String at2);

    E2EWire encryptE2EBody(Context context, CJRCommonNetworkCall.VerticalId audience, byte[] innerBytes, String nonce);

    void getAppIntegrityHeaders(Context context, String reqBodyHash, Function1<? super Map<String, String>, Unit> integrityHeader);

    boolean getAppTemperVerdict(Context context);

    void getAtsHeader(Context context, String nonce, long timestamp, Function1<? super String, Unit> onAtsToken);

    List<Pair<String, String>> getAuthIntegrityData(Context context);

    boolean getCloneEnvironmentVerdict(Context context);

    Boolean getDeviceBindingStatus();

    String getDeviceFingerPrint(Context context);

    boolean getGTMBool(String key, boolean z10);

    int getInstallSourceValue(Context context);

    int getIntegrityLevel(Context context);

    int getIntegritySource(Context context);

    Pair<String, String> getLocation(Context context);

    int getMinCoresReqForBrotli();

    String getSealedDeviceFingerprint(Context context, byte[] requestBody);

    long getTrueTimeMillis();

    void getZrtHeaders(Context context, String nonce, Function1<? super Map<String, String>, Unit> zrtHeaders);

    boolean isCallActive(Context context);

    void logHawkEyeEvent(String uri, String flowName, Integer resultCode, String customMessage, String customMessage1, String customMessage2, Integer requestSize, Integer customValue, Integer customValue1, String errorMsg, Integer errorCode, Long responseTime);

    void logSignalEvent(Context context, String category, String action, String label, String label2, String label3, String transactionId, String value, String screenName, String verticalId);

    void networkQueueInitialised();

    void releaseE2ESession(long sessionId);

    void resetUserAgent();

    void sendFileDownloadEvent(EventType eventType, String url, String msg, Integer responseCode);

    void signIt(Context context, String nonce, String bodyHash, long timestamp, String httpMethod, String servicePath, Map<String, String> headersToSign, Function1<? super Map<String, String>, Unit> onSignedHeaders);

    void updateSSLPins();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String decryptE2EResponse(NetworkModuleProvider networkModuleProvider, Context context, long j10, String ct2, String iv, String at2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(ct2, "ct");
            Intrinsics.checkNotNullParameter(iv, "iv");
            Intrinsics.checkNotNullParameter(at2, "at");
            return null;
        }

        public static E2EWire encryptE2EBody(NetworkModuleProvider networkModuleProvider, Context context, CJRCommonNetworkCall.VerticalId audience, byte[] innerBytes, String nonce) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(audience, "audience");
            Intrinsics.checkNotNullParameter(innerBytes, "innerBytes");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            return null;
        }

        public static void getAtsHeader(NetworkModuleProvider networkModuleProvider, Context context, String nonce, long j10, Function1<? super String, Unit> onAtsToken) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(onAtsToken, "onAtsToken");
            onAtsToken.invoke("");
        }

        public static boolean getGTMBool(NetworkModuleProvider networkModuleProvider, String key, boolean z10) {
            Intrinsics.checkNotNullParameter(key, "key");
            return z10;
        }

        public static String getSealedDeviceFingerprint(NetworkModuleProvider networkModuleProvider, Context context, byte[] requestBody) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(requestBody, "requestBody");
            return null;
        }

        public static long getTrueTimeMillis(NetworkModuleProvider networkModuleProvider) {
            return System.currentTimeMillis();
        }

        public static /* synthetic */ void logHawkEyeEvent$default(NetworkModuleProvider networkModuleProvider, String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, Integer num3, Integer num4, String str6, Integer num5, Long l10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logHawkEyeEvent");
            }
            if ((i10 & 1) != 0) {
                str = null;
            }
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            if ((i10 & 4) != 0) {
                num = null;
            }
            if ((i10 & 8) != 0) {
                str3 = null;
            }
            if ((i10 & 16) != 0) {
                str4 = null;
            }
            if ((i10 & 32) != 0) {
                str5 = null;
            }
            if ((i10 & 64) != 0) {
                num2 = null;
            }
            if ((i10 & 128) != 0) {
                num3 = null;
            }
            if ((i10 & 256) != 0) {
                num4 = null;
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                str6 = null;
            }
            if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                num5 = null;
            }
            if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                l10 = null;
            }
            networkModuleProvider.logHawkEyeEvent(str, str2, num, str3, str4, str5, num2, num3, num4, str6, num5, l10);
        }

        public static /* synthetic */ void logSignalEvent$default(NetworkModuleProvider networkModuleProvider, Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logSignalEvent");
            }
            if ((i10 & 2) != 0) {
                str = "";
            }
            if ((i10 & 4) != 0) {
                str2 = "";
            }
            if ((i10 & 8) != 0) {
                str3 = "";
            }
            if ((i10 & 16) != 0) {
                str4 = "";
            }
            if ((i10 & 32) != 0) {
                str5 = "";
            }
            if ((i10 & 64) != 0) {
                str6 = "";
            }
            if ((i10 & 128) != 0) {
                str7 = "";
            }
            if ((i10 & 256) != 0) {
                str8 = "";
            }
            if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                str9 = "";
            }
            networkModuleProvider.logSignalEvent(context, str, str2, str3, str4, str5, str6, str7, str8, str9);
        }

        public static void signIt(NetworkModuleProvider networkModuleProvider, Context context, String nonce, String bodyHash, long j10, String httpMethod, String servicePath, Map<String, String> headersToSign, Function1<? super Map<String, String>, Unit> onSignedHeaders) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(nonce, "nonce");
            Intrinsics.checkNotNullParameter(bodyHash, "bodyHash");
            Intrinsics.checkNotNullParameter(httpMethod, "httpMethod");
            Intrinsics.checkNotNullParameter(servicePath, "servicePath");
            Intrinsics.checkNotNullParameter(headersToSign, "headersToSign");
            Intrinsics.checkNotNullParameter(onSignedHeaders, "onSignedHeaders");
            onSignedHeaders.invoke(MapsKt.emptyMap());
        }

        public static void releaseE2ESession(NetworkModuleProvider networkModuleProvider, long j10) {
        }
    }
}
