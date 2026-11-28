package net.one97.paytm.phoenix.plugin;

import android.content.Context;
import android.net.TrafficStats;
import androidx.fragment.app.FragmentActivity;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixHttpProvider;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AWBQ0Hz extends N1vNRFSd {
    public MY3jR gmzPK;
    public OkHttpClient xINpNt2d = new OkHttpClient();
    public Context zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements PhoenixHttpProvider.PhoenixHttpResponseListener {
        public final /* synthetic */ Si.RFQ3AA8 aXYSYCVY;

        public AAnYcst(Si.RFQ3AA8 rfq3aa8) {
            this.aXYSYCVY = rfq3aa8;
        }

        @Override // net.one97.paytm.phoenix.provider.PhoenixHttpProvider.PhoenixHttpResponseListener
        public void onResponse(int i10, String statusMessage, String str, HashMap map) {
            byte[] bytes;
            String strEszJ2B0a;
            Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
            AWBQ0Hz.this.d3penA(new MY3jR(i10, statusMessage, str, map));
            Si.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            MY3jR mY3jRCeTXybVl = AWBQ0Hz.this.ceTXybVl();
            Integer numValueOf = mY3jRCeTXybVl != null ? Integer.valueOf(mY3jRCeTXybVl.eLbhX59K()) : null;
            MY3jR mY3jRCeTXybVl2 = AWBQ0Hz.this.ceTXybVl();
            String strZDWsfFRp = mY3jRCeTXybVl2 != null ? mY3jRCeTXybVl2.zDWsfFRp() : null;
            MY3jR mY3jRCeTXybVl3 = AWBQ0Hz.this.ceTXybVl();
            if (mY3jRCeTXybVl3 == null || (strEszJ2B0a = mY3jRCeTXybVl3.eszJ2B0a()) == null) {
                bytes = null;
            } else {
                bytes = strEszJ2B0a.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            }
            MY3jR mY3jRCeTXybVl4 = AWBQ0Hz.this.ceTXybVl();
            rfq3aa8.eszJ2B0a(new Wi.AAnYcst(numValueOf, strZDWsfFRp, bytes, mY3jRCeTXybVl4 != null ? mY3jRCeTXybVl4.aXYSYCVY() : null));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public String eLbhX59K;
        public final int eszJ2B0a;
        public HashMap zDWsfFRp;

        public MY3jR(int i10, String str, String str2, HashMap map) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
            this.zDWsfFRp = map;
        }

        public final HashMap aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final int eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp);
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
            String str = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eLbhX59K;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            HashMap map = this.zDWsfFRp;
            return iHashCode3 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "PhoenixHTTPResponse(statusCode=" + this.eszJ2B0a + ", statusMessage=" + this.aXYSYCVY + ", data=" + this.eLbhX59K + ", map=" + this.zDWsfFRp + ")";
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    public final MY3jR ceTXybVl() {
        return this.gmzPK;
    }

    public final void d3penA(MY3jR mY3jR) {
        this.gmzPK = mY3jR;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // net.one97.paytm.phoenix.plugin.N1vNRFSd
    public String eTQUrp(Wi.MY3jR mY3jR, Si.RFQ3AA8 onHttpCallResponse, Map map) throws IOException {
        String lowerCase;
        Map linkedHashMap;
        Intrinsics.checkNotNullParameter(onHttpCallResponse, "onHttpCallResponse");
        String lowerCase2 = null;
        if (mY3jR == null) {
            return null;
        }
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixHttpProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixHttpProvider phoenixHttpProvider = (PhoenixHttpProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixHttpProvider != null) {
            Iterator<String> itKeys = mY3jR.aXYSYCVY().keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    Object objOpt = mY3jR.aXYSYCVY().opt(next);
                    Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) objOpt;
                    Map mapELbhX59K = mY3jR.eLbhX59K();
                    if (mapELbhX59K != null) {
                        mapELbhX59K.put(next, str);
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (JSONException e10) {
                    net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixDefaultHttpRequestPlugin", "http request exception: {" + e10.getMessage());
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            String strIvfTYNl = mY3jR.ivfTYNl();
            String strEszJ2B0a = mY3jR.eszJ2B0a();
            Map<String, String> mapELbhX59K2 = mY3jR.eLbhX59K();
            String strZDWsfFRp = mY3jR.zDWsfFRp();
            if (strZDWsfFRp != null) {
                lowerCase2 = strZDWsfFRp.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            }
            return phoenixHttpProvider.performRequest(strIvfTYNl, strEszJ2B0a, mapELbhX59K2, lowerCase2, this.zYD7SXW6, new AAnYcst(onHttpCallResponse), map);
        }
        TrafficStats.setThreadStatsTag(1000);
        Request.Builder builder = new Request.Builder();
        String strIvfTYNl2 = mY3jR.ivfTYNl();
        if (strIvfTYNl2 == null) {
            strIvfTYNl2 = "";
        }
        Request.Builder builderUrl = builder.url(strIvfTYNl2);
        String strZDWsfFRp2 = mY3jR.zDWsfFRp();
        if (strZDWsfFRp2 != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            lowerCase = strZDWsfFRp2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case -1335458389:
                    if (lowerCase.equals(SFConstants.DELETE_ITEM)) {
                        RequestBody.Companion companion = RequestBody.INSTANCE;
                        String strEszJ2B0a2 = mY3jR.eszJ2B0a();
                        builderUrl.delete(companion.create((MediaType) null, strEszJ2B0a2 != null ? strEszJ2B0a2 : ""));
                    }
                    break;
                case 102230:
                    if (lowerCase.equals(CJRConstants.KEY_ACTION_GET)) {
                        builderUrl.get();
                    }
                    break;
                case 111375:
                    if (lowerCase.equals("put")) {
                        RequestBody.Companion companion2 = RequestBody.INSTANCE;
                        String strEszJ2B0a3 = mY3jR.eszJ2B0a();
                        builderUrl.put(companion2.create((MediaType) null, strEszJ2B0a3 != null ? strEszJ2B0a3 : ""));
                    }
                    break;
                case 3198432:
                    if (lowerCase.equals(ScanNPayPaymentsConstants.HEAD)) {
                        builderUrl.head();
                    }
                    break;
                case 3446944:
                    if (lowerCase.equals("post")) {
                        RequestBody.Companion companion3 = RequestBody.INSTANCE;
                        String strEszJ2B0a4 = mY3jR.eszJ2B0a();
                        builderUrl.post(companion3.create((MediaType) null, strEszJ2B0a4 != null ? strEszJ2B0a4 : ""));
                    }
                    break;
                case 106438728:
                    if (lowerCase.equals("patch")) {
                        RequestBody.Companion companion4 = RequestBody.INSTANCE;
                        String strEszJ2B0a5 = mY3jR.eszJ2B0a();
                        builderUrl.patch(companion4.create((MediaType) null, strEszJ2B0a5 != null ? strEszJ2B0a5 : ""));
                    }
                    break;
            }
        }
        Map mapELbhX59K3 = mY3jR.eLbhX59K();
        if (mapELbhX59K3 == null || (linkedHashMap = MapsKt.toMutableMap(mapELbhX59K3)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        Map map2 = linkedHashMap;
        Iterator<String> itKeys2 = mY3jR.aXYSYCVY().keys();
        while (itKeys2.hasNext()) {
            String next2 = itKeys2.next();
            try {
                Object objOpt2 = mY3jR.aXYSYCVY().opt(next2);
                Intrinsics.checkNotNull(objOpt2, "null cannot be cast to non-null type kotlin.String");
                map2.put(next2, (String) objOpt2);
            } catch (JSONException e11) {
                net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixDefaultHttpRequestPlugin", "http request exception: {" + e11.getMessage());
            }
        }
        for (Map.Entry entry : map2.entrySet()) {
            String str2 = (String) entry.getValue();
            if (str2 != null) {
                builderUrl.addHeader((String) entry.getKey(), str2);
            }
        }
        Request requestBuild = builderUrl.build();
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.ivfTYNl("PhoenixDefaultHttpRequestPlugin", "http request " + requestBuild);
        Response responseExecute = FirebasePerfOkHttpClient.execute(this.xINpNt2d.newCall(requestBuild));
        try {
            Integer numValueOf = Integer.valueOf(responseExecute.code());
            String strMessage = responseExecute.message();
            ResponseBody responseBodyBody = responseExecute.body();
            onHttpCallResponse.eszJ2B0a(new Wi.AAnYcst(numValueOf, strMessage, responseBodyBody != null ? responseBodyBody.bytes() : null, responseExecute.headers().toMultimap()));
            Unit unit3 = Unit.INSTANCE;
            CloseableKt.closeFinally(responseExecute, null);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(responseExecute, th2);
                throw th3;
            }
        }
    }

    @Override // net.one97.paytm.phoenix.plugin.N1vNRFSd, net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity != null) {
            this.zYD7SXW6 = containerActivity.getApplicationContext();
        }
        return super.handleEvent(event, bridgeContext);
    }
}
