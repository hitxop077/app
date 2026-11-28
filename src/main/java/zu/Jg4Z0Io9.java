package zu;

import android.content.Context;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.google.gson.Gson;
import klo.yui.bnm.NativeInteractor;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonRequest;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonResponse;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.DoAffirmationResponse;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.HandShakeResponse;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.I4CCheckResponse;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.PlayIntegrityResponse;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.RefreshToken;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.RulesConfigResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Jg4Z0Io9 {
    public static RequestQueue aXYSYCVY;
    public static Context eLbhX59K;
    public static final Jg4Z0Io9 eszJ2B0a = new Jg4Z0Io9();

    static {
        new DefaultRetryPolicy(600000, 0, 1.0f);
    }

    public static void aXYSYCVY(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
        RequestQueue requestQueue = aXYSYCVY;
        if (requestQueue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
            requestQueue = null;
        }
        String str = NativeInteractor.INSTANCE.getBaseUrl() + "api/updatecustRefid";
        String json = new Gson().toJson(commonRequest);
        Intrinsics.checkNotNull(json);
        requestQueue.add(new LksRT6(str, CommonResponse.class, json, responseListener, errorErrorListener));
    }

    public static void dUI84(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
        RequestQueue requestQueue = aXYSYCVY;
        if (requestQueue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
            requestQueue = null;
        }
        String str = NativeInteractor.INSTANCE.getBaseUrl() + "analytics/signallogs";
        String json = new Gson().toJson(commonRequest);
        Intrinsics.checkNotNull(json);
        requestQueue.add(new LksRT6(str, CommonResponse.class, json, responseListener, errorErrorListener));
    }

    public static void eLbhX59K(Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
        RequestQueue requestQueue = aXYSYCVY;
        if (requestQueue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
            requestQueue = null;
        }
        requestQueue.add(new LksRT6(NativeInteractor.INSTANCE.getBaseUrl() + "statuscheck", HandShakeResponse.class, "", responseListener, errorErrorListener));
    }

    public static void eszJ2B0a(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
        RequestQueue requestQueue = aXYSYCVY;
        if (requestQueue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
            requestQueue = null;
        }
        String str = NativeInteractor.INSTANCE.getBaseUrl() + "handshake";
        String json = new Gson().toJson(commonRequest);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        requestQueue.add(new LksRT6(str, HandShakeResponse.class, json, responseListener, errorErrorListener));
    }

    public static void ivfTYNl(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
        RequestQueue requestQueue = aXYSYCVY;
        if (requestQueue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
            requestQueue = null;
        }
        String str = NativeInteractor.INSTANCE.getBaseUrl() + "api/updateBlacklisting";
        String json = new Gson().toJson(commonRequest);
        Intrinsics.checkNotNull(json);
        requestQueue.add(new LksRT6(str, CommonResponse.class, json, responseListener, errorErrorListener));
    }

    public static void mTWLV(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
        RequestQueue requestQueue = aXYSYCVY;
        if (requestQueue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
            requestQueue = null;
        }
        NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
        String str = nativeInteractor.getBaseUrl() + nativeInteractor.analyticsEndpoint();
        String json = new Gson().toJson(commonRequest);
        Intrinsics.checkNotNull(json);
        requestQueue.add(new LksRT6(str, HandShakeResponse.class, json, responseListener, errorErrorListener));
    }

    public static void oZ7qYn(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
        RequestQueue requestQueue = aXYSYCVY;
        if (requestQueue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
            requestQueue = null;
        }
        String str = NativeInteractor.INSTANCE.getBaseUrl() + "devprops";
        String json = new Gson().toJson(commonRequest);
        Intrinsics.checkNotNull(json);
        requestQueue.add(new LksRT6(str, CommonResponse.class, json, responseListener, errorErrorListener));
    }

    public static void osx7Pl0E(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
        RequestQueue requestQueue = aXYSYCVY;
        if (requestQueue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
            requestQueue = null;
        }
        String str = NativeInteractor.INSTANCE.getBaseUrl() + "doAffirmation";
        String json = new Gson().toJson(commonRequest);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        requestQueue.add(new LksRT6(str, DoAffirmationResponse.class, json, responseListener, errorErrorListener));
    }

    public static void qLLw0g(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
        RequestQueue requestQueue = aXYSYCVY;
        if (requestQueue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
            requestQueue = null;
        }
        String str = NativeInteractor.INSTANCE.getBaseUrl() + "api/skipalert";
        String json = new Gson().toJson(commonRequest);
        Intrinsics.checkNotNull(json);
        requestQueue.add(new LksRT6(str, RulesConfigResponse.class, json, responseListener, errorErrorListener));
    }

    public static void rjljd6i(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        Intrinsics.checkNotNullParameter(commonRequest, "commonRequest");
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
        RequestQueue requestQueue = aXYSYCVY;
        if (requestQueue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
            requestQueue = null;
        }
        String str = NativeInteractor.INSTANCE.getBaseUrl() + FtzTzIH2.eszJ2B0a;
        String json = new Gson().toJson(commonRequest);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        requestQueue.add(new LksRT6(str, RefreshToken.class, json, responseListener, errorErrorListener));
    }

    public static void uTIfLNK0(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
        Context context = eLbhX59K;
        Intrinsics.checkNotNull(context);
        RequestQueue requestQueueRJCQt16 = CPitRVD.rJCQt16(context);
        Intrinsics.checkNotNull(requestQueueRJCQt16);
        String str = NativeInteractor.INSTANCE.getBaseUrl() + "fetchserverconfig";
        String json = new Gson().toJson(commonRequest);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        requestQueueRJCQt16.add(new LksRT6(str, HandShakeResponse.class, json, responseListener, errorErrorListener));
    }

    public static void yxejkub(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
        RequestQueue requestQueue = aXYSYCVY;
        if (requestQueue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
            requestQueue = null;
        }
        String str = NativeInteractor.INSTANCE.getBaseUrl() + "api/v2/harmfulListAPI";
        String json = new Gson().toJson(commonRequest);
        Intrinsics.checkNotNull(json);
        requestQueue.add(new LksRT6(str, I4CCheckResponse.class, json, responseListener, errorErrorListener));
    }

    public static void zDWsfFRp(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
        RequestQueue requestQueue = aXYSYCVY;
        if (requestQueue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
            requestQueue = null;
        }
        String str = NativeInteractor.INSTANCE.getBaseUrl() + "validatedevice";
        String json = new Gson().toJson(commonRequest);
        Intrinsics.checkNotNull(json);
        requestQueue.add(new LksRT6(str, PlayIntegrityResponse.class, json, responseListener, errorErrorListener));
    }

    public static void zPJpxWz(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
        RequestQueue requestQueue = aXYSYCVY;
        if (requestQueue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
            requestQueue = null;
        }
        String str = NativeInteractor.INSTANCE.getBaseUrl() + "api/rulesconfig";
        String json = new Gson().toJson(commonRequest);
        Intrinsics.checkNotNull(json);
        requestQueue.add(new LksRT6(str, RulesConfigResponse.class, json, responseListener, errorErrorListener));
    }

    public final synchronized void q1ORKN(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        try {
            Intrinsics.checkNotNullParameter(responseListener, "responseListener");
            Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
            RequestQueue requestQueue = aXYSYCVY;
            if (requestQueue == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
                requestQueue = null;
            }
            String str = NativeInteractor.INSTANCE.getBaseUrl() + "api/rulesresult";
            String json = new Gson().toJson(commonRequest);
            Intrinsics.checkNotNull(json);
            requestQueue.add(new LksRT6(str, CommonResponse.class, json, responseListener, errorErrorListener));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void uYRSwDm(CommonRequest commonRequest, Response.Listener responseListener, Response.ErrorListener errorErrorListener) {
        try {
            Intrinsics.checkNotNullParameter(responseListener, "responseListener");
            Intrinsics.checkNotNullParameter(errorErrorListener, "errorErrorListener");
            RequestQueue requestQueue = aXYSYCVY;
            if (requestQueue == null) {
                Intrinsics.throwUninitializedPropertyAccessException("requestQueue");
                requestQueue = null;
            }
            String str = NativeInteractor.INSTANCE.getBaseUrl() + "api/rulesresultnew";
            String json = new Gson().toJson(commonRequest);
            Intrinsics.checkNotNull(json);
            requestQueue.add(new LksRT6(str, CommonResponse.class, json, responseListener, errorErrorListener));
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
