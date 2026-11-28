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
public final class Acgsei extends AXWzg4r {
    public String aXYSYCVY;

    public Acgsei(String str, Htm2j0A htm2j0A, MVzvE mVzvE, PBNetworkDataModel pBNetworkDataModel, Map map, String str2, Qq2TyU2J qq2TyU2J, PBCommonNetworkCall.UserFacing userFacing, String str3) {
        zDWsfFRp(str, htm2j0A, mVzvE, pBNetworkDataModel, SSyfW.eszJ2B0a.aXYSYCVY(), map, str2, str3, null, qq2TyU2J, userFacing, PBCommonNetworkCall.MethodType.GET);
    }

    public final void ivfTYNl() {
        PBCommonNetworkCall pBCommonNetworkCallEszJ2B0a = eszJ2B0a();
        Intrinsics.checkNotNull(pBCommonNetworkCallEszJ2B0a);
        pBCommonNetworkCallEszJ2B0a.performNetworkRequest();
    }

    public final void zDWsfFRp(String str, Htm2j0A htm2j0A, MVzvE mVzvE, PBNetworkDataModel pBNetworkDataModel, Map map, Map map2, String str2, String str3, List list, Qq2TyU2J qq2TyU2J, PBCommonNetworkCall.UserFacing userFacing, PBCommonNetworkCall.MethodType methodType) {
        PBCommonNetworkCallBuilder type;
        PBCommonNetworkCallBuilder requestQueryParamsMap;
        PBCommonNetworkCallBuilder requestBody;
        PBCommonNetworkCallBuilder verticalId;
        PBCommonNetworkCallBuilder screenName;
        Context applicationContext = PaymentsLimitHelper.getProvider().getApplicationContext();
        if (str == null || applicationContext == null) {
            return;
        }
        this.aXYSYCVY = str;
        Intrinsics.checkNotNull(mVzvE);
        GNtmR gNtmRAXYSYCVY = aXYSYCVY(applicationContext, str, htm2j0A, mVzvE, pBNetworkDataModel, map2, list);
        if (gNtmRAXYSYCVY != null && (type = gNtmRAXYSYCVY.setType(methodType)) != null && (requestQueryParamsMap = type.setRequestQueryParamsMap(map)) != null && (requestBody = requestQueryParamsMap.setRequestBody(str2)) != null && (verticalId = requestBody.setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET)) != null && (screenName = verticalId.setScreenName(str3)) != null) {
            screenName.setUserFacing(userFacing);
        }
        eLbhX59K(gNtmRAXYSYCVY.build());
    }

    public Acgsei(String str, Htm2j0A htm2j0A, MVzvE mVzvE, PBNetworkDataModel pBNetworkDataModel, Map map, Qq2TyU2J qq2TyU2J, PBCommonNetworkCall.UserFacing userFacing, String str2) {
        this(str, htm2j0A, mVzvE, pBNetworkDataModel, map, null, qq2TyU2J, userFacing, str2);
    }
}
