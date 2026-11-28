package com.paytmbank.walletnew;

import android.content.Context;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JWMyM extends GMtmhHQ {
    public String aXYSYCVY;
    public GNtmR eLbhX59K;
    public HQRREN eszJ2B0a;

    public JWMyM(String str, HQRREN hqrren, SKLHgO6 sKLHgO6, PBNetworkDataModel pBNetworkDataModel, Map map, String str2, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, String str3, Boolean bool) {
        this.eszJ2B0a = hqrren;
        zDWsfFRp(str, new EIrKRl7y(hqrren, sKLHgO6), pBNetworkDataModel, SSyfW.eszJ2B0a.aXYSYCVY(), map, str2, str3, null, verticalId, userFacing, PBCommonNetworkCall.MethodType.GET, bool);
    }

    public final void aXYSYCVY() {
        PBCommonNetworkCall pBCommonNetworkCallBuild;
        GNtmR gNtmR = this.eLbhX59K;
        if (gNtmR == null || (pBCommonNetworkCallBuild = gNtmR.build()) == null) {
            return;
        }
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void eLbhX59K(ROakya rOakya) {
        PBCommonNetworkCall pBCommonNetworkCallBuild;
        GNtmR gNtmR = this.eLbhX59K;
        if (gNtmR == null) {
            return;
        }
        if (rOakya == null && (pBCommonNetworkCallBuild = gNtmR.build()) != null) {
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
        if (rOakya != null) {
            GNtmR gNtmR2 = this.eLbhX59K;
            Intrinsics.checkNotNull(gNtmR2);
            rOakya.q1ORKN(gNtmR2);
        }
    }

    public final void zDWsfFRp(String str, EIrKRl7y eIrKRl7y, PBNetworkDataModel pBNetworkDataModel, Map map, Map map2, String str2, String str3, List list, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, PBCommonNetworkCall.MethodType methodType, Boolean bool) {
        GNtmR gNtmR;
        PBCommonNetworkCallBuilder type;
        PBCommonNetworkCallBuilder requestQueryParamsMap;
        PBCommonNetworkCallBuilder requestBody;
        PBCommonNetworkCallBuilder verticalId2;
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        if (str == null || applicationContext == null) {
            return;
        }
        this.aXYSYCVY = str;
        GNtmR gNtmREszJ2B0a = eszJ2B0a(applicationContext, str, this.eszJ2B0a, eIrKRl7y, pBNetworkDataModel, map2, list);
        this.eLbhX59K = gNtmREszJ2B0a;
        if (gNtmREszJ2B0a != null && (type = gNtmREszJ2B0a.setType(methodType)) != null && (requestQueryParamsMap = type.setRequestQueryParamsMap(map)) != null && (requestBody = requestQueryParamsMap.setRequestBody(str2)) != null && (verticalId2 = requestBody.setVerticalId(verticalId)) != null) {
            verticalId2.setScreenName(str3);
        }
        if (bool != null && (gNtmR = this.eLbhX59K) != null) {
            gNtmR.setDefaultParamsNeeded(bool.booleanValue());
        }
        GNtmR gNtmR2 = this.eLbhX59K;
        if (gNtmR2 != null) {
            gNtmR2.setUserFacing(userFacing);
        }
    }

    public JWMyM(String str, HQRREN hqrren, SKLHgO6 sKLHgO6, PBNetworkDataModel pBNetworkDataModel, Map map, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, String str2) {
        this(str, hqrren, sKLHgO6, pBNetworkDataModel, map, null, verticalId, userFacing, str2);
    }

    public JWMyM(String str, HQRREN hqrren, SKLHgO6 sKLHgO6, PBNetworkDataModel pBNetworkDataModel, Map map, String str2, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, String str3) {
        this(str, hqrren, sKLHgO6, pBNetworkDataModel, map, str2, verticalId, userFacing, str3, null);
    }
}
