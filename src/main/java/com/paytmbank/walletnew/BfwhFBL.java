package com.paytmbank.walletnew;

import android.content.Context;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.paymentslimit.helper.PaymentsLimitHelper;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class BfwhFBL extends AXWzg4r {
    public String aXYSYCVY;

    public BfwhFBL(String str, Htm2j0A htm2j0A, MVzvE mVzvE, PBNetworkDataModel pBNetworkDataModel, Map map, Map map2, String str2, PBCommonNetworkCall.MethodType methodType, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, String str3) {
        zDWsfFRp(str, htm2j0A, mVzvE, pBNetworkDataModel, map == null ? SSyfW.eszJ2B0a.aXYSYCVY() : map, map2, str2, str3, null, verticalId, userFacing, methodType);
    }

    public final void ivfTYNl() {
        PBCommonNetworkCall pBCommonNetworkCallEszJ2B0a = eszJ2B0a();
        Intrinsics.checkNotNull(pBCommonNetworkCallEszJ2B0a);
        pBCommonNetworkCallEszJ2B0a.performNetworkRequest();
    }

    public final void zDWsfFRp(String str, Htm2j0A htm2j0A, MVzvE mVzvE, PBNetworkDataModel pBNetworkDataModel, Map map, Map map2, String str2, String str3, List list, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, PBCommonNetworkCall.MethodType methodType) {
        PBCommonNetworkCallBuilder type;
        PBCommonNetworkCallBuilder requestQueryParamsMap;
        PBCommonNetworkCallBuilder requestBody;
        PBCommonNetworkCallBuilder verticalId2;
        PBCommonNetworkCallBuilder screenName;
        Context applicationContext = PaymentsLimitHelper.getProvider().getApplicationContext();
        if (str == null || applicationContext == null) {
            return;
        }
        this.aXYSYCVY = str;
        Intrinsics.checkNotNull(mVzvE);
        GNtmR gNtmRAXYSYCVY = aXYSYCVY(applicationContext, str, htm2j0A, mVzvE, pBNetworkDataModel, map2, list);
        if (gNtmRAXYSYCVY != null && (type = gNtmRAXYSYCVY.setType(methodType)) != null && (requestQueryParamsMap = type.setRequestQueryParamsMap(map)) != null && (requestBody = requestQueryParamsMap.setRequestBody(str2)) != null && (verticalId2 = requestBody.setVerticalId(verticalId)) != null && (screenName = verticalId2.setScreenName(str3)) != null) {
            screenName.setUserFacing(userFacing);
        }
        eLbhX59K(gNtmRAXYSYCVY != null ? gNtmRAXYSYCVY.build() : null);
    }

    public BfwhFBL(String str, Htm2j0A htm2j0A, MVzvE mVzvE, PBNetworkDataModel pBNetworkDataModel, Map map, Map map2, String str2, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, String str3) {
        this(str, htm2j0A, mVzvE, pBNetworkDataModel, map, map2, str2, PBCommonNetworkCall.MethodType.POST, verticalId, userFacing, str3);
    }
}
