package net.one97.paytm.phoenix.util;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamic.module.h5sdk.H5InternalDeeplinkHandler;
import net.one97.paytm.dynamic.module.h5sdk.PhoenixManagerImpl;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VVpVRy {
    public static final VVpVRy eszJ2B0a = new VVpVRy();

    public final Bundle aXYSYCVY(String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Bundle bundle = new Bundle();
        bundle.putAll(PhoenixManagerImpl.INSTANCE.getDefaultBundleData(CJRJarvisApplication.INSTANCE.aXYSYCVY()));
        UjGBKKw ujGBKKwEszJ2B0a = UjGBKKw.uYRSwDm.eszJ2B0a(deeplink);
        if (ujGBKKwEszJ2B0a != null) {
            JSONObject jSONObjectSMxPLer = ujGBKKwEszJ2B0a.sMxPLer();
            if (jSONObjectSMxPLer != null) {
                H5InternalDeeplinkHandler.INSTANCE.addJsonDataInBundle$Jarvis_paytmRelease(bundle, jSONObjectSMxPLer);
            }
            YcaGN.eszJ2B0a.eszJ2B0a("H5InternalDeeplinkHandler", "Staging app startup params: " + bundle);
            bundle.putString("url_asset_path", ujGBKKwEszJ2B0a.eImdmIyv() + ujGBKKwEszJ2B0a.jAM6dcNA() + ujGBKKwEszJ2B0a.rtsRj());
        }
        return bundle;
    }

    public final boolean eLbhX59K(p712xd.MY3jR mY3jR) {
        p712xd.RFQ3AA8 metaInfo;
        p712xd.N1vNRFSd urlMetaInfo;
        String appDeepLink = (mY3jR == null || (metaInfo = mY3jR.getMetaInfo()) == null || (urlMetaInfo = metaInfo.getUrlMetaInfo()) == null) ? null : urlMetaInfo.getAppDeepLink();
        return (appDeepLink == null || appDeepLink.length() == 0) ? false : true;
    }

    public final Bundle eszJ2B0a(String str, p712xd.MY3jR appDataResponseModel) {
        String strJAM6dcNA;
        String str2;
        String strRtsRj;
        String strRJCQt16;
        p712xd.N1vNRFSd urlMetaInfo;
        String appDeepLink;
        Intrinsics.checkNotNullParameter(appDataResponseModel, "appDataResponseModel");
        String string = null;
        if (!eLbhX59K(appDataResponseModel)) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putAll(PhoenixManagerImpl.INSTANCE.getDefaultBundleData(CJRJarvisApplication.INSTANCE.aXYSYCVY()));
        UjGBKKw ujGBKKwEszJ2B0a = UjGBKKw.uYRSwDm.eszJ2B0a(str);
        if (ujGBKKwEszJ2B0a == null || (strJAM6dcNA = ujGBKKwEszJ2B0a.jAM6dcNA()) == null) {
            strJAM6dcNA = "";
            str2 = strJAM6dcNA;
        } else {
            str2 = "";
        }
        H5InternalDeeplinkHandler h5InternalDeeplinkHandler = H5InternalDeeplinkHandler.INSTANCE;
        String strHandlePathParam$Jarvis_paytmRelease = h5InternalDeeplinkHandler.handlePathParam$Jarvis_paytmRelease(strJAM6dcNA, appDataResponseModel);
        Bundle bundle2 = new Bundle();
        h5InternalDeeplinkHandler.handleStartupParams$Jarvis_paytmRelease(appDataResponseModel, ujGBKKwEszJ2B0a != null ? ujGBKKwEszJ2B0a.sMxPLer() : null, bundle2);
        if (ujGBKKwEszJ2B0a == null || (strRtsRj = ujGBKKwEszJ2B0a.rtsRj()) == null) {
            strRtsRj = str2;
        }
        boolean z10 = bundle2.getBoolean("mergeParams", false);
        if (ujGBKKwEszJ2B0a == null || (strRJCQt16 = ujGBKKwEszJ2B0a.rJCQt16()) == null) {
            strRJCQt16 = str2;
        }
        String strHandleQueryParams$Jarvis_paytmRelease = h5InternalDeeplinkHandler.handleQueryParams$Jarvis_paytmRelease(z10, appDataResponseModel, strRtsRj, strRJCQt16);
        if (str != null) {
            str2 = str;
        }
        h5InternalDeeplinkHandler.addDataToBundle$Jarvis_paytmRelease(bundle, appDataResponseModel, str2, strHandlePathParam$Jarvis_paytmRelease, strHandleQueryParams$Jarvis_paytmRelease, bundle2, false);
        p712xd.RFQ3AA8 metaInfo = appDataResponseModel.getMetaInfo();
        if (metaInfo != null && (urlMetaInfo = metaInfo.getUrlMetaInfo()) != null && (appDeepLink = urlMetaInfo.getAppDeepLink()) != null) {
            string = StringsKt.trim((CharSequence) appDeepLink).toString();
        }
        String str3 = string + strHandlePathParam$Jarvis_paytmRelease + strHandleQueryParams$Jarvis_paytmRelease;
        bundle.putString("url_asset_path", str3);
        bundle.putString("url", str3);
        bundle.putBoolean("isFromDeeplink", true);
        return bundle;
    }
}
