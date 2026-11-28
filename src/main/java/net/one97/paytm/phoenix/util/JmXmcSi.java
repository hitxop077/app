package net.one97.paytm.phoenix.util;

import android.content.Context;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.provider.NetworkRequestProvider;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JmXmcSi {
    public static final String aXYSYCVY;
    public static final JmXmcSi eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements NetworkRequestProvider.NetworkRequestResponseListener {
        public final /* synthetic */ Si.LNd998w eszJ2B0a;

        public AAnYcst(Si.LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w;
        }

        @Override // net.one97.paytm.phoenix.provider.NetworkRequestProvider.NetworkRequestResponseListener
        public void onErrorResponse(int i10, String statusMessage, String str) {
            Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            String str2 = JmXmcSi.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ycaGN.eszJ2B0a(str2, String.valueOf(str));
            this.eszJ2B0a.aXYSYCVY(new Wi.RFQ3AA8(i10, statusMessage, str));
        }

        @Override // net.one97.paytm.phoenix.provider.NetworkRequestProvider.NetworkRequestResponseListener
        public void onResponse(int i10, String statusMessage, String str) {
            Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            String str2 = JmXmcSi.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ycaGN.eszJ2B0a(str2, String.valueOf(str));
            this.eszJ2B0a.eszJ2B0a(new Wi.RFQ3AA8(i10, statusMessage, str));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements NetworkRequestProvider.NetworkRequestResponseListener {
        public final /* synthetic */ Si.LNd998w eszJ2B0a;

        public MY3jR(Si.LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w;
        }

        @Override // net.one97.paytm.phoenix.provider.NetworkRequestProvider.NetworkRequestResponseListener
        public void onErrorResponse(int i10, String statusMessage, String str) {
            Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            String str2 = JmXmcSi.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ycaGN.eszJ2B0a(str2, String.valueOf(str));
            this.eszJ2B0a.aXYSYCVY(new Wi.RFQ3AA8(i10, statusMessage, str));
        }

        @Override // net.one97.paytm.phoenix.provider.NetworkRequestProvider.NetworkRequestResponseListener
        public void onResponse(int i10, String statusMessage, String str) {
            Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            String str2 = JmXmcSi.aXYSYCVY;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
            ycaGN.eszJ2B0a(str2, String.valueOf(str));
            this.eszJ2B0a.eszJ2B0a(new Wi.RFQ3AA8(i10, statusMessage, str));
        }
    }

    static {
        JmXmcSi jmXmcSi = new JmXmcSi();
        eszJ2B0a = jmXmcSi;
        aXYSYCVY = jmXmcSi.getClass().getSimpleName();
    }

    public final void aXYSYCVY(String url, JSONObject req_body_obj, String methodType, Map map, Context context, Si.LNd998w response, HashMap paramsMap, Boolean bool) throws IOException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(req_body_obj, "req_body_obj");
        Intrinsics.checkNotNullParameter(methodType, "methodType");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        if (bool != null) {
            if (!bool.booleanValue()) {
                new BgOcqi().eszJ2B0a(url, req_body_obj, methodType, map, new AAnYcst(response));
                return;
            }
            if (map != null) {
            }
            Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            String name = NetworkRequestProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            NetworkRequestProvider networkRequestProvider = (NetworkRequestProvider) jqavhAXYSYCVY.eszJ2B0a(name);
            if (networkRequestProvider != null) {
                networkRequestProvider.networkRequest(url, context, map, methodType, req_body_obj, new MY3jR(response), paramsMap);
            }
        }
    }
}
