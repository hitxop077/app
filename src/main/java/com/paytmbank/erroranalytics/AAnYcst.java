package com.paytmbank.erroranalytics;

import android.content.Context;
import androidx.work.XR9Xco;
import com.paytmbank.erroranalytics.models.PBHawkEyeConfigErrorSdk;
import hby71.NwCF.cGjUweLtXwkulA;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p254i8.I1KGSb0S;
import p254i8.IMpOqqn;
import p254i8.Kuh1mAB7;
import p254i8.LksRT6;
import p254i8.O5Z56VT6;
import p254i8.QLaNltKD;
import p254i8.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AAnYcst {
    public static XR9Xco.MY3jR eszJ2B0a(Context context) {
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            try {
                if (PaytmBankErrorAnalytics.INSTANCE.getInstance().isDisable()) {
                    XR9Xco.MY3jR mY3jREszJ2B0a = XR9Xco.MY3jR.eszJ2B0a();
                    Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
                    return mY3jREszJ2B0a;
                }
                if (!RFQ3AA8.eszJ2B0a()) {
                    XR9Xco.MY3jR mY3jREszJ2B0a2 = XR9Xco.MY3jR.eszJ2B0a();
                    Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a2, "failure(...)");
                    return mY3jREszJ2B0a2;
                }
                RkdvoZ rkdvoZELbhX59K = IMpOqqn.eszJ2B0a().eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(rkdvoZELbhX59K, "getUploadUseCase(...)");
                I1KGSb0S i1KGSb0S = new I1KGSb0S(IMpOqqn.eszJ2B0a().eszJ2B0a);
                PBHawkEyeConfigErrorSdk pBHawkEyeConfigErrorSdkEszJ2B0a = i1KGSb0S.eszJ2B0a();
                p254i8.XR9Xco xR9Xco = i1KGSb0S.aXYSYCVY;
                Intrinsics.checkNotNull(xR9Xco);
                xR9Xco.getClass();
                if (QLaNltKD.class.isAssignableFrom(QLaNltKD.class)) {
                    String buildFlavour = QLaNltKD.eszJ2B0a(i1KGSb0S.eszJ2B0a).getBuildFlavour();
                    Intrinsics.checkNotNullExpressionValue(buildFlavour, "getBuildFlavour(...)");
                    HashMap map = new HashMap();
                    boolean zEquals = StringsKt.equals(buildFlavour, SDKConstants.KEY_STAGING_API, true);
                    String str = cGjUweLtXwkulA.JnOgdvrFi;
                    if (zEquals) {
                        map.put(str, "587c67045c585d3d6decbf8134684a7a");
                        map.put("error_sdk_app_id", "android-staging");
                        mapEmptyMap = map;
                    } else {
                        map.put(str, "4YYECvCRJxfLw0V2C3VMeeiEFhk7aHew");
                        map.put("error_sdk_app_id", "android-prod");
                        mapEmptyMap = map;
                    }
                } else {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                String serverEndPoints = pBHawkEyeConfigErrorSdkEszJ2B0a.getServerEndPoints();
                if (serverEndPoints == null || serverEndPoints.length() == 0) {
                    throw new Kuh1mAB7("config.serverEndPoints is null");
                }
                if (mapEmptyMap == null || mapEmptyMap.isEmpty()) {
                    throw new Kuh1mAB7("config.secret is null");
                }
                try {
                    if (new LksRT6(context, rkdvoZELbhX59K, pBHawkEyeConfigErrorSdkEszJ2B0a, mapEmptyMap).eszJ2B0a()) {
                        XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
                        Intrinsics.checkNotNull(mY3jRELbhX59K);
                        return mY3jRELbhX59K;
                    }
                    XR9Xco.MY3jR mY3jRAXYSYCVY = XR9Xco.MY3jR.aXYSYCVY();
                    Intrinsics.checkNotNull(mY3jRAXYSYCVY);
                    return mY3jRAXYSYCVY;
                } catch (Kuh1mAB7 unused) {
                    PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
                    XR9Xco.MY3jR mY3jREszJ2B0a3 = XR9Xco.MY3jR.eszJ2B0a();
                    Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a3, "failure(...)");
                    return mY3jREszJ2B0a3;
                }
            } catch (O5Z56VT6 e10) {
                PaytmBankErrorAnalytics.Companion companion2 = PaytmBankErrorAnalytics.INSTANCE;
                e10.getMessage();
                XR9Xco.MY3jR mY3jREszJ2B0a4 = XR9Xco.MY3jR.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a4, "failure(...)");
                return mY3jREszJ2B0a4;
            } catch (Exception e11) {
                PaytmBankErrorAnalytics.Companion companion3 = PaytmBankErrorAnalytics.INSTANCE;
                e11.getMessage();
                XR9Xco.MY3jR mY3jREszJ2B0a5 = XR9Xco.MY3jR.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a5, "failure(...)");
                return mY3jREszJ2B0a5;
            }
        } catch (Kuh1mAB7 e12) {
            PaytmBankErrorAnalytics.Companion companion4 = PaytmBankErrorAnalytics.INSTANCE;
            e12.getMessage();
            XR9Xco.MY3jR mY3jREszJ2B0a6 = XR9Xco.MY3jR.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a6, "failure(...)");
            return mY3jREszJ2B0a6;
        }
    }
}
