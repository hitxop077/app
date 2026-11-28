package p319kc;

import android.content.Context;
import android.text.TextUtils;
import com.android.volley.toolbox.HttpClientStack;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HicDZW {
    public PBCommonNetworkCallBuilder eszJ2B0a;

    public final PBCommonNetworkCall.MethodType aXYSYCVY(String str) {
        if (StringsKt.equals(str, "GET", true)) {
            return PBCommonNetworkCall.MethodType.GET;
        }
        if (StringsKt.equals(str, "POST", true)) {
            return PBCommonNetworkCall.MethodType.POST;
        }
        if (StringsKt.equals(str, "PUT", true)) {
            return PBCommonNetworkCall.MethodType.PUT;
        }
        if (StringsKt.equals(str, "DELETE", true)) {
            return PBCommonNetworkCall.MethodType.DELETE;
        }
        if (StringsKt.equals(str, "HEAD", true)) {
            return PBCommonNetworkCall.MethodType.HEAD;
        }
        if (StringsKt.equals(str, "OPTIONS", true)) {
            return PBCommonNetworkCall.MethodType.OPTIONS;
        }
        if (StringsKt.equals(str, "TRACE", true)) {
            return PBCommonNetworkCall.MethodType.TRACE;
        }
        if (StringsKt.equals(str, HttpClientStack.HttpPatch.METHOD_NAME, true)) {
            return PBCommonNetworkCall.MethodType.PATCH;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0168  */
    /* JADX WARN: Code duplicated, block: B:109:0x016c  */
    /* JADX WARN: Code duplicated, block: B:111:0x017b  */
    /* JADX WARN: Code duplicated, block: B:113:0x017f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0194  */
    /* JADX WARN: Code duplicated, block: B:123:0x019c  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:144:0x01df  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:154:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:156:0x0204  */
    /* JADX WARN: Code duplicated, block: B:157:0x020b  */
    /* JADX WARN: Code duplicated, block: B:160:0x0210  */
    /* JADX WARN: Code duplicated, block: B:161:0x0213  */
    /* JADX WARN: Code duplicated, block: B:163:0x0216  */
    /* JADX WARN: Code duplicated, block: B:166:0x021d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0220  */
    /* JADX WARN: Code duplicated, block: B:171:0x022e  */
    /* JADX WARN: Code duplicated, block: B:175:0x023b  */
    /* JADX WARN: Code duplicated, block: B:177:0x023f  */
    /* JADX WARN: Code duplicated, block: B:184:0x0254  */
    /* JADX WARN: Code duplicated, block: B:188:0x0261  */
    /* JADX WARN: Code duplicated, block: B:190:0x0265  */
    /* JADX WARN: Code duplicated, block: B:193:0x026e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0276  */
    /* JADX WARN: Code duplicated, block: B:197:0x027a  */
    /* JADX WARN: Code duplicated, block: B:205:0x028e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0297  */
    /* JADX WARN: Code duplicated, block: B:210:0x029f  */
    /* JADX WARN: Code duplicated, block: B:214:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:215:0x02af  */
    public final PBCommonNetworkCall eszJ2B0a(Context context, String str, PBNetworkCommonApiListener pBNetworkCommonApiListener, Map map, Map map2, PBCommonNetworkCall.MethodType methodType, String str2, PBNetworkDataModel pBNetworkDataModel, PBCommonNetworkCall.UserFacing userFacing, Map map3) {
        String str3;
        String str4;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder2;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder3;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder4;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder5;
        Boolean bool;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder6;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder7;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder8;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder9;
        Map<String, String> mutableMap;
        Object obj;
        String str5;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder10;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder11;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder12;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder13;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder14;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder15;
        int iIntValue;
        PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder16;
        this.eszJ2B0a = new PBCommonNetworkCallBuilder().setContext(context).setType(methodType).setUserFacing(userFacing).setScreenName(context != null ? context.getClass().getSimpleName() : null).setUrl(str).setModel(pBNetworkDataModel).setPaytmBankCommonApiListener(pBNetworkCommonApiListener);
        Objects.toString(map3);
        Object obj2 = map3 != null ? map3.get("volleyCacheKey") : null;
        String str6 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map3 != null ? map3.get("verticalName") : null;
        Object obj4 = map3 != null ? map3.get("timeOut") : null;
        Integer num = obj4 instanceof Integer ? (Integer) obj4 : null;
        Object obj5 = map3 != null ? map3.get("setDefaultParamsNeeded") : null;
        Boolean bool2 = obj5 instanceof Boolean ? (Boolean) obj5 : null;
        Object obj6 = map3 != null ? map3.get("screenName") : null;
        String str7 = obj6 instanceof String ? (String) obj6 : null;
        boolean z10 = (map3 != null ? map3.getOrDefault("Is_custom_deeplink", Boolean.FALSE) : null) instanceof Boolean;
        Object obj7 = map3 != null ? map3.get("shouldHandleError") : null;
        Boolean bool3 = obj7 instanceof Boolean ? (Boolean) obj7 : null;
        Object obj8 = map3 != null ? map3.get("skipSiteIdInUrl") : null;
        Boolean bool4 = obj8 instanceof Boolean ? (Boolean) obj8 : null;
        Object obj9 = map3 != null ? map3.get("appendSimSubscriptionId") : null;
        Boolean bool5 = obj9 instanceof Boolean ? (Boolean) obj9 : null;
        Object obj10 = map3 != null ? map3.get("setNoNetworkCacheEnabled") : null;
        Boolean bool6 = obj10 instanceof Boolean ? (Boolean) obj10 : null;
        Object obj11 = map3 != null ? map3.get("retry_count") : null;
        Integer num2 = obj11 instanceof Integer ? (Integer) obj11 : null;
        boolean z11 = (map3 != null ? map3.get("apiPriority") : null) instanceof String;
        boolean z12 = (map3 != null ? map3.get("sourceVerticalName") : null) instanceof String;
        boolean z13 = (map3 != null ? map3.get("shouldSendIntegrityToken") : null) instanceof Boolean;
        if (str6 != null && str6.length() != 0) {
            PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder17 = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("networkCallBuilder");
                pBCommonNetworkCallBuilder17 = null;
            }
            pBCommonNetworkCallBuilder17.setVolleyCacheKey(str6);
        }
        if (map3 != null) {
            str3 = "networkCallBuilder";
            if (map3.containsKey("mini_apps_aid")) {
                Object obj12 = map3.get("mini_apps_aid");
                Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.String");
                if (!TextUtils.isEmpty((String) obj12)) {
                    Object obj13 = map3.get("mini_apps_aid");
                    Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.String");
                    str4 = (String) obj13;
                }
            }
            if (obj3 != null) {
                pBCommonNetworkCallBuilder16 = this.eszJ2B0a;
                if (pBCommonNetworkCallBuilder16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    pBCommonNetworkCallBuilder16 = null;
                }
                pBCommonNetworkCallBuilder16.setVerticalName(obj3.toString());
                obj3.toString();
            } else {
                pBCommonNetworkCallBuilder = this.eszJ2B0a;
                if (pBCommonNetworkCallBuilder == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    pBCommonNetworkCallBuilder = null;
                }
                pBCommonNetworkCallBuilder.setVerticalId(PBCommonNetworkCall.VerticalId.PB_H5);
            }
            if (num != null && num.intValue() != 0) {
                pBCommonNetworkCallBuilder15 = this.eszJ2B0a;
                if (pBCommonNetworkCallBuilder15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    pBCommonNetworkCallBuilder15 = null;
                }
                if (methodType == PBCommonNetworkCall.MethodType.GET) {
                    iIntValue = num.intValue() / 3;
                } else {
                    iIntValue = num.intValue();
                }
                pBCommonNetworkCallBuilder15.setTimeOut(iIntValue);
            }
            if (bool2 != null) {
                pBCommonNetworkCallBuilder14 = this.eszJ2B0a;
                if (pBCommonNetworkCallBuilder14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    pBCommonNetworkCallBuilder14 = null;
                }
                pBCommonNetworkCallBuilder14.setDefaultParamsNeeded(bool2.booleanValue());
            }
            if (bool4 != null && Intrinsics.areEqual(bool4, Boolean.TRUE)) {
                pBCommonNetworkCallBuilder13 = this.eszJ2B0a;
                if (pBCommonNetworkCallBuilder13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    pBCommonNetworkCallBuilder13 = null;
                }
                pBCommonNetworkCallBuilder13.setShouldAddSiteIdInUrl(false);
            }
            if (bool5 != null && Intrinsics.areEqual(bool5, Boolean.TRUE)) {
                pBCommonNetworkCallBuilder12 = this.eszJ2B0a;
                if (pBCommonNetworkCallBuilder12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    pBCommonNetworkCallBuilder12 = null;
                }
                pBCommonNetworkCallBuilder12.appendSimSubscriptionId(true);
            }
            if (bool3 != null && Intrinsics.areEqual(bool3, Boolean.FALSE)) {
                pBCommonNetworkCallBuilder11 = this.eszJ2B0a;
                if (pBCommonNetworkCallBuilder11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    pBCommonNetworkCallBuilder11 = null;
                }
                pBCommonNetworkCallBuilder11.setRetryCount(0);
            }
            if (map != null) {
                mutableMap = MapsKt.toMutableMap(map);
                if (map3 != null) {
                    obj = map3.get("ssoKey");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str5 = (String) obj;
                } else {
                    str5 = null;
                }
                if (str5 != null) {
                    if (str5.length() <= 0) {
                        str5 = null;
                    }
                    if (str5 != null) {
                        mutableMap.put(str5, LNd998w.d3penA(context));
                        mutableMap.toString();
                    }
                }
                pBCommonNetworkCallBuilder10 = this.eszJ2B0a;
                if (pBCommonNetworkCallBuilder10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    pBCommonNetworkCallBuilder10 = null;
                }
                pBCommonNetworkCallBuilder10.setRequestHeaders(mutableMap);
            }
            if (!TextUtils.isEmpty(str2)) {
                pBCommonNetworkCallBuilder9 = this.eszJ2B0a;
                if (pBCommonNetworkCallBuilder9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    pBCommonNetworkCallBuilder9 = null;
                }
                pBCommonNetworkCallBuilder9.setRequestBody(str2);
            }
            if (map2 != null && !map2.isEmpty()) {
                pBCommonNetworkCallBuilder8 = this.eszJ2B0a;
                if (pBCommonNetworkCallBuilder8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    pBCommonNetworkCallBuilder8 = null;
                }
                pBCommonNetworkCallBuilder8.setRequestQueryParamsMap(map2);
            }
            if (!TextUtils.isEmpty(str4)) {
                pBCommonNetworkCallBuilder7 = this.eszJ2B0a;
                if (pBCommonNetworkCallBuilder7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    pBCommonNetworkCallBuilder7 = null;
                }
                pBCommonNetworkCallBuilder7.setMid(str4);
            }
            if (bool6 != null) {
                bool = Boolean.TRUE;
                if (Intrinsics.areEqual(bool6, bool)) {
                    pBCommonNetworkCallBuilder6 = this.eszJ2B0a;
                    if (pBCommonNetworkCallBuilder6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str3);
                        pBCommonNetworkCallBuilder6 = null;
                    }
                    pBCommonNetworkCallBuilder6.setNoNetworkCache(bool);
                }
            }
            if (str7 != null && str7.length() != 0) {
                pBCommonNetworkCallBuilder5 = this.eszJ2B0a;
                if (pBCommonNetworkCallBuilder5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    pBCommonNetworkCallBuilder5 = null;
                }
                pBCommonNetworkCallBuilder5.setScreenName(str7);
            }
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                pBCommonNetworkCallBuilder4 = this.eszJ2B0a;
                if (pBCommonNetworkCallBuilder4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    pBCommonNetworkCallBuilder4 = null;
                }
                pBCommonNetworkCallBuilder4.setRetryCount(iIntValue2);
            }
            pBCommonNetworkCallBuilder2 = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                pBCommonNetworkCallBuilder3 = null;
            } else {
                pBCommonNetworkCallBuilder3 = pBCommonNetworkCallBuilder2;
            }
            return pBCommonNetworkCallBuilder3.build();
        }
        str3 = "networkCallBuilder";
        str4 = "";
        if (obj3 != null) {
            pBCommonNetworkCallBuilder16 = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                pBCommonNetworkCallBuilder16 = null;
            }
            pBCommonNetworkCallBuilder16.setVerticalName(obj3.toString());
            obj3.toString();
        } else {
            pBCommonNetworkCallBuilder = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                pBCommonNetworkCallBuilder = null;
            }
            pBCommonNetworkCallBuilder.setVerticalId(PBCommonNetworkCall.VerticalId.PB_H5);
        }
        if (num != null) {
            pBCommonNetworkCallBuilder15 = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                pBCommonNetworkCallBuilder15 = null;
            }
            if (methodType == PBCommonNetworkCall.MethodType.GET) {
                iIntValue = num.intValue() / 3;
            } else {
                iIntValue = num.intValue();
            }
            pBCommonNetworkCallBuilder15.setTimeOut(iIntValue);
        }
        if (bool2 != null) {
            pBCommonNetworkCallBuilder14 = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                pBCommonNetworkCallBuilder14 = null;
            }
            pBCommonNetworkCallBuilder14.setDefaultParamsNeeded(bool2.booleanValue());
        }
        if (bool4 != null) {
            pBCommonNetworkCallBuilder13 = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                pBCommonNetworkCallBuilder13 = null;
            }
            pBCommonNetworkCallBuilder13.setShouldAddSiteIdInUrl(false);
        }
        if (bool5 != null) {
            pBCommonNetworkCallBuilder12 = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                pBCommonNetworkCallBuilder12 = null;
            }
            pBCommonNetworkCallBuilder12.appendSimSubscriptionId(true);
        }
        if (bool3 != null) {
            pBCommonNetworkCallBuilder11 = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                pBCommonNetworkCallBuilder11 = null;
            }
            pBCommonNetworkCallBuilder11.setRetryCount(0);
        }
        if (map != null) {
            mutableMap = MapsKt.toMutableMap(map);
            if (map3 != null) {
                obj = map3.get("ssoKey");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str5 = (String) obj;
            } else {
                str5 = null;
            }
            if (str5 != null) {
                if (str5.length() <= 0) {
                    str5 = null;
                }
                if (str5 != null) {
                    mutableMap.put(str5, LNd998w.d3penA(context));
                    mutableMap.toString();
                }
            }
            pBCommonNetworkCallBuilder10 = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                pBCommonNetworkCallBuilder10 = null;
            }
            pBCommonNetworkCallBuilder10.setRequestHeaders(mutableMap);
        }
        if (!TextUtils.isEmpty(str2)) {
            pBCommonNetworkCallBuilder9 = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                pBCommonNetworkCallBuilder9 = null;
            }
            pBCommonNetworkCallBuilder9.setRequestBody(str2);
        }
        if (map2 != null) {
            pBCommonNetworkCallBuilder8 = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                pBCommonNetworkCallBuilder8 = null;
            }
            pBCommonNetworkCallBuilder8.setRequestQueryParamsMap(map2);
        }
        if (!TextUtils.isEmpty(str4)) {
            pBCommonNetworkCallBuilder7 = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                pBCommonNetworkCallBuilder7 = null;
            }
            pBCommonNetworkCallBuilder7.setMid(str4);
        }
        if (bool6 != null) {
            bool = Boolean.TRUE;
            if (Intrinsics.areEqual(bool6, bool)) {
                pBCommonNetworkCallBuilder6 = this.eszJ2B0a;
                if (pBCommonNetworkCallBuilder6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str3);
                    pBCommonNetworkCallBuilder6 = null;
                }
                pBCommonNetworkCallBuilder6.setNoNetworkCache(bool);
            }
        }
        if (str7 != null) {
            pBCommonNetworkCallBuilder5 = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                pBCommonNetworkCallBuilder5 = null;
            }
            pBCommonNetworkCallBuilder5.setScreenName(str7);
        }
        if (num2 != null) {
            int iIntValue3 = num2.intValue();
            pBCommonNetworkCallBuilder4 = this.eszJ2B0a;
            if (pBCommonNetworkCallBuilder4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str3);
                pBCommonNetworkCallBuilder4 = null;
            }
            pBCommonNetworkCallBuilder4.setRetryCount(iIntValue3);
        }
        pBCommonNetworkCallBuilder2 = this.eszJ2B0a;
        if (pBCommonNetworkCallBuilder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str3);
            pBCommonNetworkCallBuilder3 = null;
        } else {
            pBCommonNetworkCallBuilder3 = pBCommonNetworkCallBuilder2;
        }
        return pBCommonNetworkCallBuilder3.build();
    }
}
