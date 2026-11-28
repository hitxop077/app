package zu;

import Z9.Ncz6mJ;
import com.android.volley.NetworkResponse;
import com.android.volley.NoConnectionError;
import com.android.volley.Response;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonRequest;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.RefreshToken;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import tf9n8a5.KPH7ZX6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class CWlPQz9u extends SuspendLambda implements Function2 {
    public final /* synthetic */ int ihueSqAL;
    public final /* synthetic */ BgOcqi yDLVZ;
    public final /* synthetic */ String zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CWlPQz9u(int i10, String str, BgOcqi bgOcqi, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = i10;
        this.zhrt = str;
        this.yDLVZ = bgOcqi;
    }

    public static final void ihueSqAL(BgOcqi bgOcqi, RefreshToken refreshToken) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, null, null, new B7jyquGm(refreshToken, bgOcqi, null), 3, null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CWlPQz9u(this.ihueSqAL, this.zhrt, this.yDLVZ, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CWlPQz9u) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            LogUtil.INSTANCE.getClass();
            int i10 = this.ihueSqAL;
            if (i10 == -3) {
                BgOcqi authListener = this.yDLVZ;
                Intrinsics.checkNotNullParameter(authListener, "authListener");
                Intrinsics.checkNotNullParameter("ID3", "from");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CWlPQz9u(1003, "ID3", authListener, null), 2, null);
            } else if (i10 != 1003) {
                BgOcqi authListener2 = this.yDLVZ;
                Intrinsics.checkNotNullParameter(authListener2, "authListener");
                Intrinsics.checkNotNullParameter("ID4", "from");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CWlPQz9u(1003, "ID4", authListener2, null), 2, null);
            } else {
                try {
                    CommonRequest commonRequest = new CommonRequest();
                    commonRequest.setJwtRequest(MkXy0K3.eLbhX59K != null ? MkXy0K3.eLbhX59K() : null);
                    ArrayList arrayList = N5ObrQe.yEAdAh;
                    arrayList.add(this.zhrt);
                    String str = N5ObrQe.ocNj + "|Token-C" + Ncz6mJ.aNB31q() + "|" + arrayList;
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    N5ObrQe.ocNj = str;
                    Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
                    final BgOcqi bgOcqi = this.yDLVZ;
                    Response.Listener listener = new Response.Listener() { // from class: zu.O0DWnU
                        @Override // com.android.volley.Response.Listener
                        public final void onResponse(Object obj2) {
                            CWlPQz9u.ihueSqAL(bgOcqi, (RefreshToken) obj2);
                        }
                    };
                    final BgOcqi bgOcqi2 = this.yDLVZ;
                    Jg4Z0Io9.rjljd6i(commonRequest, listener, new Response.ErrorListener() { // from class: zu.QLaNltKD
                        @Override // com.android.volley.Response.ErrorListener
                        public final void onErrorResponse(VolleyError volleyError) {
                            CWlPQz9u.ihueSqAL(bgOcqi2, volleyError);
                        }
                    });
                } catch (Exception e10) {
                    CPitRVD.zPJpxWz(false);
                    this.yDLVZ.aXYSYCVY(503, "fromToken:-" + e10);
                    LogUtil.INSTANCE.error("NetworkCallSingleton", "GET_JTOKEN" + e10, e10);
                } catch (UnsatisfiedLinkError e11) {
                    CPitRVD.zPJpxWz(false);
                    LogUtil logUtil = LogUtil.INSTANCE;
                    e11.toString();
                    logUtil.getClass();
                }
            }
        } catch (Exception e12) {
            this.yDLVZ.aXYSYCVY(503, "fromToken:-" + e12);
            LogUtil.INSTANCE.error("NetworkCallSingleton", "getToken" + e12, e12);
        } catch (UnsatisfiedLinkError e13) {
            LogUtil.error$default(LogUtil.INSTANCE, "NetworkCallSingleton", ">>>>>>>>>>>> JWTTest NDK: Error: " + e13, null, 4, null);
        }
        return Unit.INSTANCE;
    }

    public static final void ihueSqAL(final BgOcqi bgOcqi, VolleyError volleyError) {
        String localizedMessage;
        try {
            CPitRVD.zPJpxWz(false);
            LogUtil logUtil = LogUtil.INSTANCE;
            if (volleyError != null) {
                volleyError.toString();
            }
            logUtil.getClass();
            CPitRVD.rjljd6i(bgOcqi, volleyError);
            Z9.ANa7XE.egsKh(new Runnable() { // from class: zu.YcaGN
                @Override // java.lang.Runnable
                public final void run() {
                    CWlPQz9u.ihueSqAL(bgOcqi);
                }
            }, volleyError);
            if (volleyError != null && (localizedMessage = volleyError.getLocalizedMessage()) != null && !StringsKt.isBlank(localizedMessage) && volleyError.networkResponse != null) {
                logUtil.error("NetworkCallSingleton", "getToken error ==>>: " + volleyError, volleyError);
                int i10 = volleyError.networkResponse.statusCode;
                if (i10 == 500 || i10 == 503) {
                    String message = volleyError.getMessage();
                    String localizedMessage2 = volleyError.getLocalizedMessage();
                    String string = localizedMessage2 != null ? localizedMessage2.toString() : null;
                    NetworkResponse networkResponse = volleyError.networkResponse;
                    bgOcqi.aXYSYCVY(503, "fromToken:-" + message + "|" + string + "|" + (networkResponse != null ? Integer.valueOf(networkResponse.statusCode).toString() : null));
                    return;
                }
                if (!(volleyError instanceof NoConnectionError) && !(volleyError instanceof TimeoutError) && i10 != 503 && i10 != 404) {
                    if (i10 == 400) {
                        CPitRVD.oZ7qYn(bgOcqi);
                        return;
                    }
                    String message2 = volleyError.getMessage();
                    String localizedMessage3 = volleyError.getLocalizedMessage();
                    String string2 = localizedMessage3 != null ? localizedMessage3.toString() : null;
                    NetworkResponse networkResponse2 = volleyError.networkResponse;
                    bgOcqi.aXYSYCVY(503, "fromToken:-" + message2 + "|" + string2 + "|" + (networkResponse2 != null ? Integer.valueOf(networkResponse2.statusCode).toString() : null));
                    return;
                }
                String message3 = volleyError.getMessage();
                String localizedMessage4 = volleyError.getLocalizedMessage();
                String string3 = localizedMessage4 != null ? localizedMessage4.toString() : null;
                NetworkResponse networkResponse3 = volleyError.networkResponse;
                bgOcqi.aXYSYCVY(503, "fromToken:-" + message3 + "|" + string3 + "|" + (networkResponse3 != null ? Integer.valueOf(networkResponse3.statusCode).toString() : null));
                return;
            }
            bgOcqi.aXYSYCVY(503, "fromToken:-error msg is " + (volleyError != null ? volleyError.toString() : null));
        } catch (Exception e10) {
            CPitRVD.zPJpxWz(false);
            bgOcqi.aXYSYCVY(503, "fromToken:-" + e10);
            LogUtil.INSTANCE.error("NetworkCallSingleton", "GET_JTOKEN ErrorListener" + e10, e10);
        } catch (UnsatisfiedLinkError e11) {
            CPitRVD.zPJpxWz(false);
            LogUtil logUtil2 = LogUtil.INSTANCE;
            e11.toString();
            logUtil2.getClass();
        }
    }

    public static final void ihueSqAL(BgOcqi authListener) {
        int i10 = KPH7ZX6.dUI84;
        if (i10 < 2) {
            KPH7ZX6.dUI84 = i10 + 1;
            LogUtil logUtil = LogUtil.INSTANCE;
            String str = KPH7ZX6.eszJ2B0a;
            logUtil.getClass();
            Intrinsics.checkNotNullParameter(authListener, "authListener");
            Intrinsics.checkNotNullParameter("ID1", "from");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new CWlPQz9u(1003, "ID1", authListener, null), 2, null);
        }
    }
}
