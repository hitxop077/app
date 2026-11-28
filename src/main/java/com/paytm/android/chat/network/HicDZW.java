package com.paytm.android.chat.network;

import V2.Bv3FS;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class HicDZW extends CJRCommonNetworkCallBuilder {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public PaytmCommonApiListener aXYSYCVY;
    public String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public AAnYcst() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            PaytmCommonApiListener paytmCommonApiListener = HicDZW.this.aXYSYCVY;
            if (paytmCommonApiListener != null) {
                paytmCommonApiListener.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            Integer intOrNull;
            if (iJRPaytmDataModel instanceof Bv3FS) {
                Bv3FS bv3FS = (Bv3FS) iJRPaytmDataModel;
                if (bv3FS.getMSuccess() != null) {
                    Boolean mSuccess = bv3FS.getMSuccess();
                    if (mSuccess != null ? mSuccess.booleanValue() : false) {
                        PaytmCommonApiListener paytmCommonApiListener = HicDZW.this.aXYSYCVY;
                        if (paytmCommonApiListener != null) {
                            paytmCommonApiListener.onApiSuccess(iJRPaytmDataModel);
                            return;
                        }
                        return;
                    }
                    NetworkResponse networkResponse = bv3FS.getNetworkResponse();
                    Integer numValueOf = networkResponse != null ? Integer.valueOf(networkResponse.statusCode) : null;
                    String resultCode = bv3FS.getResultCode();
                    int iIntValue = (resultCode == null || (intOrNull = StringsKt.toIntOrNull(resultCode)) == null) ? -666 : intOrNull.intValue();
                    String mResultMessage = bv3FS.getMResultMessage();
                    if (mResultMessage == null) {
                        mResultMessage = "UNKNOWN";
                    }
                    PaytmCommonApiListener paytmCommonApiListener2 = HicDZW.this.aXYSYCVY;
                    if (paytmCommonApiListener2 != null) {
                        paytmCommonApiListener2.handleErrorCode(iIntValue, iJRPaytmDataModel, new NetworkCustomError(mResultMessage));
                    }
                    HicDZW.this.osx7Pl0E(numValueOf, Integer.valueOf(iIntValue), mResultMessage);
                    return;
                }
            }
            PaytmCommonApiListener paytmCommonApiListener3 = HicDZW.this.aXYSYCVY;
            if (paytmCommonApiListener3 != null) {
                paytmCommonApiListener3.onApiSuccess(iJRPaytmDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void eLbhX59K(MY3jR mY3jR, Context context, String str, IJRPaytmDataModel iJRPaytmDataModel, PaytmCommonApiListener paytmCommonApiListener, Map map, String str2, CJRCommonNetworkCall.UserFacing userFacing, int i10, Object obj) {
            if ((i10 & 16) != 0) {
                map = null;
            }
            mY3jR.aXYSYCVY(context, str, iJRPaytmDataModel, paytmCommonApiListener, map, str2, userFacing);
        }

        public final void aXYSYCVY(Context context, String url, IJRPaytmDataModel response, PaytmCommonApiListener listener, Map map, String screenName, CJRCommonNetworkCall.UserFacing userFacing) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(userFacing, "userFacing");
            Map<String, String> mapEszJ2B0a = eszJ2B0a(context);
            if (map != null) {
                mapEszJ2B0a.putAll(map);
            }
            HicDZW hicDZW = new HicDZW();
            hicDZW.setContext(context);
            hicDZW.setUrl(url);
            hicDZW.setUserFacing(userFacing);
            hicDZW.setScreenName(screenName);
            hicDZW.setVerticalId(CJRCommonNetworkCall.VerticalId.CHAT);
            hicDZW.setType(CJRCommonNetworkCall.MethodType.GET);
            hicDZW.setRequestBody(null);
            hicDZW.setForceReceiveUiThread(false);
            hicDZW.setRequestHeaders(mapEszJ2B0a);
            hicDZW.setPaytmCommonApiListener(listener);
            hicDZW.setModel(response);
            hicDZW.setDefaultParamsNeeded(true);
            hicDZW.setShouldSkipCache(true);
            hicDZW.setmEnableHeaderCaching(false);
            hicDZW.eszJ2B0a = hicDZW.build().performNetworkRequestWithId();
        }

        public final Map eszJ2B0a(Context context) {
            HashMap mapOsx7Pl0E = Lx1jI.osx7Pl0E(new HashMap(), context);
            Intrinsics.checkNotNullExpressionValue(mapOsx7Pl0E, "addSSOTokenInHeader(...)");
            return mapOsx7Pl0E;
        }

        public final boolean ivfTYNl(Map map) {
            String str;
            return StringsKt.equals("gzip", (map == null || (str = (String) map.get("Content-Encoding")) == null) ? null : com.paytm.android.chat.Bv3FS.gA0EO(str), true);
        }

        public final void osx7Pl0E(Context context, String url, String requestString, IJRPaytmDataModel response, PaytmCommonApiListener listener, Map map, String screenName, CJRCommonNetworkCall.UserFacing userFacing, CJRCommonNetworkCall.MethodType methodType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(requestString, "requestString");
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(userFacing, "userFacing");
            Intrinsics.checkNotNullParameter(methodType, "methodType");
            Map<String, String> mapEszJ2B0a = eszJ2B0a(context);
            if (map != null) {
                mapEszJ2B0a.putAll(map);
            }
            HicDZW hicDZW = new HicDZW();
            hicDZW.setContext(context);
            hicDZW.setUrl(url);
            hicDZW.setUserFacing(userFacing);
            hicDZW.setScreenName(screenName);
            hicDZW.setVerticalId(CJRCommonNetworkCall.VerticalId.CHAT);
            hicDZW.setType(methodType);
            hicDZW.setRequestBody(requestString);
            hicDZW.setForceReceiveUiThread(false);
            hicDZW.setRequestHeaders(mapEszJ2B0a);
            hicDZW.setPaytmCommonApiListener(listener);
            hicDZW.setModel(response);
            hicDZW.setDefaultParamsNeeded(true);
            hicDZW.setShouldSkipCache(true);
            hicDZW.setmEnableHeaderCaching(false);
            hicDZW.eszJ2B0a = hicDZW.build().performNetworkRequestWithId();
        }

        public final boolean zDWsfFRp(Map map) {
            String str;
            return StringsKt.equals("br", (map == null || (str = (String) map.get("Content-Encoding")) == null) ? null : com.paytm.android.chat.Bv3FS.gA0EO(str), true);
        }

        public MY3jR() {
        }
    }

    @Override // com.paytm.network.CJRCommonNetworkCallBuilder
    public CJRCommonNetworkCall build() {
        zDWsfFRp();
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = super.build();
        Intrinsics.checkNotNullExpressionValue(cJRCommonNetworkCallBuild, "build(...)");
        return cJRCommonNetworkCallBuild;
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final void osx7Pl0E(Integer num, Integer num2, String str) {
        N2.MY3jR.eszJ2B0a().eTQUrp().yxejkub(getContext(), this, num, num2, str);
    }

    public final void zDWsfFRp() {
        this.aXYSYCVY = getPaytmCommonApiListener();
        setPaytmCommonApiListener(new AAnYcst());
    }
}
