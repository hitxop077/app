package com.paytmbank.walletnew;

import android.content.Context;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.mapping.IPassbookListener;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MwFCYRl extends GMtmhHQ {
    public SKLHgO6 aXYSYCVY;
    public PBCommonNetworkCall eLbhX59K;
    public HQRREN eszJ2B0a;
    public String ivfTYNl;
    public GNtmR zDWsfFRp;

    public MwFCYRl(String str, HQRREN hqrren, SKLHgO6 sKLHgO6, PBNetworkDataModel pBNetworkDataModel, Map map, Map map2, String str2, PBCommonNetworkCall.MethodType methodType, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, String str3) {
        Intrinsics.checkNotNullParameter(methodType, "methodType");
        this.eszJ2B0a = hqrren;
        this.aXYSYCVY = sKLHgO6;
        zDWsfFRp(str, new EIrKRl7y(hqrren, sKLHgO6), pBNetworkDataModel, map == null ? SSyfW.eszJ2B0a.aXYSYCVY() : map, map2 == null ? SSyfW.eszJ2B0a.aXYSYCVY() : map2, str2, str3, null, verticalId, userFacing, methodType);
    }

    public final void aXYSYCVY() {
        PBCommonNetworkCall pBCommonNetworkCall = this.eLbhX59K;
        if (pBCommonNetworkCall != null) {
            pBCommonNetworkCall.cancelRequest();
        }
    }

    public final void eLbhX59K(ROakya rOakya) {
        PBCommonNetworkCall pBCommonNetworkCallBuild;
        GNtmR gNtmR = this.zDWsfFRp;
        if (gNtmR == null) {
            return;
        }
        if (rOakya == null && (pBCommonNetworkCallBuild = gNtmR.build()) != null) {
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
        if (rOakya != null) {
            GNtmR gNtmR2 = this.zDWsfFRp;
            Intrinsics.checkNotNull(gNtmR2);
            rOakya.q1ORKN(gNtmR2);
        }
    }

    public final void ivfTYNl() {
        PBCommonNetworkCall pBCommonNetworkCall = this.eLbhX59K;
        if (pBCommonNetworkCall != null) {
            pBCommonNetworkCall.performNetworkRequest();
        }
    }

    public final void zDWsfFRp(String str, EIrKRl7y eIrKRl7y, PBNetworkDataModel pBNetworkDataModel, Map map, Map map2, String str2, String str3, List list, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, PBCommonNetworkCall.MethodType methodType) {
        PBCommonNetworkCallBuilder type;
        PBCommonNetworkCallBuilder requestQueryParamsMap;
        PBCommonNetworkCallBuilder requestBody;
        PBCommonNetworkCallBuilder verticalId2;
        PBCommonNetworkCallBuilder screenName;
        IPassbookListener implListener = PassbookHelper.getImplListener();
        Context applicationContext = implListener != null ? implListener.getApplicationContext() : null;
        if (str == null || applicationContext == null) {
            return;
        }
        this.ivfTYNl = str;
        GNtmR gNtmREszJ2B0a = eszJ2B0a(applicationContext, str, this.eszJ2B0a, eIrKRl7y, pBNetworkDataModel, map2, list);
        this.zDWsfFRp = gNtmREszJ2B0a;
        if (gNtmREszJ2B0a != null && (type = gNtmREszJ2B0a.setType(methodType)) != null && (requestQueryParamsMap = type.setRequestQueryParamsMap(map)) != null && (requestBody = requestQueryParamsMap.setRequestBody(str2)) != null && (verticalId2 = requestBody.setVerticalId(verticalId)) != null && (screenName = verticalId2.setScreenName(str3)) != null) {
            screenName.setUserFacing(userFacing);
        }
        GNtmR gNtmR = this.zDWsfFRp;
        this.eLbhX59K = gNtmR != null ? gNtmR.build() : null;
    }

    public MwFCYRl(String str, HQRREN hqrren, SKLHgO6 sKLHgO6, PBNetworkDataModel pBNetworkDataModel, Map map, Map map2, String str2, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, String str3) {
        this(str, hqrren, sKLHgO6, pBNetworkDataModel, map, map2, str2, PBCommonNetworkCall.MethodType.POST, verticalId, userFacing, str3);
    }
}
