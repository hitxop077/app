package net.one97.paytm.phoenix.util;

import android.content.Context;
import android.text.TextUtils;
import com.android.volley.toolbox.HttpClientStack;
import com.paytm.network.ApiRequestPriority;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ZTkvew3 {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public CJRCommonNetworkCallBuilder eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(Map map, String str) {
            if (map == null) {
                return;
            }
            if (map.containsKey("enableIpv6") || map.containsKey("enableOkhttp") || map.containsKey("setZrt") || map.containsKey("setApt") || map.containsKey("setNonce") || map.containsKey("shouldSendIntegrityToken")) {
                Object obj = map.get("setNonce");
                if (obj instanceof String) {
                    int length = ((String) obj).length();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("len=");
                    sb2.append(length);
                }
                Object obj2 = map.get("enableIpv6");
                Object obj3 = map.get("enableOkhttp");
                Object obj4 = map.get("setZrt");
                Object obj5 = map.get("setApt");
                Object obj6 = map.get("shouldSendIntegrityToken");
                Objects.toString(obj2);
                Objects.toString(obj3);
                Objects.toString(obj4);
                Objects.toString(obj5);
                Objects.toString(obj6);
            }
        }

        public MY3jR() {
        }
    }

    public final ApiRequestPriority aXYSYCVY(String str) {
        if (str != null && str.length() != 0 && str != null) {
            try {
                return ApiRequestPriority.valueOf(str);
            } catch (Exception e10) {
                YcaGN.eszJ2B0a.eszJ2B0a("PhoenixRequestHelper", "Exception in getApiPriority: " + e10.getMessage());
            }
        }
        return null;
    }

    public final CJRCommonNetworkCall.MethodType eLbhX59K(String str) {
        if (StringsKt.equals(str, "GET", true)) {
            return CJRCommonNetworkCall.MethodType.GET;
        }
        if (StringsKt.equals(str, "POST", true)) {
            return CJRCommonNetworkCall.MethodType.POST;
        }
        if (StringsKt.equals(str, "PUT", true)) {
            return CJRCommonNetworkCall.MethodType.PUT;
        }
        if (StringsKt.equals(str, "DELETE", true)) {
            return CJRCommonNetworkCall.MethodType.DELETE;
        }
        if (StringsKt.equals(str, "HEAD", true)) {
            return CJRCommonNetworkCall.MethodType.HEAD;
        }
        if (StringsKt.equals(str, "OPTIONS", true)) {
            return CJRCommonNetworkCall.MethodType.OPTIONS;
        }
        if (StringsKt.equals(str, "TRACE", true)) {
            return CJRCommonNetworkCall.MethodType.TRACE;
        }
        if (StringsKt.equals(str, HttpClientStack.HttpPatch.METHOD_NAME, true)) {
            return CJRCommonNetworkCall.MethodType.PATCH;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:220:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:222:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:224:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:226:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:233:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:236:0x0307  */
    /* JADX WARN: Code duplicated, block: B:237:0x030e  */
    /* JADX WARN: Code duplicated, block: B:240:0x0317  */
    /* JADX WARN: Code duplicated, block: B:242:0x031b  */
    /* JADX WARN: Code duplicated, block: B:249:0x0334  */
    /* JADX WARN: Code duplicated, block: B:256:0x034a  */
    /* JADX WARN: Code duplicated, block: B:263:0x0360  */
    /* JADX WARN: Code duplicated, block: B:266:0x036a  */
    /* JADX WARN: Code duplicated, block: B:268:0x0370  */
    /* JADX WARN: Code duplicated, block: B:269:0x0378  */
    /* JADX WARN: Code duplicated, block: B:272:0x037d  */
    /* JADX WARN: Code duplicated, block: B:273:0x0380  */
    /* JADX WARN: Code duplicated, block: B:275:0x0383  */
    /* JADX WARN: Code duplicated, block: B:278:0x038a  */
    /* JADX WARN: Code duplicated, block: B:280:0x038d  */
    /* JADX WARN: Code duplicated, block: B:283:0x039b  */
    /* JADX WARN: Code duplicated, block: B:287:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:289:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:296:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:300:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:302:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:305:0x03db  */
    /* JADX WARN: Code duplicated, block: B:307:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:309:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:317:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:320:0x0404  */
    /* JADX WARN: Code duplicated, block: B:322:0x040c  */
    /* JADX WARN: Code duplicated, block: B:326:0x0419  */
    /* JADX WARN: Code duplicated, block: B:328:0x041d  */
    /* JADX WARN: Code duplicated, block: B:336:0x0435  */
    /* JADX WARN: Code duplicated, block: B:340:0x0448  */
    /* JADX WARN: Code duplicated, block: B:342:0x044c  */
    /* JADX WARN: Code duplicated, block: B:345:0x0457  */
    /* JADX WARN: Code duplicated, block: B:348:0x045f  */
    /* JADX WARN: Code duplicated, block: B:350:0x0463  */
    /* JADX WARN: Code duplicated, block: B:353:0x046c  */
    /* JADX WARN: Code duplicated, block: B:355:0x0470  */
    /* JADX WARN: Code duplicated, block: B:359:0x047f  */
    /* JADX WARN: Code duplicated, block: B:361:0x0483  */
    /* JADX WARN: Code duplicated, block: B:364:0x048e  */
    /* JADX WARN: Code duplicated, block: B:367:0x0496  */
    /* JADX WARN: Code duplicated, block: B:369:0x049a  */
    /* JADX WARN: Code duplicated, block: B:373:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:375:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:378:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:380:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:383:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:385:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:388:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:390:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:393:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:395:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:398:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:400:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:405:0x050a  */
    /* JADX WARN: Code duplicated, block: B:412:0x0520  */
    /* JADX WARN: Code duplicated, block: B:430:0x0551  */
    /* JADX WARN: Code duplicated, block: B:431:0x0556  */
    public final CJRCommonNetworkCall eszJ2B0a(Context context, String str, PaytmCommonApiListener paytmCommonApiListener, Map map, Map map2, CJRCommonNetworkCall.MethodType methodType, String str2, IJRPaytmDataModel iJRPaytmDataModel, CJRCommonNetworkCall.UserFacing userFacing, Map map3) {
        String str3;
        List list;
        String str4;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder;
        Boolean bool;
        boolean z10;
        boolean z11;
        String str5;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder2;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder3;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder4;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder5;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder6;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder7;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder8;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder9;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder10;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder11;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder12;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder13;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder14;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder15;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder16;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder17;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder18;
        Boolean bool2;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder19;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder20;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder21;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder22;
        Map<String, String> mutableMap;
        Object obj;
        String str6;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder23;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder24;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder25;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder26;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder27;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder28;
        int iIntValue;
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder29;
        this.eszJ2B0a = new CJRCommonNetworkCallBuilder().setContext(context).setType(methodType).setUserFacing(userFacing).setScreenName(context != null ? context.getClass().getSimpleName() : null).setUrl(str).setModel(iJRPaytmDataModel).setPaytmCommonApiListener(paytmCommonApiListener);
        aXYSYCVY.aXYSYCVY(map3, str);
        Object obj2 = map3 != null ? map3.get("volleyCacheKey") : null;
        String str7 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map3 != null ? map3.get("verticalName") : null;
        Object obj4 = map3 != null ? map3.get("timeOut") : null;
        Integer num = obj4 instanceof Integer ? (Integer) obj4 : null;
        Object obj5 = map3 != null ? map3.get("setDefaultParamsNeeded") : null;
        Boolean bool3 = obj5 instanceof Boolean ? (Boolean) obj5 : null;
        Object obj6 = map3 != null ? map3.get("screenName") : null;
        String str8 = obj6 instanceof String ? (String) obj6 : null;
        boolean z12 = (map3 != null ? map3.getOrDefault("Is_custom_deeplink", Boolean.FALSE) : null) instanceof Boolean;
        Object obj7 = map3 != null ? map3.get("shouldHandleError") : null;
        Boolean bool4 = obj7 instanceof Boolean ? (Boolean) obj7 : null;
        Object obj8 = map3 != null ? map3.get("skipSiteIdInUrl") : null;
        Boolean bool5 = obj8 instanceof Boolean ? (Boolean) obj8 : null;
        Object obj9 = map3 != null ? map3.get("appendSimSubscriptionId") : null;
        Boolean bool6 = obj9 instanceof Boolean ? (Boolean) obj9 : null;
        Object obj10 = map3 != null ? map3.get("setNoNetworkCacheEnabled") : null;
        Boolean bool7 = obj10 instanceof Boolean ? (Boolean) obj10 : null;
        Object obj11 = map3 != null ? map3.get("retry_count") : null;
        Integer num2 = obj11 instanceof Integer ? (Integer) obj11 : null;
        Object obj12 = map3 != null ? map3.get("apiPriority") : null;
        String str9 = obj12 instanceof String ? (String) obj12 : null;
        Object obj13 = map3 != null ? map3.get("sourceVerticalName") : null;
        Integer num3 = num;
        String str10 = obj13 instanceof String ? (String) obj13 : null;
        Object obj14 = map3 != null ? map3.get("shouldSendIntegrityToken") : null;
        Boolean bool8 = bool3;
        Boolean bool9 = obj14 instanceof Boolean ? (Boolean) obj14 : null;
        Object obj15 = map3 != null ? map3.get("shouldSendDeviceFingerprint") : null;
        Integer num4 = num2;
        Boolean bool10 = obj15 instanceof Boolean ? (Boolean) obj15 : null;
        boolean zAreEqual = map3 != null ? Intrinsics.areEqual(map3.get("enableAdditionalLogging"), Boolean.TRUE) : false;
        Object obj16 = map3 != null ? map3.get("enableIpv6") : null;
        boolean z13 = zAreEqual;
        Boolean bool11 = obj16 instanceof Boolean ? (Boolean) obj16 : null;
        Object obj17 = map3 != null ? map3.get("enableOkhttp") : null;
        Boolean bool12 = bool11;
        Boolean bool13 = obj17 instanceof Boolean ? (Boolean) obj17 : null;
        Object obj18 = map3 != null ? map3.get("enableNetworkSwitch") : null;
        Boolean bool14 = bool13;
        Boolean bool15 = obj18 instanceof Boolean ? (Boolean) obj18 : null;
        Object obj19 = map3 != null ? map3.get("setZrt") : null;
        Boolean bool16 = bool15;
        Boolean bool17 = obj19 instanceof Boolean ? (Boolean) obj19 : null;
        boolean zBooleanValue = bool17 != null ? bool17.booleanValue() : false;
        Object obj20 = map3 != null ? map3.get("setApt") : null;
        boolean z14 = zBooleanValue;
        Boolean bool18 = obj20 instanceof Boolean ? (Boolean) obj20 : null;
        boolean zBooleanValue2 = bool18 != null ? bool18.booleanValue() : false;
        Object obj21 = map3 != null ? map3.get("setNonce") : null;
        boolean z15 = zBooleanValue2;
        String str11 = obj21 instanceof String ? (String) obj21 : null;
        Object obj22 = map3 != null ? map3.get("setE2EEncryption") : null;
        String str12 = str11;
        Boolean bool19 = obj22 instanceof Boolean ? (Boolean) obj22 : null;
        boolean zBooleanValue3 = bool19 != null ? bool19.booleanValue() : false;
        Object obj23 = map3 != null ? map3.get("enableSigner") : null;
        boolean z16 = zBooleanValue3;
        Boolean bool20 = obj23 instanceof Boolean ? (Boolean) obj23 : null;
        boolean zBooleanValue4 = bool20 != null ? bool20.booleanValue() : false;
        Object obj24 = map3 != null ? map3.get("signerHeaders") : null;
        boolean z17 = zBooleanValue4;
        List list2 = obj24 instanceof List ? (List) obj24 : null;
        if (list2 == null || list2.isEmpty()) {
            list2 = null;
        }
        if (str7 == null || str7.length() == 0) {
            str3 = "networkCallBuilder";
        } else {
            str3 = "networkCallBuilder";
            CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder30 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder30 = null;
            }
            cJRCommonNetworkCallBuilder30.setVolleyCacheKey(str7);
        }
        if (map3 != null) {
            list = list2;
            if (map3.containsKey("mini_apps_aid")) {
                Object obj25 = map3.get("mini_apps_aid");
                Intrinsics.checkNotNull(obj25, "null cannot be cast to non-null type kotlin.String");
                if (!TextUtils.isEmpty((String) obj25)) {
                    Object obj26 = map3.get("mini_apps_aid");
                    Intrinsics.checkNotNull(obj26, "null cannot be cast to non-null type kotlin.String");
                    str4 = (String) obj26;
                }
            }
            if (obj3 != null) {
                cJRCommonNetworkCallBuilder29 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder29 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder29 = null;
                }
                cJRCommonNetworkCallBuilder29.setVerticalName(obj3.toString());
                YcaGN.eszJ2B0a.eszJ2B0a("PhoenixRequestHelper", "EffectiveVerticalName for MiniApps:: " + obj3);
                Unit unit = Unit.INSTANCE;
            } else {
                cJRCommonNetworkCallBuilder = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder = null;
                }
                cJRCommonNetworkCallBuilder.setVerticalId(CJRCommonNetworkCall.VerticalId.f809H5);
                YcaGN.eszJ2B0a.eszJ2B0a("PhoenixRequestHelper", "EffectiveVerticalName for MiniApps set to H5 as default");
                Unit unit2 = Unit.INSTANCE;
            }
            if (num3 != null && num3.intValue() != 0) {
                cJRCommonNetworkCallBuilder28 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder28 = null;
                }
                if (methodType == CJRCommonNetworkCall.MethodType.GET) {
                    iIntValue = num3.intValue() / 3;
                } else {
                    iIntValue = num3.intValue();
                }
                cJRCommonNetworkCallBuilder28.setTimeOut(iIntValue);
            }
            if (bool8 != null) {
                cJRCommonNetworkCallBuilder27 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder27 = null;
                }
                cJRCommonNetworkCallBuilder27.setDefaultParamsNeeded(bool8.booleanValue());
            }
            if (bool5 != null && Intrinsics.areEqual(bool5, Boolean.TRUE)) {
                cJRCommonNetworkCallBuilder26 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder26 = null;
                }
                cJRCommonNetworkCallBuilder26.setShouldAddSiteIdInUrl(false);
            }
            if (bool6 != null && Intrinsics.areEqual(bool6, Boolean.TRUE)) {
                cJRCommonNetworkCallBuilder25 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder25 = null;
                }
                cJRCommonNetworkCallBuilder25.appendSimSubscriptionId(true);
            }
            if (bool4 != null && Intrinsics.areEqual(bool4, Boolean.FALSE)) {
                cJRCommonNetworkCallBuilder24 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder24 = null;
                }
                cJRCommonNetworkCallBuilder24.setRetryCount(0);
            }
            if (map != null) {
                mutableMap = MapsKt.toMutableMap(map);
                if (map3 != null) {
                    obj = map3.get("ssoKey");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str6 = (String) obj;
                } else {
                    str6 = null;
                }
                if (str6 != null) {
                    if (str6.length() <= 0) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        mutableMap.put(str6, p497q7.LNd998w.d3penA(context));
                        mutableMap.toString();
                    }
                }
                cJRCommonNetworkCallBuilder23 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder23 = null;
                }
                cJRCommonNetworkCallBuilder23.setRequestHeaders(mutableMap);
            }
            if (!TextUtils.isEmpty(str2)) {
                cJRCommonNetworkCallBuilder22 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder22 = null;
                }
                cJRCommonNetworkCallBuilder22.setRequestBody(str2);
            }
            if (map2 != null && !map2.isEmpty()) {
                cJRCommonNetworkCallBuilder21 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder21 = null;
                }
                cJRCommonNetworkCallBuilder21.setRequestQueryParamsMap(map2);
            }
            if (!TextUtils.isEmpty(str4)) {
                cJRCommonNetworkCallBuilder20 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder20 = null;
                }
                cJRCommonNetworkCallBuilder20.setMid(str4);
            }
            if (bool7 != null) {
                bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(bool7, bool2)) {
                    cJRCommonNetworkCallBuilder19 = this.eszJ2B0a;
                    if (cJRCommonNetworkCallBuilder19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str3);
                        cJRCommonNetworkCallBuilder19 = null;
                    }
                    cJRCommonNetworkCallBuilder19.setNoNetworkCache(bool2);
                }
            }
            if (str8 != null && str8.length() != 0) {
                cJRCommonNetworkCallBuilder18 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder18 = null;
                }
                cJRCommonNetworkCallBuilder18.setScreenName(str8);
            }
            if (num4 != null) {
                int iIntValue2 = num4.intValue();
                cJRCommonNetworkCallBuilder17 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder17 = null;
                }
                cJRCommonNetworkCallBuilder17.setRetryCount(iIntValue2);
            }
            if (aXYSYCVY(str9) != null) {
                cJRCommonNetworkCallBuilder16 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder16 = null;
                }
                cJRCommonNetworkCallBuilder16.setApiRequestPriority(aXYSYCVY(str9));
            }
            if (str10 != 0 && str10.length() != 0) {
                cJRCommonNetworkCallBuilder15 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder15 = null;
                }
                cJRCommonNetworkCallBuilder15.setFlowName(str10);
            }
            bool = Boolean.TRUE;
            if (Intrinsics.areEqual(bool9, bool)) {
                cJRCommonNetworkCallBuilder14 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder14 = null;
                }
                z10 = true;
                cJRCommonNetworkCallBuilder14.setSendIntegrityToken(true);
            } else {
                z10 = true;
            }
            if (Intrinsics.areEqual(bool10, bool)) {
                cJRCommonNetworkCallBuilder13 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder13 = null;
                }
                cJRCommonNetworkCallBuilder13.setSendDeviceFingerprint(z10);
            }
            if (z13) {
                cJRCommonNetworkCallBuilder12 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder12 = null;
                }
                cJRCommonNetworkCallBuilder12.enableExtraLogging();
            }
            if (Intrinsics.areEqual(bool12, bool)) {
                cJRCommonNetworkCallBuilder11 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder11 = null;
                }
                z11 = true;
                cJRCommonNetworkCallBuilder11.enableIpv6(true);
            } else {
                z11 = true;
            }
            if (Intrinsics.areEqual(bool14, bool)) {
                cJRCommonNetworkCallBuilder10 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder10 = null;
                }
                cJRCommonNetworkCallBuilder10.enableOkhttp(z11);
            }
            if (Intrinsics.areEqual(bool16, bool)) {
                cJRCommonNetworkCallBuilder9 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder9 = null;
                }
                cJRCommonNetworkCallBuilder9.enableNetworkSwitch(z11);
            }
            if (z15) {
                cJRCommonNetworkCallBuilder8 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder8 = null;
                }
                cJRCommonNetworkCallBuilder8.setSendApt(z11);
            }
            if (z14) {
                cJRCommonNetworkCallBuilder7 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder7 = null;
                }
                cJRCommonNetworkCallBuilder7.setSendZrt(z11);
            }
            if (z16) {
                cJRCommonNetworkCallBuilder6 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder6 = null;
                }
                cJRCommonNetworkCallBuilder6.setE2EEncryption(z11);
            }
            if (z17) {
                cJRCommonNetworkCallBuilder5 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder5 = null;
                }
                cJRCommonNetworkCallBuilder5.setEnableSigner(z11);
            }
            if (list != null) {
                cJRCommonNetworkCallBuilder4 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder4 = null;
                }
                cJRCommonNetworkCallBuilder4.setSignerHeaders((String[]) list.toArray(new String[0]));
            }
            if (str12 != null || StringsKt.isBlank(str12)) {
                str5 = str12;
            } else {
                CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder31 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder31 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder31 = null;
                }
                str5 = str12;
                cJRCommonNetworkCallBuilder31.setNonce(str5);
            }
            if (Intrinsics.areEqual(bool16, bool)) {
                Objects.toString(methodType);
                Objects.toString(obj3);
            }
            if ((Intrinsics.areEqual(bool12, bool) || Intrinsics.areEqual(bool14, bool) || Intrinsics.areEqual(bool16, bool) || z14 || z15 || ((str5 != null && !StringsKt.isBlank(str5)) || z16 || z17)) && list != null) {
                list.size();
            }
            cJRCommonNetworkCallBuilder2 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder3 = null;
            } else {
                cJRCommonNetworkCallBuilder3 = cJRCommonNetworkCallBuilder2;
            }
            return cJRCommonNetworkCallBuilder3.build();
        }
        list = list2;
        str4 = "";
        if (obj3 != null) {
            cJRCommonNetworkCallBuilder29 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder29 = null;
            }
            cJRCommonNetworkCallBuilder29.setVerticalName(obj3.toString());
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixRequestHelper", "EffectiveVerticalName for MiniApps:: " + obj3);
            Unit unit3 = Unit.INSTANCE;
        } else {
            cJRCommonNetworkCallBuilder = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder = null;
            }
            cJRCommonNetworkCallBuilder.setVerticalId(CJRCommonNetworkCall.VerticalId.f809H5);
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixRequestHelper", "EffectiveVerticalName for MiniApps set to H5 as default");
            Unit unit4 = Unit.INSTANCE;
        }
        if (num3 != null) {
            cJRCommonNetworkCallBuilder28 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder28 = null;
            }
            if (methodType == CJRCommonNetworkCall.MethodType.GET) {
                iIntValue = num3.intValue() / 3;
            } else {
                iIntValue = num3.intValue();
            }
            cJRCommonNetworkCallBuilder28.setTimeOut(iIntValue);
        }
        if (bool8 != null) {
            cJRCommonNetworkCallBuilder27 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder27 = null;
            }
            cJRCommonNetworkCallBuilder27.setDefaultParamsNeeded(bool8.booleanValue());
        }
        if (bool5 != null) {
            cJRCommonNetworkCallBuilder26 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder26 = null;
            }
            cJRCommonNetworkCallBuilder26.setShouldAddSiteIdInUrl(false);
        }
        if (bool6 != null) {
            cJRCommonNetworkCallBuilder25 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder25 = null;
            }
            cJRCommonNetworkCallBuilder25.appendSimSubscriptionId(true);
        }
        if (bool4 != null) {
            cJRCommonNetworkCallBuilder24 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder24 = null;
            }
            cJRCommonNetworkCallBuilder24.setRetryCount(0);
        }
        if (map != null) {
            mutableMap = MapsKt.toMutableMap(map);
            if (map3 != null) {
                obj = map3.get("ssoKey");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str6 = (String) obj;
            } else {
                str6 = null;
            }
            if (str6 != null) {
                if (str6.length() <= 0) {
                    str6 = null;
                }
                if (str6 != null) {
                    mutableMap.put(str6, p497q7.LNd998w.d3penA(context));
                    mutableMap.toString();
                }
            }
            cJRCommonNetworkCallBuilder23 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder23 = null;
            }
            cJRCommonNetworkCallBuilder23.setRequestHeaders(mutableMap);
        }
        if (!TextUtils.isEmpty(str2)) {
            cJRCommonNetworkCallBuilder22 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder22 = null;
            }
            cJRCommonNetworkCallBuilder22.setRequestBody(str2);
        }
        if (map2 != null) {
            cJRCommonNetworkCallBuilder21 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder21 = null;
            }
            cJRCommonNetworkCallBuilder21.setRequestQueryParamsMap(map2);
        }
        if (!TextUtils.isEmpty(str4)) {
            cJRCommonNetworkCallBuilder20 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder20 = null;
            }
            cJRCommonNetworkCallBuilder20.setMid(str4);
        }
        if (bool7 != null) {
            bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool7, bool2)) {
                cJRCommonNetworkCallBuilder19 = this.eszJ2B0a;
                if (cJRCommonNetworkCallBuilder19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    cJRCommonNetworkCallBuilder19 = null;
                }
                cJRCommonNetworkCallBuilder19.setNoNetworkCache(bool2);
            }
        }
        if (str8 != null) {
            cJRCommonNetworkCallBuilder18 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder18 = null;
            }
            cJRCommonNetworkCallBuilder18.setScreenName(str8);
        }
        if (num4 != null) {
            int iIntValue3 = num4.intValue();
            cJRCommonNetworkCallBuilder17 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder17 = null;
            }
            cJRCommonNetworkCallBuilder17.setRetryCount(iIntValue3);
        }
        if (aXYSYCVY(str9) != null) {
            cJRCommonNetworkCallBuilder16 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder16 = null;
            }
            cJRCommonNetworkCallBuilder16.setApiRequestPriority(aXYSYCVY(str9));
        }
        if (str10 != 0) {
            cJRCommonNetworkCallBuilder15 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder15 = null;
            }
            cJRCommonNetworkCallBuilder15.setFlowName(str10);
        }
        bool = Boolean.TRUE;
        if (Intrinsics.areEqual(bool9, bool)) {
            cJRCommonNetworkCallBuilder14 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder14 = null;
            }
            z10 = true;
            cJRCommonNetworkCallBuilder14.setSendIntegrityToken(true);
        } else {
            z10 = true;
        }
        if (Intrinsics.areEqual(bool10, bool)) {
            cJRCommonNetworkCallBuilder13 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder13 = null;
            }
            cJRCommonNetworkCallBuilder13.setSendDeviceFingerprint(z10);
        }
        if (z13) {
            cJRCommonNetworkCallBuilder12 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder12 = null;
            }
            cJRCommonNetworkCallBuilder12.enableExtraLogging();
        }
        if (Intrinsics.areEqual(bool12, bool)) {
            cJRCommonNetworkCallBuilder11 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder11 = null;
            }
            z11 = true;
            cJRCommonNetworkCallBuilder11.enableIpv6(true);
        } else {
            z11 = true;
        }
        if (Intrinsics.areEqual(bool14, bool)) {
            cJRCommonNetworkCallBuilder10 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder10 = null;
            }
            cJRCommonNetworkCallBuilder10.enableOkhttp(z11);
        }
        if (Intrinsics.areEqual(bool16, bool)) {
            cJRCommonNetworkCallBuilder9 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder9 = null;
            }
            cJRCommonNetworkCallBuilder9.enableNetworkSwitch(z11);
        }
        if (z15) {
            cJRCommonNetworkCallBuilder8 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder8 = null;
            }
            cJRCommonNetworkCallBuilder8.setSendApt(z11);
        }
        if (z14) {
            cJRCommonNetworkCallBuilder7 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder7 = null;
            }
            cJRCommonNetworkCallBuilder7.setSendZrt(z11);
        }
        if (z16) {
            cJRCommonNetworkCallBuilder6 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder6 = null;
            }
            cJRCommonNetworkCallBuilder6.setE2EEncryption(z11);
        }
        if (z17) {
            cJRCommonNetworkCallBuilder5 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder5 = null;
            }
            cJRCommonNetworkCallBuilder5.setEnableSigner(z11);
        }
        if (list != null) {
            cJRCommonNetworkCallBuilder4 = this.eszJ2B0a;
            if (cJRCommonNetworkCallBuilder4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                cJRCommonNetworkCallBuilder4 = null;
            }
            cJRCommonNetworkCallBuilder4.setSignerHeaders((String[]) list.toArray(new String[0]));
        }
        if (str12 != null) {
            str5 = str12;
        } else {
            str5 = str12;
        }
        if (Intrinsics.areEqual(bool16, bool)) {
            Objects.toString(methodType);
            Objects.toString(obj3);
        }
        if (Intrinsics.areEqual(bool12, bool)) {
            list.size();
        } else {
            list.size();
        }
        cJRCommonNetworkCallBuilder2 = this.eszJ2B0a;
        if (cJRCommonNetworkCallBuilder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str3);
            cJRCommonNetworkCallBuilder3 = null;
        } else {
            cJRCommonNetworkCallBuilder3 = cJRCommonNetworkCallBuilder2;
        }
        return cJRCommonNetworkCallBuilder3.build();
    }

    public final CJRCommonNetworkCall.VerticalId zDWsfFRp(String str) {
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.f809H5;
        if (str == null) {
            return verticalId;
        }
        try {
            return CJRCommonNetworkCall.VerticalId.valueOf(str);
        } catch (Exception unused) {
            return CJRCommonNetworkCall.VerticalId.f809H5;
        }
    }
}
