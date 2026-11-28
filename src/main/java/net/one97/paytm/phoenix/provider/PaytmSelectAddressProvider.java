package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import android.content.Intent;
import com.android.volley.toolbox.HttpClientStack;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.CJRAppUtility;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Observable;
import java.util.Observer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.oauth.utils.AL02fFI;
import net.one97.paytm.oauth.utils.O0DWnU;
import net.one97.paytm.phoenix.util.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJO\u0010\u0013\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JG\u0010\u0019\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PaytmSelectAddressProvider;", "Lnet/one97/paytm/phoenix/provider/PhoenixSelectAddressProvider;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "requestType", "url", "Lnet/one97/paytm/phoenix/provider/PhoenixSelectAddressProvider$PhoenixSelectAddressResponseListener;", "mListener", "requestBody", "", "makeAddressBridgeRequest", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/phoenix/provider/PhoenixSelectAddressProvider$PhoenixSelectAddressResponseListener;Ljava/lang/String;)V", "LOi/AAnYcst;", "phoenixObservableHandler", "LNi/MY3jR;", "activityRequestResult", "openLoginFlow", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/phoenix/provider/PhoenixSelectAddressProvider$PhoenixSelectAddressResponseListener;Ljava/lang/String;LOi/AAnYcst;LNi/MY3jR;)V", "method", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "getRequestType", "(Ljava/lang/String;)Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "getAddress", "(Landroid/app/Activity;Ljava/lang/String;Lnet/one97/paytm/phoenix/provider/PhoenixSelectAddressProvider$PhoenixSelectAddressResponseListener;Ljava/lang/String;LOi/AAnYcst;LNi/MY3jR;)V", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmSelectAddressProvider implements PhoenixSelectAddressProvider {
    public static final int $stable = 0;

    private final CJRCommonNetworkCall.MethodType getRequestType(String method) {
        if (StringsKt.equals(method, "GET", true)) {
            return CJRCommonNetworkCall.MethodType.GET;
        }
        if (StringsKt.equals(method, "POST", true)) {
            return CJRCommonNetworkCall.MethodType.POST;
        }
        if (StringsKt.equals(method, "PUT", true)) {
            return CJRCommonNetworkCall.MethodType.PUT;
        }
        if (StringsKt.equals(method, "DELETE", true)) {
            return CJRCommonNetworkCall.MethodType.DELETE;
        }
        if (StringsKt.equals(method, "HEAD", true)) {
            return CJRCommonNetworkCall.MethodType.HEAD;
        }
        if (StringsKt.equals(method, "OPTIONS", true)) {
            return CJRCommonNetworkCall.MethodType.OPTIONS;
        }
        if (StringsKt.equals(method, "TRACE", true)) {
            return CJRCommonNetworkCall.MethodType.TRACE;
        }
        if (StringsKt.equals(method, HttpClientStack.HttpPatch.METHOD_NAME, true)) {
            return CJRCommonNetworkCall.MethodType.PATCH;
        }
        return null;
    }

    private final void makeAddressBridgeRequest(Activity activity, String requestType, String url, final PhoenixSelectAddressProvider.PhoenixSelectAddressResponseListener mListener, String requestBody) {
        HashMap mapEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        mapEszJ2B0a.put("session_token", p497q7.VVpVRy.zDWsfFRp(activity));
        CJRCommonNetworkCall.MethodType requestType2 = getRequestType(requestType);
        O0DWnU o0DWnU = O0DWnU.eszJ2B0a;
        String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(activity, url);
        Intrinsics.checkNotNullExpressionValue(strAXYSYCVY, "addAuthDefaultParams(...)");
        o0DWnU.aXYSYCVY(strAXYSYCVY, requestType, mapEszJ2B0a, requestBody);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("setDefaultParamsNeeded", Boolean.FALSE);
        linkedHashMap.put("timeOut", 0);
        linkedHashMap.put(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, CJRCommonNetworkCall.VerticalId.f809H5);
        linkedHashMap.put("skipSiteIdInUrl", Boolean.TRUE);
        ZTkvew3 zTkvew3 = new ZTkvew3();
        String strAXYSYCVY2 = p497q7.Lx1jI.aXYSYCVY(activity, url);
        PaytmCommonApiListener paytmCommonApiListener = new PaytmCommonApiListener() { // from class: net.one97.paytm.phoenix.provider.PaytmSelectAddressProvider$makeAddressBridgeRequest$request$1
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int code, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
                Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
                Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
                if (code == 410) {
                    mListener.onError("SessionExpiry");
                } else {
                    mListener.onError("ApiError");
                }
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel dataModel) {
                Intrinsics.checkNotNullParameter(dataModel, "dataModel");
                mListener.onResponse(((Vi.LNd998w) dataModel).getResponseRaw());
            }
        };
        Intrinsics.checkNotNull(mapEszJ2B0a, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String?>");
        CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = zTkvew3.eszJ2B0a(activity, strAXYSYCVY2, paytmCommonApiListener, TypeIntrinsics.asMutableMap(mapEszJ2B0a), null, requestType2, requestBody, new Vi.LNd998w(), CJRCommonNetworkCall.UserFacing.USER_FACING, linkedHashMap);
        if (cJRCommonNetworkCallEszJ2B0a != null) {
            cJRCommonNetworkCallEszJ2B0a.performNetworkRequest();
        }
    }

    private final void openLoginFlow(final Activity activity, final String requestType, final String url, final PhoenixSelectAddressProvider.PhoenixSelectAddressResponseListener mListener, final String requestBody, final Oi.AAnYcst phoenixObservableHandler, Ni.MY3jR activityRequestResult) {
        Observable observableZDWsfFRp;
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAuthProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAuthProvider phoenixAuthProvider = (PhoenixAuthProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAuthProvider == null) {
            mListener.onError("Forbidden");
            return;
        }
        Intent intentLogin = phoenixAuthProvider.login(activity, null);
        if (phoenixObservableHandler != null && (observableZDWsfFRp = phoenixObservableHandler.zDWsfFRp()) != null) {
            observableZDWsfFRp.addObserver(new Observer() { // from class: net.one97.paytm.phoenix.provider.HicDZW
                @Override // java.util.Observer
                public final void update(Observable observable, Object obj) {
                    PaytmSelectAddressProvider.openLoginFlow$lambda$3$lambda$1(this.eszJ2B0a, mListener, activity, requestType, url, requestBody, phoenixObservableHandler, observable, obj);
                }
            });
        }
        if (intentLogin == null || activityRequestResult == null) {
            return;
        }
        activityRequestResult.yxejkub(intentLogin, 567, "paytmLogin");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openLoginFlow$lambda$3$lambda$1(PaytmSelectAddressProvider paytmSelectAddressProvider, PhoenixSelectAddressProvider.PhoenixSelectAddressResponseListener phoenixSelectAddressResponseListener, Activity activity, String str, String str2, String str3, Oi.AAnYcst aAnYcst, Observable observable, Object obj) {
        Observable observableZDWsfFRp;
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            phoenixSelectAddressResponseListener.onError("AuthError");
        } else {
            paytmSelectAddressProvider.makeAddressBridgeRequest(activity, str, str2, phoenixSelectAddressResponseListener, str3);
        }
        if (aAnYcst == null || (observableZDWsfFRp = aAnYcst.zDWsfFRp()) == null) {
            return;
        }
        observableZDWsfFRp.deleteObservers();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixSelectAddressProvider
    public void getAddress(Activity activity, String requestType, PhoenixSelectAddressProvider.PhoenixSelectAddressResponseListener mListener, String requestBody, Oi.AAnYcst phoenixObservableHandler, Ni.MY3jR activityRequestResult) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        String strSupclA = GTMLoader.pGHyP().supclA();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(activity);
        if (strZDWsfFRp == null || strZDWsfFRp.length() == 0) {
            Intrinsics.checkNotNull(strSupclA);
            openLoginFlow(activity, requestType, strSupclA, mListener, requestBody, phoenixObservableHandler, activityRequestResult);
        } else if (!CJRAppUtility.isNetworkAvailable(activity)) {
            mListener.onError("ConnectionError");
        } else {
            Intrinsics.checkNotNull(strSupclA);
            makeAddressBridgeRequest(activity, requestType, strSupclA, mListener, requestBody);
        }
    }
}
