package com.paytmbank.erroranalytics.network;

import android.content.Context;
import android.net.Uri;
import com.paytm.sprint.sdk.sdui.engine.DataProviderConfig;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import com.paytmbank.erroranalytics.network.MY3jR;
import com.paytmbank.erroranalytics.utils.PBHawkEyeUploadManager;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBNetworkModuleErrorInterface;
import com.paytmbank.networkmodule.model.PBNetworkConnectionMatrices;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.networkmodule.utils.PBNetworkConstants;
import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import p254i8.AliKj1I;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements PBNetworkModuleErrorInterface {
    public static final void aXYSYCVY(int i10, String str, long j10, String str2, PBCommonNetworkCall.UserFacing userFacing, PBNetworkConnectionMatrices pBNetworkConnectionMatrices, MY3jR mY3jR, String str3, HashMap map, String str4, String str5, Context context, Map map2) {
        String str6;
        PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload = new PBHawkeyeErrorHandler.PBHawkEyePayload();
        pBHawkEyePayload.setResponseCode(i10);
        pBHawkEyePayload.setUri(Lx1jI.sgsBv(str));
        PBHawkeyeErrorHandler.EventType eventType = PBHawkeyeErrorHandler.EventType.ApiError;
        pBHawkEyePayload.setEventType(eventType.getStringValue());
        pBHawkEyePayload.setResponseTime(j10);
        if (str2 != null) {
            byte[] bytes = str2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            pBHawkEyePayload.setRequestSize(bytes.length);
        }
        if (i10 != 401 && i10 != 403 && i10 != 410) {
            if (userFacing != null) {
                pBHawkEyePayload.setUserFacing(userFacing.toString());
            } else {
                pBHawkEyePayload.setUserFacing("None");
            }
        }
        if (pBNetworkConnectionMatrices != null) {
            pBHawkEyePayload.setMetricConnectionTime(pBNetworkConnectionMatrices.getMetricConnectionTime());
            pBHawkEyePayload.setMetricDomainLookupTime(pBNetworkConnectionMatrices.getMetricDomainLookupTime());
            pBHawkEyePayload.setMetricRequestTime(pBNetworkConnectionMatrices.getMetricRequestTime());
            pBHawkEyePayload.setMetricResponseTime(pBNetworkConnectionMatrices.getMetricResponseTime());
            pBHawkEyePayload.setMetricSecureConnectionTime(pBNetworkConnectionMatrices.getMetricSecureConnectionTime());
            pBHawkEyePayload.setMetricTotalTime(pBNetworkConnectionMatrices.getMetricTotalTime());
            pBHawkEyePayload.setRequestWaitTime(pBNetworkConnectionMatrices.getRequestWaitTime());
            pBHawkEyePayload.setTotalRoundTripTime(pBNetworkConnectionMatrices.getTotalRoundTripTime());
            pBHawkEyePayload.setCustomValue1(pBNetworkConnectionMatrices.getThreadCount());
            pBHawkEyePayload.setNetworkStrength(pBNetworkConnectionMatrices.isCustomDNSUsed() ? 1.0d : 0.0d);
            int volleyApiPriority = pBNetworkConnectionMatrices.getVolleyApiPriority();
            mY3jR.getClass();
            if (volleyApiPriority == 0) {
                str6 = "low";
            } else if (volleyApiPriority == 1) {
                str6 = "normal";
            } else if (volleyApiPriority != 2) {
                str6 = volleyApiPriority != 3 ? null : DataProviderConfig.RENDER_MODE_IMMEDIATE;
            } else {
                str6 = "high";
            }
            pBHawkEyePayload.setApiPriority(str6);
            pBHawkEyePayload.setTlsVersion(eszJ2B0a(pBNetworkConnectionMatrices));
            pBHawkEyePayload.setCustomValue(pBNetworkConnectionMatrices.getServerResponseTime());
            pBHawkEyePayload.setNetworkSwitch(pBNetworkConnectionMatrices.getDnsPrefetchStatus());
        }
        if (str3 == null) {
            str3 = "";
        }
        pBHawkEyePayload.setCustomMessage(str3);
        if (map != null) {
            if (map.containsKey("protocol")) {
                pBHawkEyePayload.setCustomMessage1(String.valueOf(map.get("protocol")));
            }
            if (map.containsKey("network_library_name")) {
                pBHawkEyePayload.setCustomValue1(((PBNetworkModule.isHttp3Enabled() ? 1 : 0) * 10) + ((PBNetworkModule.isCronetEnabled() ? 1 : 0) * 100) + (String.valueOf(map.get("network_library_name")).contentEquals("Cronet") ? 1 : 0));
            }
            pBHawkEyePayload.setScreenName((String) map.get("screen_name"));
            pBHawkEyePayload.setxAppRid((String) map.get("x-app-rid"));
            String str7 = (String) map.get("flowName");
            if (str7 != null) {
                pBHawkEyePayload.setFlownName(str7);
            }
            if (map.containsKey(Lx1jI.aXYSYCVY)) {
                pBHawkEyePayload.setMid((String) map.get(Lx1jI.aXYSYCVY));
            }
            if (map.containsKey("akamai-corelationId")) {
                pBHawkEyePayload.setCustomMessage2((String) map.get("akamai-corelationId"));
            }
            if (map.containsKey("sslPins")) {
                pBHawkEyePayload.setCustomMessage2((String) map.get("sslPins"));
                pBHawkEyePayload.setCustomMessage(BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), PBNetworkConstants.KEY_SSL_CONFIG, null, 2, null));
            }
            if (map.containsKey("akamai-custom_error_code")) {
                Object obj = map.get("akamai-custom_error_code");
                Intrinsics.checkNotNull(obj);
                pBHawkEyePayload.setErrorCode(Integer.parseInt((String) obj));
            }
            if (map.containsKey("retryCount")) {
                Object obj2 = map.get("retryCount");
                Intrinsics.checkNotNull(obj2);
                pBHawkEyePayload.setRetryCount(Integer.parseInt((String) obj2));
            }
        }
        if (str4 != null) {
            pBHawkEyePayload.setVerticalName(str4);
        } else {
            pBHawkEyePayload.setVerticalName(PBCommonNetworkCall.VerticalId.PB_ERROR_SDK.toString());
        }
        pBHawkEyePayload.setErrorMsg(str5);
        PBHawkeyeErrorHandler.INSTANCE.sendEventToPaytmBankErrorAnalytics(pBHawkEyePayload, eventType.getStringValue(), context, true);
    }

    public static final void eLbhX59K(int i10, String str, long j10, String str2, PBCommonNetworkCall.UserFacing userFacing, PBNetworkConnectionMatrices pBNetworkConnectionMatrices, MY3jR mY3jR, HashMap map, String str3, String str4, Context context, Map map2) {
        String str5;
        PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload = new PBHawkeyeErrorHandler.PBHawkEyePayload();
        pBHawkEyePayload.setResponseCode(i10);
        pBHawkEyePayload.setUri(Lx1jI.sgsBv(str));
        PBHawkeyeErrorHandler.EventType eventType = PBHawkeyeErrorHandler.EventType.ApiError;
        pBHawkEyePayload.setEventType(eventType.getStringValue());
        pBHawkEyePayload.setResponseTime(j10);
        if (str2 != null) {
            byte[] bytes = str2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            pBHawkEyePayload.setRequestSize(bytes.length);
        }
        if (i10 != 401 && i10 != 403 && i10 != 410) {
            if (userFacing != null) {
                pBHawkEyePayload.setUserFacing(userFacing.toString());
            } else {
                pBHawkEyePayload.setUserFacing("None");
            }
        }
        if (pBNetworkConnectionMatrices != null) {
            pBHawkEyePayload.setMetricConnectionTime(pBNetworkConnectionMatrices.getMetricConnectionTime());
            pBHawkEyePayload.setMetricDomainLookupTime(pBNetworkConnectionMatrices.getMetricDomainLookupTime());
            pBHawkEyePayload.setMetricRequestTime(pBNetworkConnectionMatrices.getMetricRequestTime());
            pBHawkEyePayload.setMetricResponseTime(pBNetworkConnectionMatrices.getMetricResponseTime());
            pBHawkEyePayload.setMetricSecureConnectionTime(pBNetworkConnectionMatrices.getMetricSecureConnectionTime());
            pBHawkEyePayload.setMetricTotalTime(pBNetworkConnectionMatrices.getMetricTotalTime());
            pBHawkEyePayload.setRequestWaitTime(pBNetworkConnectionMatrices.getRequestWaitTime());
            pBHawkEyePayload.setTotalRoundTripTime(pBNetworkConnectionMatrices.getTotalRoundTripTime());
            pBHawkEyePayload.setCustomValue1(pBNetworkConnectionMatrices.getThreadCount());
            pBHawkEyePayload.setNetworkStrength(pBNetworkConnectionMatrices.isCustomDNSUsed() ? 1.0d : 0.0d);
            int volleyApiPriority = pBNetworkConnectionMatrices.getVolleyApiPriority();
            mY3jR.getClass();
            if (volleyApiPriority == 0) {
                str5 = "low";
            } else if (volleyApiPriority == 1) {
                str5 = "normal";
            } else if (volleyApiPriority != 2) {
                str5 = volleyApiPriority != 3 ? null : DataProviderConfig.RENDER_MODE_IMMEDIATE;
            } else {
                str5 = "high";
            }
            pBHawkEyePayload.setApiPriority(str5);
            pBHawkEyePayload.setTlsVersion(eszJ2B0a(pBNetworkConnectionMatrices));
            pBHawkEyePayload.setCustomValue(pBNetworkConnectionMatrices.getServerResponseTime());
            pBHawkEyePayload.setNetworkSwitchCount(BankAppManager.INSTANCE.aXYSYCVY().getBoolean("networkEnableEagerInit_33", false) ? 1 : 0);
            pBHawkEyePayload.setNetworkSwitch(pBNetworkConnectionMatrices.getDnsPrefetchStatus());
            if (pBNetworkConnectionMatrices.getGrn() != null) {
                String grn = pBNetworkConnectionMatrices.getGrn();
                Intrinsics.checkNotNullExpressionValue(grn, "getGrn(...)");
                if (!StringsKt.isBlank(grn)) {
                    pBHawkEyePayload.setClientIP(grn);
                }
            }
        }
        if (map != null) {
            if (map.containsKey("protocol")) {
                pBHawkEyePayload.setCustomMessage1(String.valueOf(map.get("protocol")));
            }
            if (map.containsKey("network_library_name")) {
                pBHawkEyePayload.setCustomValue1(((PBNetworkModule.isHttp3Enabled() ? 1 : 0) * 10) + ((PBNetworkModule.isCronetEnabled() ? 1 : 0) * 100) + (String.valueOf(map.get("network_library_name")).contentEquals("Cronet") ? 1 : 0));
            }
            pBHawkEyePayload.setScreenName((String) map.get("screen_name"));
            pBHawkEyePayload.setxAppRid((String) map.get("x-app-rid"));
            String str6 = (String) map.get("flowName");
            if (str6 != null) {
                pBHawkEyePayload.setFlownName(str6);
            }
            if (map.containsKey("mid")) {
                pBHawkEyePayload.setMid((String) map.get("mid"));
            }
            if (map.containsKey("akamai-corelationId")) {
                pBHawkEyePayload.setCustomMessage2((String) map.get("akamai-corelationId"));
            }
            if (map.containsKey("sslPins")) {
                pBHawkEyePayload.setCustomMessage2((String) map.get("sslPins"));
                pBHawkEyePayload.setCustomMessage(BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), PBNetworkConstants.KEY_SSL_CONFIG, null, 2, null));
            }
            if (map.containsKey("akamai-custom_error_code")) {
                Object obj = map.get("akamai-custom_error_code");
                Intrinsics.checkNotNull(obj);
                pBHawkEyePayload.setErrorCode(Integer.parseInt((String) obj));
            }
            if (map.containsKey("retryCount")) {
                Object obj2 = map.get("retryCount");
                Intrinsics.checkNotNull(obj2);
                pBHawkEyePayload.setRetryCount(Integer.parseInt((String) obj2));
            }
        }
        if (str3 != null) {
            pBHawkEyePayload.setVerticalName(str3);
        } else {
            pBHawkEyePayload.setVerticalName(PBCommonNetworkCall.VerticalId.PB_ERROR_SDK.toString());
        }
        pBHawkEyePayload.setErrorMsg(str4);
        PBHawkeyeErrorHandler.INSTANCE.sendEventToPaytmBankErrorAnalytics(pBHawkEyePayload, eventType.getStringValue(), context, true);
    }

    public static String eszJ2B0a(PBNetworkConnectionMatrices pBNetworkConnectionMatrices) {
        if (pBNetworkConnectionMatrices.getTlsVersion() == null || pBNetworkConnectionMatrices.getCipherSuite() == null) {
            return null;
        }
        return pBNetworkConnectionMatrices.getTlsVersion() + "|" + pBNetworkConnectionMatrices.getCipherSuite();
    }

    public static final void ivfTYNl(PBNetworkResponse pBNetworkResponse, Map map, int i10, String str, long j10, String str2, PBNetworkConnectionMatrices pBNetworkConnectionMatrices, MY3jR mY3jR, PBCommonNetworkCall.UserFacing userFacing, HashMap map2, String str3, Context context) {
        String str4;
        PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload = new PBHawkeyeErrorHandler.PBHawkEyePayload();
        Intrinsics.checkNotNull(pBNetworkResponse);
        String str5 = pBNetworkResponse.headers.get("cf-ray");
        if (str5 != null) {
            pBHawkEyePayload.setCfRay(str5);
        }
        pBHawkEyePayload.setAcceptEncoding((String) map.getOrDefault("Accept-Encoding", "None"));
        pBHawkEyePayload.setContentEncoding(pBNetworkResponse.headers.getOrDefault("Content-Encoding", "None"));
        byte[] bArr = pBNetworkResponse.data;
        if (bArr != null) {
            pBHawkEyePayload.setResponseSize(bArr.length);
            pBHawkEyePayload.setDeCompSize(pBNetworkResponse.data.length);
        }
        pBHawkEyePayload.setResponseCode(i10);
        pBHawkEyePayload.setUri(Lx1jI.sgsBv(str));
        pBHawkEyePayload.setEventType(PBHawkeyeErrorHandler.EventType.ApiLog.getStringValue());
        pBHawkEyePayload.setResponseTime(j10);
        if (str2 != null) {
            byte[] bytes = str2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            pBHawkEyePayload.setRequestSize(bytes.length);
        }
        if (pBNetworkConnectionMatrices != null) {
            pBHawkEyePayload.setMetricConnectionTime(pBNetworkConnectionMatrices.getMetricConnectionTime());
            pBHawkEyePayload.setMetricDomainLookupTime(pBNetworkConnectionMatrices.getMetricDomainLookupTime());
            pBHawkEyePayload.setMetricRequestTime(pBNetworkConnectionMatrices.getMetricRequestTime());
            pBHawkEyePayload.setMetricResponseTime(pBNetworkConnectionMatrices.getMetricResponseTime());
            pBHawkEyePayload.setMetricSecureConnectionTime(pBNetworkConnectionMatrices.getMetricSecureConnectionTime());
            pBHawkEyePayload.setMetricTotalTime(pBNetworkConnectionMatrices.getMetricTotalTime());
            pBHawkEyePayload.setRequestWaitTime(pBNetworkConnectionMatrices.getRequestWaitTime());
            pBHawkEyePayload.setTotalRoundTripTime(pBNetworkConnectionMatrices.getTotalRoundTripTime());
            pBHawkEyePayload.setCustomValue1(pBNetworkConnectionMatrices.getThreadCount());
            pBHawkEyePayload.setCacheHit(pBNetworkConnectionMatrices.getCacheMatrices().isCacheServed());
            int volleyApiPriority = pBNetworkConnectionMatrices.getVolleyApiPriority();
            mY3jR.getClass();
            if (volleyApiPriority == 0) {
                str4 = "low";
            } else if (volleyApiPriority == 1) {
                str4 = "normal";
            } else if (volleyApiPriority != 2) {
                str4 = volleyApiPriority != 3 ? null : DataProviderConfig.RENDER_MODE_IMMEDIATE;
            } else {
                str4 = "high";
            }
            pBHawkEyePayload.setApiPriority(str4);
            pBHawkEyePayload.setTlsVersion(eszJ2B0a(pBNetworkConnectionMatrices));
            pBHawkEyePayload.setCustomValue(pBNetworkConnectionMatrices.getServerResponseTime());
            pBHawkEyePayload.setNetworkSwitchCount(BankAppManager.INSTANCE.aXYSYCVY().getBoolean("networkEnableEagerInit_33", false) ? 1 : 0);
            pBHawkEyePayload.setNetworkSwitch(pBNetworkConnectionMatrices.getDnsPrefetchStatus());
            pBHawkEyePayload.setNetworkStrength(pBNetworkConnectionMatrices.isCustomDNSUsed() ? 1.0d : 0.0d);
            if (pBNetworkConnectionMatrices.getGrn() != null) {
                String grn = pBNetworkConnectionMatrices.getGrn();
                Intrinsics.checkNotNullExpressionValue(grn, "getGrn(...)");
                if (!StringsKt.isBlank(grn)) {
                    pBHawkEyePayload.setClientIP(grn);
                }
            }
        }
        if (i10 != 401 && i10 != 403 && i10 != 410) {
            if (userFacing != null) {
                pBHawkEyePayload.setUserFacing(userFacing.toString());
            } else {
                pBHawkEyePayload.setUserFacing("None");
            }
        }
        if (map2 != null) {
            if (map2.containsKey("protocol")) {
                pBHawkEyePayload.setCustomMessage1(String.valueOf(map2.get("protocol")));
            }
            if (map2.containsKey("network_library_name")) {
                boolean zContentEquals = String.valueOf(map2.get("network_library_name")).contentEquals("Cronet");
                pBHawkEyePayload.setCustomValue1(((PBNetworkModule.isHttp3Enabled() ? 1 : 0) * 10) + ((PBNetworkModule.isCronetEnabled() ? 1 : 0) * 100) + (zContentEquals ? 1 : 0));
                if (zContentEquals) {
                    Map<String, String> map3 = pBNetworkResponse.headers;
                    if (map3 != null) {
                        try {
                            if (map3.containsKey("Content-Length")) {
                                String str6 = pBNetworkResponse.headers.get("Content-Length");
                                Intrinsics.checkNotNull(str6);
                                pBHawkEyePayload.setResponseSize(Integer.parseInt(str6));
                            } else {
                                Map<String, String> map4 = pBNetworkResponse.headers;
                                Locale locale = Locale.getDefault();
                                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                                String lowerCase = "Content-Length".toLowerCase(locale);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (map4.containsKey(lowerCase)) {
                                    Map<String, String> map5 = pBNetworkResponse.headers;
                                    Locale ROOT = Locale.ROOT;
                                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                                    String lowerCase2 = "Content-Length".toLowerCase(ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                    String str7 = map5.get(lowerCase2);
                                    pBHawkEyePayload.setResponseSize(str7 != null ? Integer.parseInt(str7) : 0);
                                }
                            }
                        } catch (Exception unused) {
                            mY3jR.getClass();
                        }
                    }
                    if (map2.containsKey("Content-Encoding")) {
                        pBHawkEyePayload.setContentEncoding((String) map2.get("Content-Encoding"));
                    }
                }
            }
            pBHawkEyePayload.setScreenName((String) map2.get("screen_name"));
            pBHawkEyePayload.setxAppRid((String) map2.get("x-app-rid"));
            String str8 = (String) map2.get("flowName");
            if (str8 != null) {
                pBHawkEyePayload.setFlownName(str8);
            }
            if (map2.containsKey("mid")) {
                pBHawkEyePayload.setMid((String) map2.get("mid"));
            }
            if (map2.containsKey("retryCount")) {
                Object obj = map2.get("retryCount");
                Intrinsics.checkNotNull(obj);
                pBHawkEyePayload.setRetryCount(Integer.parseInt((String) obj));
            }
            if (map2.containsKey("homeSettled")) {
                pBHawkEyePayload.setErrorMsg("pre-home-settle");
            }
            if (map2.containsKey("decompressionTime")) {
                Object obj2 = map2.get("decompressionTime");
                Intrinsics.checkNotNull(obj2);
                pBHawkEyePayload.setDeCompTime(Long.parseLong((String) obj2));
            }
            if (map2.containsKey("decompressedSize")) {
                Object obj3 = map2.get("decompressedSize");
                Intrinsics.checkNotNull(obj3);
                pBHawkEyePayload.setDeCompSize(Long.parseLong((String) obj3));
            }
        }
        if (str3 != null) {
            pBHawkEyePayload.setVerticalName(str3);
        } else {
            pBHawkEyePayload.setVerticalName(PBCommonNetworkCall.VerticalId.PB_ERROR_SDK.toString());
        }
        if (context != null) {
            PBHawkeyeErrorHandler.INSTANCE.sendEventToPaytmBankErrorAnalytics(pBHawkEyePayload, PBHawkeyeErrorHandler.EventType.ApiLog.getStringValue(), context, true);
        }
    }

    public static final void zDWsfFRp(MY3jR mY3jR, String str, String str2, String str3) {
        Context appContext;
        mY3jR.getClass();
        PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload = new PBHawkeyeErrorHandler.PBHawkEyePayload();
        pBHawkEyePayload.setFlownName(str2);
        pBHawkEyePayload.setErrorMsg(str);
        if (str3 != null) {
            pBHawkEyePayload.setScreenName(str3);
        }
        PBHawkEyeUploadManager hawkEyeUploadManager = PaytmBankErrorAnalytics.INSTANCE.getInstance().getHawkEyeUploadManager();
        if (hawkEyeUploadManager == null || (appContext = hawkEyeUploadManager.getAppContext()) == null) {
            return;
        }
        PBHawkeyeErrorHandler.INSTANCE.sendEventToPaytmBankErrorAnalytics(pBHawkEyePayload, PBHawkeyeErrorHandler.EventType.LocalError.getStringValue(), appContext, true);
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleErrorInterface
    public final void onApiError(final Context context, final int i10, final String str, final String str2, final String str3, final long j10, final PBCommonNetworkCall.UserFacing userFacing, final HashMap map, final String str4, final PBNetworkConnectionMatrices pBNetworkConnectionMatrices, final Map map2) {
        Intrinsics.checkNotNullParameter(context, "context");
        PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        if (map == null || map.get("exception_name") == null || !Intrinsics.areEqual(map.get("exception_name"), "out_of_memory_exception")) {
            AliKj1I.eszJ2B0a.execute(new Runnable() { // from class: l8.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    MY3jR.eLbhX59K(i10, str, j10, str2, userFacing, pBNetworkConnectionMatrices, this, map, str4, str3, context, map2);
                }
            });
        } else {
            Uri.parse(str).buildUpon().clearQuery().toString();
        }
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleErrorInterface
    public final void onApiSuccess(final Context context, final int i10, final String str, final String str2, final long j10, final PBNetworkResponse pBNetworkResponse, final PBCommonNetworkCall.UserFacing userFacing, final HashMap map, final String str3, final PBNetworkConnectionMatrices pBNetworkConnectionMatrices, double d10, final Map mRequestHeaders) {
        Intrinsics.checkNotNullParameter(mRequestHeaders, "mRequestHeaders");
        PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        AliKj1I.eszJ2B0a.execute(new Runnable() { // from class: l8.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                MY3jR.ivfTYNl(pBNetworkResponse, mRequestHeaders, i10, str, j10, str2, pBNetworkConnectionMatrices, this, userFacing, map, str3, context);
            }
        });
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleErrorInterface
    public final void onError(Context context, int i10, String str, String str2, String str3, long j10, PBCommonNetworkCall.UserFacing userFacing, HashMap map, PBCommonNetworkCall.VerticalId verticalId, PBNetworkConnectionMatrices pBNetworkConnectionMatrices, Map map2) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        if (verticalId == null || (string = verticalId.toString()) == null) {
            string = "";
        }
        onApiError(context, i10, str, str2, str3, j10, userFacing, map, string, pBNetworkConnectionMatrices, map2);
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleErrorInterface
    public final void onLowInternet(final String str, final String str2, final String str3) {
        AliKj1I.eszJ2B0a.execute(new Runnable() { // from class: l8.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                MY3jR.zDWsfFRp(this.njNibPNp, str2, str, str3);
            }
        });
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleErrorInterface
    public final void onSuccess(Context context, int i10, String str, String str2, long j10, PBNetworkResponse pBNetworkResponse, PBCommonNetworkCall.UserFacing userFacing, HashMap map, PBCommonNetworkCall.VerticalId verticalId, PBNetworkConnectionMatrices pBNetworkConnectionMatrices, double d10, Map requestHeaders) {
        String string;
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        if (verticalId == null || (string = verticalId.toString()) == null) {
            string = "";
        }
        onApiSuccess(context, i10, str, str2, j10, pBNetworkResponse, userFacing, map, string, pBNetworkConnectionMatrices, d10, requestHeaders);
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleErrorInterface
    public final void onError(Context context, int i10, String url, String str, String str2, long j10, PBCommonNetworkCall.UserFacing userFacing, HashMap additionalParam, PBCommonNetworkCall.VerticalId verticalId, PBNetworkConnectionMatrices pBNetworkConnectionMatrices, String str3, Map map) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(additionalParam, "additionalParam");
        PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        if (verticalId == null || (string = verticalId.toString()) == null) {
            string = "";
        }
        onApiError(context, i10, url, str, str2, j10, userFacing, additionalParam, string, pBNetworkConnectionMatrices, str3, map);
    }

    @Override // com.paytmbank.networkmodule.PBNetworkModuleErrorInterface
    public final void onApiError(final Context context, final int i10, final String url, final String str, final String str2, final long j10, final PBCommonNetworkCall.UserFacing userFacing, final HashMap additionalParam, final String str3, final PBNetworkConnectionMatrices pBNetworkConnectionMatrices, final String str4, final Map map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(additionalParam, "additionalParam");
        PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
        if (additionalParam.get("exception_name") != null && Intrinsics.areEqual(additionalParam.get("exception_name"), "out_of_memory_exception")) {
            Uri.parse(url).buildUpon().clearQuery().toString();
        } else {
            AliKj1I.eszJ2B0a.execute(new Runnable() { // from class: l8.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    MY3jR.aXYSYCVY(i10, url, j10, str, userFacing, pBNetworkConnectionMatrices, this, str4, additionalParam, str3, str2, context, map);
                }
            });
        }
    }
}
