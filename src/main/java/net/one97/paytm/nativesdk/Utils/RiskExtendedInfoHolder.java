package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.common.model.RiskExtendedInfo;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\b\u0010\n\u001a\u0004\u0018\u00010\u0005¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/RiskExtendedInfoHolder;", "", "<init>", "()V", "getTimezone", "", "getCommonInfoForRisk", "Lnet/one97/paytm/nativesdk/common/model/RiskExtendedInfo;", "getInfo", "getPipedRiskParams", "getJSONRiskParamsForRedirection", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RiskExtendedInfoHolder {
    public static final int $stable = 0;
    public static final RiskExtendedInfoHolder INSTANCE = new RiskExtendedInfoHolder();

    private RiskExtendedInfoHolder() {
    }

    private final String getTimezone() {
        TimeZone timeZone = TimeZone.getDefault();
        String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
        Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
        return displayName;
    }

    public final RiskExtendedInfo getCommonInfoForRisk() {
        RiskExtendedInfo riskExtendedInfo = new RiskExtendedInfo();
        Context appContext = PaytmSDK.getAppContext();
        riskExtendedInfo.setUserLBSLatitude(DirectPaymentBL.getInstance().getLatitude(appContext));
        riskExtendedInfo.setUserLBSLongitude(DirectPaymentBL.getInstance().getLongitude(appContext));
        riskExtendedInfo.setAppVersion(PaytmSDK.getAppVersion());
        riskExtendedInfo.setLanguage(DeviceInfoUtils.getLocale());
        riskExtendedInfo.setDeviceModel(Build.MODEL);
        riskExtendedInfo.setRooted(RiskInfoCache.INSTANCE.isRoot());
        riskExtendedInfo.setTimeZone(INSTANCE.getTimezone());
        riskExtendedInfo.setOsType(SDKConstants.OS_TYPE);
        riskExtendedInfo.setDeviceManufacturer(Build.MANUFACTURER);
        riskExtendedInfo.setDeviceId(p497q7.LNd998w.rrOpSI(appContext));
        Intrinsics.checkNotNull(appContext);
        riskExtendedInfo.setScreenResolution(DeviceInfoUtils.getScreenResolution(appContext));
        riskExtendedInfo.setVersionCode(DeviceInfoUtils.getVersionCode(appContext));
        riskExtendedInfo.setIccidNumber(DeviceInfoUtils.getIccIds());
        riskExtendedInfo.setOsVersion(DeviceInfoUtils.getOSReleaseVersion());
        riskExtendedInfo.setSimSubscriptionId(DeviceInfoUtils.getSimRegisterInfo(appContext));
        riskExtendedInfo.setPlaystore(Boolean.valueOf(p497q7.Bv3FS.q1ORKN(appContext)));
        riskExtendedInfo.setNetworkType(p497q7.LNd998w.z3luKc(appContext));
        if (DeviceInfoUtils.isTablet(appContext)) {
            riskExtendedInfo.setDeviceType("Tablet");
            return riskExtendedInfo;
        }
        riskExtendedInfo.setDeviceType(p497q7.SFMiYa.MOBILE_TYPE);
        return riskExtendedInfo;
    }

    public final RiskExtendedInfo getInfo() {
        RiskExtendedInfo commonInfoForRisk = getCommonInfoForRisk();
        String appInvokeFrom = MerchantBL.getMerchantInstance().getAppInvokeFrom();
        HashMap<String, Object> extraParamsFromSdk = DirectPaymentBL.getInstance().getExtraParamsFromSdk();
        commonInfoForRisk.setOperationType(SFConstants.PAYMENT);
        commonInfoForRisk.setPlatform(SDKConstants.APP);
        commonInfoForRisk.setGender(DirectPaymentBL.getInstance().getGender());
        commonInfoForRisk.setChannelId("WAP");
        if (DirectPaymentBL.getInstance().isCustSdkUpiPush()) {
            commonInfoForRisk.setBusinessFlow("CUSTOM_SDK");
        } else if (MerchantBL.getMerchantInstance().ismWebAppInvoke()) {
            if (StringsKt.equals(SDKConstants.REDIRECTION_APPINVOKE, appInvokeFrom, true)) {
                commonInfoForRisk.setBusinessFlow("AUTO_APP");
            } else if (StringsKt.equals(SDKConstants.UI_APPINVOKE, appInvokeFrom, true)) {
                commonInfoForRisk.setBusinessFlow("MWEBAPP");
            } else if (StringsKt.equals(SDKConstants.DIRECT_MWEB_APPINVOKE, appInvokeFrom, true)) {
                commonInfoForRisk.setBusinessFlow("MWEBAPP_DIRECT");
            } else if (!TextUtils.isEmpty(appInvokeFrom)) {
                commonInfoForRisk.setBusinessFlow(appInvokeFrom);
            }
        } else if (MerchantBL.getMerchantInstance().isAppInvoke()) {
            if (StringsKt.equals(SDKConstants.DIRECT_APPINVOKE, appInvokeFrom, true)) {
                commonInfoForRisk.setBusinessFlow("APP_INVOKE");
            } else if (StringsKt.equals(SDKConstants.CHECKSUM_APPINVOKE, appInvokeFrom, true)) {
                commonInfoForRisk.setBusinessFlow("AUTO_APP_SDK");
            } else if (MerchantBL.getMerchantInstance().isFromAllInOneSDK()) {
                commonInfoForRisk.setBusinessFlow("AIO_SDK");
            } else if (!TextUtils.isEmpty(appInvokeFrom)) {
                commonInfoForRisk.setBusinessFlow(appInvokeFrom);
            }
        } else if (DirectPaymentBL.getInstance().getRequestClient() != null) {
            commonInfoForRisk.setBusinessFlow("DEFFER_CHECKOUT");
        } else if (DirectPaymentBL.getInstance().isPluginTransaction()) {
            commonInfoForRisk.setBusinessFlow("UPI_SDK");
        } else {
            commonInfoForRisk.setBusinessFlow("CUSTOM_CHECKOUT");
        }
        if (extraParamsFromSdk != null && extraParamsFromSdk.get("hybridPlatform") != null) {
            Object obj = extraParamsFromSdk.get("hybridPlatform");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            commonInfoForRisk.setHybridPlatform((String) obj);
        }
        return commonInfoForRisk;
    }

    public final String getJSONRiskParamsForRedirection() {
        try {
            Gson gson = new Gson();
            Type type = new TypeToken<RiskExtendedInfo>() { // from class: net.one97.paytm.nativesdk.Utils.RiskExtendedInfoHolder$getJSONRiskParamsForRedirection$type$1
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            return gson.toJson(getCommonInfoForRisk(), type);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String getPipedRiskParams() {
        StringBuilder sb2 = new StringBuilder();
        try {
            for (Map.Entry<String, Object> entry : ExtensionsKt.serializeToMap(getInfo()).entrySet()) {
                if (entry.getValue() != null) {
                    String key = entry.getKey();
                    sb2.append(((Object) key) + p497q7.SFMiYa.COLON + entry.getValue() + "|");
                }
            }
        } catch (Exception unused) {
        }
        return sb2.toString();
    }
}
