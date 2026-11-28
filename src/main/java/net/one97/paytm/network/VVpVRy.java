package net.one97.paytm.network;

import android.content.Context;
import android.os.SystemClock;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.E2EEnvelopeEncryptor;
import com.paytm.network.E2EWire;
import com.paytm.network.NetworkModuleProvider;
import com.paytm.network.utils.NetworkModule;
import java.security.MessageDigest;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.oauth.utils.Gyx10a;
import net.one97.paytm.pps.Jg4Z0Io9;
import net.one97.paytm.pps.PBIDGenerator;
import net.one97.paytm.pps.XR9Xco;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.PNhZ1c;
import net.one97.paytm.utils.S9Hj6Bxi;
import net.one97.storefront.utils.GAUtil;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VVpVRy implements NetworkModuleProvider {
    public final String eszJ2B0a = "NetworkModuleProviderImpl";

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class MY3jR implements Ub.MY3jR {
        public MY3jR() {
        }

        @Override // Ub.MY3jR
        public void eszJ2B0a() {
            String strMO2eijT = GTMLoader.pGHyP().mO2eijT(CJRJarvisApplication.KEY_SSL_PINNING_CONFIG_V2);
            NetworkModule.updateSSLPinsRuntime(strMO2eijT);
            VVpVRy.this.rjljd6i();
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            n1vNRFSd.vBYu1("JARVIS");
            n1vNRFSd.tV9jQB5("ssl-new-pins");
            n1vNRFSd.pIeOLUO0(strMO2eijT);
            PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
        }
    }

    public static final Unit oZ7qYn(VVpVRy vVpVRy, Function1 function1, Jg4Z0Io9.XbU7b response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Map mapBzHsCEa = Jg4Z0Io9.bzHsCEa(response);
        if (response.eLbhX59K() == Jg4Z0Io9.LNd998w.SUCCESS) {
            XR9Xco.zDWsfFRp("getRequestSigned DONE headers=" + mapBzHsCEa);
        } else {
            Jg4Z0Io9.LNd998w lNd998wELbhX59K = response.eLbhX59K();
            String strEszJ2B0a = response.eszJ2B0a();
            if (strEszJ2B0a == null) {
                strEszJ2B0a = "none";
            }
            XR9Xco.aXYSYCVY("getRequestSigned DONE status=" + lNd998wELbhX59K + " error=" + strEszJ2B0a + " headers=" + mapBzHsCEa.get("x-ptm-sign"));
        }
        XR9Xco.eszJ2B0a("getRequestSigned EXIT");
        String str = vVpVRy.eszJ2B0a;
        Jg4Z0Io9.LNd998w lNd998wELbhX59K2 = response.eLbhX59K();
        mapBzHsCEa.size();
        Objects.toString(lNd998wELbhX59K2);
        function1.invoke(mapBzHsCEa);
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(VVpVRy vVpVRy, Function1 function1, String atsToken) {
        Intrinsics.checkNotNullParameter(atsToken, "atsToken");
        String str = vVpVRy.eszJ2B0a;
        atsToken.length();
        function1.invoke(atsToken);
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(VVpVRy vVpVRy, Function1 function1, Map signedHeaders) {
        Intrinsics.checkNotNullParameter(signedHeaders, "signedHeaders");
        String str = vVpVRy.eszJ2B0a;
        signedHeaders.size();
        Objects.toString(signedHeaders.keySet());
        function1.invoke(signedHeaders);
        return Unit.INSTANCE;
    }

    public static final void qLLw0g(String str, String str2, Integer num, String str3, String str4, String str5, Integer num2, Integer num3, String str6, Integer num4, Integer num5, Long l10) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        if (str != null) {
            n1vNRFSd.hykDcAq(str);
        }
        if (str2 != null) {
            n1vNRFSd.tV9jQB5(str2);
        }
        if (num != null) {
            n1vNRFSd.iqeJCB(num.intValue());
        }
        if (str3 != null) {
            n1vNRFSd.pIeOLUO0(str3);
        }
        if (str4 != null) {
            n1vNRFSd.cNOKsX(str4);
        }
        if (str5 != null) {
            n1vNRFSd.u4hrVG5i(str5);
        }
        if (num2 != null) {
            n1vNRFSd.aB0u11(num2.intValue());
        }
        if (num3 != null) {
            n1vNRFSd.sgCXktTD(num3.intValue());
        }
        if (str6 != null) {
            n1vNRFSd.pfHToxF(str6);
        }
        if (num4 != null) {
            n1vNRFSd.r5PETn(num4.intValue());
        }
        if (num5 != null) {
            n1vNRFSd.pe41HzYS(num5.intValue());
        }
        if (l10 != null) {
            n1vNRFSd.tF6en9aP(l10.longValue());
        }
        n1vNRFSd.vBYu1("NETWORK_INTERNAL");
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    public static final Unit zPJpxWz(VVpVRy vVpVRy, Function1 function1, Map headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        String str = vVpVRy.eszJ2B0a;
        Objects.toString(headers);
        function1.invoke(headers);
        return Unit.INSTANCE;
    }

    public final void dUI84(String payload, String str, String str2, Map requestHeaders, String str3, String str4, final Function1 requestSigned) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        Intrinsics.checkNotNullParameter(requestSigned, "requestSigned");
        XR9Xco.eszJ2B0a("getRequestSigned ENTRY (network hook)");
        XR9Xco.eLbhX59K("getRequestSigned url=" + str + " method=" + str2 + " " + XR9Xco.osx7Pl0E("payload", payload) + " " + XR9Xco.osx7Pl0E(E2EEnvelopeEncryptor.INNER_NONCE_KEY, str3) + " timestamp=" + str4 + " headerCount=" + requestHeaders.size() + " headerKeys=" + requestHeaders.keySet());
        payload.length();
        requestHeaders.size();
        Jg4Z0Io9.m7KrVcu(new Jg4Z0Io9.N1vNRFSd(payload, requestHeaders, str, str2, str3, str4, null, null, null, 448, null), Jg4Z0Io9.sgXstV(), new Function1() { // from class: net.one97.paytm.network.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VVpVRy.oZ7qYn(this.njNibPNp, requestSigned, (Jg4Z0Io9.XbU7b) obj);
            }
        });
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public String decryptE2EResponse(Context context, long j10, String ct2, String iv, String at2) {
        byte[] bArrAXYSYCVY;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ct2, "ct");
        Intrinsics.checkNotNullParameter(iv, "iv");
        Intrinsics.checkNotNullParameter(at2, "at");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            bArrAXYSYCVY = p585t5.XbU7b.eszJ2B0a.aXYSYCVY(j10, ct2, iv, at2);
        } catch (Throwable th2) {
            th2.getMessage();
            bArrAXYSYCVY = null;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (bArrAXYSYCVY != null) {
            net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY("E2E_Enc_D", "", "", "", 0, jElapsedRealtime2);
            return new String(bArrAXYSYCVY, Charsets.UTF_8);
        }
        net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY("E2E_Dec_Err", "", "", "", p585t5.XbU7b.eszJ2B0a.osx7Pl0E(), jElapsedRealtime2);
        return null;
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public E2EWire encryptE2EBody(Context context, CJRCommonNetworkCall.VerticalId audience, byte[] innerBytes, String nonce) {
        t5.XbU7b.MY3jR mY3jRELbhX59K;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(audience, "audience");
        Intrinsics.checkNotNullParameter(innerBytes, "innerBytes");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            mY3jRELbhX59K = p585t5.XbU7b.eszJ2B0a.eLbhX59K(audience.name(), innerBytes, nonce);
        } catch (Throwable th2) {
            th2.getMessage();
            mY3jRELbhX59K = null;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (mY3jRELbhX59K != null) {
            net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY("E2E_Enc_S", "", "", "", 0, jElapsedRealtime2);
            return new E2EWire(mY3jRELbhX59K.osx7Pl0E(), mY3jRELbhX59K.zDWsfFRp(), mY3jRELbhX59K.ivfTYNl(), mY3jRELbhX59K.aXYSYCVY(), mY3jRELbhX59K.eszJ2B0a(), mY3jRELbhX59K.dUI84(), mY3jRELbhX59K.eLbhX59K());
        }
        p585t5.XbU7b xbU7b = p585t5.XbU7b.eszJ2B0a;
        int iOsx7Pl0E = xbU7b.osx7Pl0E();
        net.one97.paytm.integrity.MY3jR.eszJ2B0a.aXYSYCVY("E2E_Enc_Err", iOsx7Pl0E == 12 ? xbU7b.zDWsfFRp() : "", "", "", iOsx7Pl0E, jElapsedRealtime2);
        return null;
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public void getAppIntegrityHeaders(Context context, String reqBodyHash, Function1 integrityHeader) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reqBodyHash, "reqBodyHash");
        Intrinsics.checkNotNullParameter(integrityHeader, "integrityHeader");
        net.one97.paytm.integrity.HicDZW.eszJ2B0a.mTWLV(context, reqBodyHash, integrityHeader);
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public boolean getAppTemperVerdict(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p585t5.JQAVH.eszJ2B0a.ivfTYNl(context);
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public void getAtsHeader(Context context, String nonce, long j10, final Function1 onAtsToken) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(onAtsToken, "onAtsToken");
        nonce.length();
        net.one97.paytm.integrity.HicDZW.eszJ2B0a.oZ7qYn(nonce, j10, new Function1() { // from class: net.one97.paytm.network.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VVpVRy.osx7Pl0E(this.njNibPNp, onAtsToken, (String) obj);
            }
        });
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public List getAuthIntegrityData(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p585t5.JQAVH.eszJ2B0a.yxejkub(context);
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public boolean getCloneEnvironmentVerdict(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p585t5.JQAVH.eszJ2B0a.osx7Pl0E(context);
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public Boolean getDeviceBindingStatus() {
        if (CJRJarvisApplication.INSTANCE.aXYSYCVY().isAppLaunching()) {
            return null;
        }
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        String value = CJRCommonNetworkCall.VerticalId.NETWORK_INTERNAL.value;
        Intrinsics.checkNotNullExpressionValue(value, "value");
        return Boolean.valueOf(Gyx10a.bsO5Vo(gyx10a, value, false, 2, null));
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public String getDeviceFingerPrint(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (String) p585t5.JQAVH.eszJ2B0a.oZ7qYn(context, PBIDGenerator.INSTANCE.aXYSYCVY()).getSecond();
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public boolean getGTMBool(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mK94T(key, z10);
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public int getInstallSourceValue(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p497q7.MY3jR.eszJ2B0a.aXYSYCVY(context);
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public int getIntegrityLevel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p585t5.JQAVH.eszJ2B0a.rjljd6i(context);
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public int getIntegritySource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p585t5.JQAVH.eszJ2B0a.dUI84(context);
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public Pair getLocation(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p585t5.JQAVH.eszJ2B0a.uTIfLNK0(context);
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public int getMinCoresReqForBrotli() {
        return GTMLoader.pGHyP().pIeOLUO0("minCoreReqForBrotli", 0);
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public String getSealedDeviceFingerprint(Context context, byte[] requestBody) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        try {
            return D5.MY3jR.eszJ2B0a(context, PBIDGenerator.INSTANCE.aXYSYCVY(), MessageDigest.getInstance("SHA-256").digest(requestBody));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public long getTrueTimeMillis() {
        try {
            ZQB7k zQB7k = ZQB7k.eszJ2B0a;
            return zQB7k.uYRSwDm() ? zQB7k.ivfTYNl() : System.currentTimeMillis();
        } catch (Throwable th2) {
            th2.getMessage();
            return System.currentTimeMillis();
        }
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public void getZrtHeaders(Context context, String nonce, final Function1 zrtHeaders) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(zrtHeaders, "zrtHeaders");
        nonce.length();
        net.one97.paytm.integrity.HicDZW.eszJ2B0a.eImdmIyv(nonce, new Function1() { // from class: net.one97.paytm.network.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VVpVRy.zPJpxWz(this.njNibPNp, zrtHeaders, (Map) obj);
            }
        });
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public boolean isCallActive(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p585t5.JQAVH.eszJ2B0a.mTWLV(context);
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public void logHawkEyeEvent(final String str, final String str2, final Integer num, final String str3, final String str4, final String str5, final Integer num2, final Integer num3, final Integer num4, final String str6, final Integer num5, final Long l10) {
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.network.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                VVpVRy.qLLw0g(str, str2, num, str3, str4, str5, num3, num4, str6, num5, num2, l10);
            }
        });
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public void logSignalEvent(Context context, String category, String action, String label, String label2, String label3, String transactionId, String value, String screenName, String verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(label2, "label2");
        Intrinsics.checkNotNullParameter(label3, "label3");
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Pair pair = TuplesKt.to("event_category", category);
        Pair pair2 = TuplesKt.to("event_action", action);
        Pair pair3 = TuplesKt.to("event_label", label);
        Pair pair4 = TuplesKt.to("event_label2", label2);
        Pair pair5 = TuplesKt.to("event_label3", label3);
        Pair pair6 = TuplesKt.to("event_value", value);
        Pair pair7 = TuplesKt.to(Ac.RFQ3AA8.GTM_EVENT_ACTION_TRANSACTION_ID, value);
        Pair pair8 = TuplesKt.to("screenName", screenName);
        String lowerCase = "VERTICAL_NAME".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        net.one97.paytm.gtm.LNd998w.g6RGH0(MapsKt.hashMapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, TuplesKt.to(lowerCase, verticalId), TuplesKt.to(GAUtil.EVENT, "custom_event")), "custom_event", false, true, false);
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public void networkQueueInitialised() {
        NetworkModule.setUserAgent(S9Hj6Bxi.eszJ2B0a.zDWsfFRp(CJRJarvisApplication.INSTANCE.aXYSYCVY()));
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public void releaseE2ESession(long j10) {
        p585t5.XbU7b.eszJ2B0a.oZ7qYn(j10);
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public void resetUserAgent() {
        NetworkModule.setUserAgent(S9Hj6Bxi.eszJ2B0a.zDWsfFRp(CJRJarvisApplication.INSTANCE.aXYSYCVY()));
    }

    public final String rjljd6i() {
        return this.eszJ2B0a;
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public void sendFileDownloadEvent(EventType eventType, String str, String str2, Integer num) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public void signIt(Context context, String nonce, String bodyHash, long j10, String httpMethod, String servicePath, Map headersToSign, final Function1 onSignedHeaders) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(bodyHash, "bodyHash");
        Intrinsics.checkNotNullParameter(httpMethod, "httpMethod");
        Intrinsics.checkNotNullParameter(servicePath, "servicePath");
        Intrinsics.checkNotNullParameter(headersToSign, "headersToSign");
        Intrinsics.checkNotNullParameter(onSignedHeaders, "onSignedHeaders");
        Objects.toString(headersToSign.keySet());
        dUI84(bodyHash, servicePath, httpMethod, headersToSign, nonce, String.valueOf(j10), new Function1() { // from class: net.one97.paytm.network.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VVpVRy.q1ORKN(this.njNibPNp, onSignedHeaders, (Map) obj);
            }
        });
    }

    @Override // com.paytm.network.NetworkModuleProvider
    public void updateSSLPins() {
        CJRJarvisApplication.INSTANCE.aXYSYCVY().getAppManager().eTQUrp(true, new MY3jR());
    }
}
