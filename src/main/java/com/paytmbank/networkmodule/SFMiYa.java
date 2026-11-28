package com.paytmbank.networkmodule;

import android.content.Context;
import com.paytm.network.errorlogging.ErrorTracer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class SFMiYa {
    public static String eszJ2B0a;

    public static void eszJ2B0a(int i10, long j10, Context context, PBCommonNetworkCall.UserFacing userFacing, ItX6BnZf itX6BnZf, PBNetworkModuleErrorInterface pBNetworkModuleErrorInterface, String str, String str2, String str3, String str4, HashMap map, Map map2) {
        PBCommonNetworkCall pBCommonNetworkCallBuild = new PBCommonNetworkCallBuilder().setContext(context).setUserFacing(PBCommonNetworkCall.UserFacing.USER_FACING).setUrl(ErrorTracer.url).setScreenName("Network").setSubVertical("networkError").setmEnableHeaderCaching(false).setDefaultParamsNeeded(false).setShouldSkipCache(true).setShouldAddSiteIdInUrl(false).setVerticalId(PBCommonNetworkCall.VerticalId.PB_NETWORK_INTERNAL).setModel(new Bv3FS()).setPaytmBankCommonApiListener(new VVpVRy(i10, j10, context, userFacing, itX6BnZf, pBNetworkModuleErrorInterface, str4, str, str2, str3, map, map2)).setTimeOut(30).setShouldSkipCache(true).setRetryCount(0).setType(PBCommonNetworkCall.MethodType.GET).build();
        pBCommonNetworkCallBuild.setTag(ErrorTracer.TAG);
        pBCommonNetworkCallBuild.performNetworkRequest();
    }
}
