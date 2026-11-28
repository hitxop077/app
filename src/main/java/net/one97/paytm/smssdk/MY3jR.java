package net.one97.paytm.smssdk;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p482pn.CommonSmsRegex;
import p482pn.SmsDataUploadResponse;
import p482pn.SmsRegex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public static /* synthetic */ CJRCommonNetworkCall osx7Pl0E(MY3jR mY3jR, Context context, PaytmCommonApiListener paytmCommonApiListener, String str, p452on.MY3jR mY3jR2, IJRPaytmDataModel iJRPaytmDataModel, String str2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            mY3jR2 = null;
        }
        if ((i10 & 16) != 0) {
            iJRPaytmDataModel = new SmsRegex(null, null, 3, null);
        }
        return mY3jR.ivfTYNl(context, paytmCommonApiListener, str, mY3jR2, iJRPaytmDataModel, str2);
    }

    public static /* synthetic */ CJRCommonNetworkCallBuilder zDWsfFRp(MY3jR mY3jR, Context context, String str, PaytmCommonApiListener paytmCommonApiListener, IJRPaytmDataModel iJRPaytmDataModel, Map map, Integer num, Integer num2, String str2, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            num = null;
        }
        if ((i10 & 64) != 0) {
            num2 = null;
        }
        if ((i10 & 128) != 0) {
            str2 = null;
        }
        return mY3jR.eLbhX59K(context, str, paytmCommonApiListener, iJRPaytmDataModel, map, num, num2, str2);
    }

    public final CJRCommonNetworkCall aXYSYCVY(Context context, PaytmCommonApiListener responseHandler, String url, Integer num, Integer num2, String str, Boolean bool, String flowName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(responseHandler, "responseHandler");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilderELbhX59K = eLbhX59K(context, url, responseHandler, new CommonSmsRegex(null, null, 3, null), new HashMap(), num, num2, str);
        cJRCommonNetworkCallBuilderELbhX59K.setType(CJRCommonNetworkCall.MethodType.GET);
        cJRCommonNetworkCallBuilderELbhX59K.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuilderELbhX59K.setForceReceiveUiThread(false);
        cJRCommonNetworkCallBuilderELbhX59K.setFlowName(flowName);
        if (bool != null) {
            cJRCommonNetworkCallBuilderELbhX59K.setNoNetworkCache(bool);
        }
        return cJRCommonNetworkCallBuilderELbhX59K.build();
    }

    public final CJRCommonNetworkCall dUI84(Context context, PaytmCommonApiListener responseHandler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(responseHandler, "responseHandler");
        String stringFromGTM = JQAVH.eszJ2B0a.oyaOvpOs().getStringFromGTM("senderIdUrl", "");
        if (stringFromGTM == null || stringFromGTM.length() == 0) {
            stringFromGTM = "https://webappsstatic.paytm.com/oclassets/sms/upi/v1.0/senderid.json";
        }
        String str = stringFromGTM;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilderZDWsfFRp = zDWsfFRp(this, context, str, responseHandler, new p482pn.VVpVRy(), new HashMap(), null, null, null, 224, null);
        cJRCommonNetworkCallBuilderZDWsfFRp.setType(CJRCommonNetworkCall.MethodType.GET);
        cJRCommonNetworkCallBuilderZDWsfFRp.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuilderZDWsfFRp.setForceReceiveUiThread(false);
        return cJRCommonNetworkCallBuilderZDWsfFRp.build();
    }

    public final CJRCommonNetworkCallBuilder eLbhX59K(Context context, String str, PaytmCommonApiListener paytmCommonApiListener, IJRPaytmDataModel iJRPaytmDataModel, Map map, Integer num, Integer num2, String str2) {
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = new CJRCommonNetworkCallBuilder();
        cJRCommonNetworkCallBuilder.setContext(context);
        cJRCommonNetworkCallBuilder.setUrl(str);
        cJRCommonNetworkCallBuilder.setRequestHeaders(map);
        if (num != null) {
            cJRCommonNetworkCallBuilder.setTimeOut(num.intValue());
        }
        if (num2 != null) {
            cJRCommonNetworkCallBuilder.setRetryCount(num2.intValue());
        }
        cJRCommonNetworkCallBuilder.setModel(iJRPaytmDataModel);
        cJRCommonNetworkCallBuilder.setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT);
        cJRCommonNetworkCallBuilder.setPaytmCommonApiListener(paytmCommonApiListener);
        if (str2 == null) {
            str2 = "SmsSdk";
        }
        cJRCommonNetworkCallBuilder.setScreenName(str2);
        CJRCommonNetworkCallBuilder verticalId = cJRCommonNetworkCallBuilder.setVerticalId(CJRCommonNetworkCall.VerticalId.SMS);
        Intrinsics.checkNotNullExpressionValue(verticalId, "with(...)");
        return verticalId;
    }

    public final void eszJ2B0a(Context context, HashMap map) {
        String strC1pvtY = JQAVH.eszJ2B0a.c1pvtY();
        if (strC1pvtY != null) {
            map.put("sso-token", strC1pvtY);
        }
    }

    public final CJRCommonNetworkCall ivfTYNl(Context context, PaytmCommonApiListener responseHandler, String url, p452on.MY3jR mY3jR, IJRPaytmDataModel model, String flowName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(responseHandler, "responseHandler");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilderZDWsfFRp = zDWsfFRp(this, context, url, responseHandler, model, new HashMap(), null, null, null, 224, null);
        cJRCommonNetworkCallBuilderZDWsfFRp.setType(CJRCommonNetworkCall.MethodType.GET);
        cJRCommonNetworkCallBuilderZDWsfFRp.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuilderZDWsfFRp.setForceReceiveUiThread(false);
        cJRCommonNetworkCallBuilderZDWsfFRp.setFlowName(flowName);
        if (mY3jR != null) {
            p452on.MY3jR mY3jR2 = p452on.MY3jR.BROADCAST_RECEIVER;
            cJRCommonNetworkCallBuilderZDWsfFRp.setTimeOut(mY3jR == mY3jR2 ? 3000 : 5000);
            cJRCommonNetworkCallBuilderZDWsfFRp.setRetryCount(mY3jR != mY3jR2 ? 1 : 0);
            cJRCommonNetworkCallBuilderZDWsfFRp.setScreenName(mY3jR.name());
        } else {
            cJRCommonNetworkCallBuilderZDWsfFRp.setTimeOut(5000);
            cJRCommonNetworkCallBuilderZDWsfFRp.setRetryCount(1);
        }
        return cJRCommonNetworkCallBuilderZDWsfFRp.build();
    }

    public final CJRCommonNetworkCall oZ7qYn(Context context, String url, String body, Integer num, Integer num2, String str, PaytmCommonApiListener responseHandler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(responseHandler, "responseHandler");
        HashMap map = new HashMap();
        eszJ2B0a(context, map);
        map.put("x-user-id", JQAVH.eszJ2B0a.mK94T());
        map.put("Content-Type", "application/json");
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilderELbhX59K = eLbhX59K(context, url, responseHandler, new SmsDataUploadResponse("test", null, 2, null), map, num, num2, str);
        cJRCommonNetworkCallBuilderELbhX59K.setType(CJRCommonNetworkCall.MethodType.POST);
        cJRCommonNetworkCallBuilderELbhX59K.setRequestQueryParamsMap(new HashMap());
        cJRCommonNetworkCallBuilderELbhX59K.setRequestBody(body);
        cJRCommonNetworkCallBuilderELbhX59K.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuilderELbhX59K.setForceReceiveUiThread(false);
        return cJRCommonNetworkCallBuilderELbhX59K.build();
    }
}
